package com.oneplus.neondrums

import android.content.Context
import android.graphics.Canvas
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Handler
import android.os.Looper
import android.service.wallpaper.WallpaperService
import android.view.MotionEvent
import android.view.SurfaceHolder
import android.view.View
import android.webkit.WebSettings
import android.webkit.WebView

class NeonWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine = GtaWallpaperEngine()

    inner class GtaWallpaperEngine : Engine(), SensorEventListener {
        private var webView: WebView? = null
        private var sensorMgr: SensorManager? = null
        private var rotationSensor: Sensor? = null

        private val rotationMatrix = FloatArray(9)
        private val orientationAngles = FloatArray(3)

        private val handler = Handler(Looper.getMainLooper())
        private var isVisible = false
        private var width = 0
        private var height = 0

        private val drawRunnable = object : Runnable {
            override fun run() {
                if (!isVisible) return
                drawFrame()
                handler.postDelayed(this, 6L) // ~165 FPS
            }
        }

        override fun onCreate(holder: SurfaceHolder) {
            super.onCreate(holder)
            setTouchEventsEnabled(true) // Включаем отслеживание зажатия

            sensorMgr = getSystemService(Context.SENSOR_SERVICE) as SensorManager
            rotationSensor = sensorMgr?.getDefaultSensor(Sensor.TYPE_GAME_ROTATION_VECTOR)
                ?: sensorMgr?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

            webView = WebView(applicationContext).apply {
                settings.javaScriptEnabled = true
                settings.allowFileAccess = true
                settings.allowFileAccessFromFileURLs = true
                settings.domStorageEnabled = true
                settings.cacheMode = WebSettings.LOAD_NO_CACHE
                setLayerType(View.LAYER_TYPE_HARDWARE, null) // Аппаратное ускорение без нагрузки на CPU
                loadUrl("file:///android_asset/wallpaper.html")
            }
        }

        override fun onTouchEvent(event: MotionEvent) {
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    webView?.evaluateJavascript("if(window.onHoldStart) window.onHoldStart();", null)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    webView?.evaluateJavascript("if(window.onHoldEnd) window.onHoldEnd();", null)
                }
            }
            super.onTouchEvent(event)
        }

        override fun onSurfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
            super.onSurfaceChanged(holder, format, width, height)
            this.width = width
            this.height = height
            webView?.apply {
                measure(
                    View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
                    View.MeasureSpec.makeMeasureSpec(height, View.MeasureSpec.EXACTLY)
                )
                layout(0, 0, width, height)
            }
        }

        private fun drawFrame() {
            val view = webView ?: return
            if (width <= 0 || height <= 0) return

            var canvas: Canvas? = null
            try {
                canvas = surfaceHolder.lockCanvas()
                if (canvas != null) {
                    view.draw(canvas)
                }
            } catch (_: Exception) {
            } finally {
                if (canvas != null) {
                    try {
                        surfaceHolder.unlockCanvasAndPost(canvas)
                    } catch (_: Exception) {
                    }
                }
            }
        }

        override fun onVisibilityChanged(visible: Boolean) {
            super.onVisibilityChanged(visible)
            isVisible = visible
            if (visible) {
                webView?.onResume()
                rotationSensor?.let {
                    sensorMgr?.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
                }
                handler.removeCallbacks(drawRunnable)
                handler.post(drawRunnable)
            } else {
                handler.removeCallbacks(drawRunnable)
                sensorMgr?.unregisterListener(this)
                webView?.onPause()
            }
        }

        override fun onSensorChanged(e: SensorEvent) {
            if (!isVisible) return
            when (e.sensor.type) {
                Sensor.TYPE_GAME_ROTATION_VECTOR -> {
                    SensorManager.getRotationMatrixFromVector(rotationMatrix, e.values)
                    SensorManager.getOrientation(rotationMatrix, orientationAngles)
                    val pitch = Math.toDegrees(orientationAngles[1].toDouble()).toFloat()
                    val roll = Math.toDegrees(orientationAngles[2].toDouble()).toFloat()
                    webView?.evaluateJavascript("if(window.updateGyro){window.updateGyro($roll, $pitch);}", null)
                }
                Sensor.TYPE_ACCELEROMETER -> {
                    val roll = (-e.values[0] * 4.5f)
                    val pitch = ((e.values[1] - 4.5f) * 4.5f) - 45f
                    webView?.evaluateJavascript("if(window.updateGyro){window.updateGyro($roll, $pitch);}", null)
                }
            }
        }

        override fun onAccuracyChanged(s: Sensor?, a: Int) {}

        override fun onSurfaceDestroyed(h: SurfaceHolder) {
            isVisible = false
            handler.removeCallbacks(drawRunnable)
            sensorMgr?.unregisterListener(this)
            super.onSurfaceDestroyed(h)
        }

        override fun onDestroy() {
            isVisible = false
            handler.removeCallbacks(drawRunnable)
            sensorMgr?.unregisterListener(this)
            webView?.destroy()
            webView = null
            super.onDestroy()
        }
    }
}
