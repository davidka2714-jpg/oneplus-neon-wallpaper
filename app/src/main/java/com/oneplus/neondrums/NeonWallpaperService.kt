package com.oneplus.neondrums

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.service.wallpaper.WallpaperService
import android.view.MotionEvent
import android.view.SurfaceHolder
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.*

class NeonWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine = GLWallpaperEngine()

    inner class GLWallpaperEngine : Engine(), SensorEventListener {
        private var glSurfaceView: WallpaperGLSurfaceView? = null
        private var renderer: NeonShaderRenderer? = null
        private var sensorManager: SensorManager? = null
        private var accelSensor: Sensor? = null

        private val handler = Handler(Looper.getMainLooper())
        private var holdRunnable: Runnable? = null
        private var loopRunnable: Runnable? = null
        private var beatStep = 0
        private var isDown = false

        inner class WallpaperGLSurfaceView(context: Context) : GLSurfaceView(context) {
            override fun getHolder(): SurfaceHolder = surfaceHolder
            fun onDestroy() = super.onDetachedFromWindow()
        }

        override fun onCreate(surfaceHolder: SurfaceHolder) {
            super.onCreate(surfaceHolder)
            setTouchEventsEnabled(true)

            sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
            accelSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

            glSurfaceView = WallpaperGLSurfaceView(applicationContext).apply {
                setEGLContextClientVersion(2)
                preserveEGLContextOnPause = true
                renderer = NeonShaderRenderer()
                setRenderer(renderer)
                renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY
            }
        }

        override fun onVisibilityChanged(visible: Boolean) {
            super.onVisibilityChanged(visible)
            if (visible) {
                glSurfaceView?.onResume()
                accelSensor?.let {
                    sensorManager?.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
                }
            } else {
                stopHoldGroove()
                glSurfaceView?.onPause()
                sensorManager?.unregisterListener(this)
            }
        }

        override fun onTouchEvent(event: MotionEvent) {
            val frame = surfaceHolder.surfaceFrame
            val w = frame.width().coerceAtLeast(1).toFloat()
            val h = frame.height().coerceAtLeast(1).toFloat()
            val normX = (event.x / w).coerceIn(0f, 1f)
            val normY = (1f - event.y / h).coerceIn(0f, 1f)

            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    isDown = true
                    renderer?.onTouch(normX, normY, true, true)
                    hitCorner(normX, normY)
                    startHoldGroove()
                }
                MotionEvent.ACTION_MOVE -> {
                    if (isDown) renderer?.onTouch(normX, normY, false, true)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    isDown = false
                    renderer?.onTouch(normX, normY, false, false)
                    stopHoldGroove()
                }
            }
            super.onTouchEvent(event)
        }

        private fun hitCorner(normX: Float, normY: Float) {
            val isRight = normX >= 0.5f
            val isTop = normY >= 0.5f
            when {
                !isRight && isTop -> playDrum(1)
                isRight && isTop -> playDrum(2)
                !isRight && !isTop -> playDrum(0)
                else -> playDrum(3)
            }
        }

        private fun startHoldGroove() {
            stopHoldGroove()
            holdRunnable = Runnable {
                beatStep = 0
                loopRunnable = object : Runnable {
                    override fun run() {
                        val s = beatStep % 16
                        if (s == 0 || s == 3 || s == 6 || s == 10) {
                            playDrum(0)
                            renderer?.triggerBeat(1.0f)
                        }
                        if (s == 4 || s == 12 || s == 14) {
                            playDrum(1)
                            renderer?.triggerBeat(0.95f)
                        }
                        if (s == 2 || s == 8 || s == 15) {
                            playDrum(2)
                            renderer?.triggerBeat(0.45f)
                        }
                        if (s == 7 || s == 11) {
                            playDrum(3)
                            renderer?.triggerBeat(0.65f)
                        }
                        beatStep++
                        handler.postDelayed(this, 128L)
                    }
                }
                handler.post(loopRunnable!!)
            }
            handler.postDelayed(holdRunnable!!, 320L)
        }

        private fun stopHoldGroove() {
            holdRunnable?.let { handler.removeCallbacks(it) }
            loopRunnable?.let { handler.removeCallbacks(it) }
            holdRunnable = null
            loopRunnable = null
        }

        private fun playDrum(type: Int) {
            Thread {
                try {
                    val sampleRate = 22050
                    val dur = when (type) {
                        2 -> 0.07
                        1 -> 0.20
                        else -> 0.24
                    }
                    val numSamples = (sampleRate * dur).toInt()
                    val buf = ShortArray(numSamples)
                    var seed = (System.nanoTime() and 0x7FFFFFFF).toInt()

                    for (i in 0 until numSamples) {
                        val t = i.toDouble() / sampleRate
                        seed = seed * 1103515245 + 12345
                        val noise = ((seed ushr 16) and 0x7FFF) / 16384.0 - 1.0

                        val sample = when (type) {
                            0 -> {
                                val freq = 46.0 + 114.0 * exp(-t * 22.0)
                                sin(2.0 * PI * freq * t) * exp(-t * 14.0) * 0.95
                            }
                            1 -> {
                                val burst = when {
                                    t < 0.014 -> exp(-t * 90.0)
                                    t < 0.028 -> exp(-(t - 0.014) * 90.0)
                                    else -> exp(-(t - 0.028) * 18.0)
                                }
                                noise * burst * 0.85
                            }
                            2 -> noise * exp(-t * 55.0) * 0.55
                            else -> {
                                val freq = 95.0 + 145.0 * exp(-t * 16.0)
                                val phase = (freq * t) % 1.0
                                val tri = 4.0 * abs(phase - 0.5) - 1.0
                                tri * exp(-t * 15.0) * 0.85
                            }
                        }
                        buf[i] = (sample.coerceIn(-1.0, 1.0) * Short.MAX_VALUE).toInt().toShort()
                                            val track = AudioTrack.Builder()
                        .setAudioAttributes(
                            AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_MEDIA)
                                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                                .build()
                        )
                        .setAudioFormat(
                            AudioFormat.Builder()
                                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                                .setSampleRate(sampleRate)
                                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                                .build()
                        )
                        .setBufferSizeInBytes(buf.size * 2)
                        .setTransferMode(AudioTrack.MODE_STATIC)
                        .build()

                    track.write(buf, 0, buf.size)
                    track.play()
                    Thread.sleep((dur * 1000).toLong() + 30)
                    track.release()
                } catch (_: Exception) {
                }
            }.start()
        }

        override fun onSensorChanged(event: SensorEvent) {
            if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
                val tx = (-event.values[0] / 6.0f).coerceIn(-1f, 1f)
                val ty = ((event.values[1] - 4.5f) / 6.0f).coerceIn(-1f, 1f)
                renderer?.setTilt(tx, ty)
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

        override fun onSurfaceDestroyed(holder: SurfaceHolder) {
            stopHoldGroove()
            sensorManager?.unregisterListener(this)
            glSurfaceView?.onDestroy()
            glSurfaceView = null
            super.onSurfaceDestroyed(holder)
        }
    }

    private class NeonShaderRenderer : GLSurfaceView.Renderer {
        private var program = 0
        private var width = 1f
        private var height = 1f
        private val startTime = SystemClock.elapsedRealtime()

        @Volatile private var touchX = 0.5f
        @Volatile private var touchY = 0.5f
        @Volatile private var targetTouchX = 0.5f
        @Volatile private var targetTouchY = 0.5f
        @Volatile private var pulse = 0f
        @Volatile private var hold = 0f
        @Volatile private var isHolding = false
        @Volatile private var tiltX = 0f
        @Volatile private var tiltY = 0f
        @Volatile private var targetTiltX = 0f
        @Volatile private var targetTiltY = 0f

        private val quadBuffer: FloatBuffer = ByteBuffer.allocateDirect(32)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer()
            .put(floatArrayOf(-1f, -1f, 1f, -1f, -1f, 1f, 1f, 1f))
            .apply { position(0) }

        private val vsCode = """
            attribute vec2 pos;
            void main() {
                gl_Position = vec4(pos, 0.0, 1.0);
            }
        """.trimIndent()

        private val fsCode = """
            precision highp float;
            uniform vec2 u_res;
            uniform float u_time;
            uniform vec2 u_touch;
            uniform float u_pulse;
            uniform float u_hold;
            uniform vec2 u_tilt;

            mat2 rot(float a) {
                float s = sin(a), c = cos(a);
                return mat2(c, -s, s, c);
            }

            float map(vec3 p) {
                float spinBoost = u_hold * 1.1;
                p.xz *= rot(u_time * 0.28 + spinBoost + u_tilt.x * 1.4);
                p.xy *= rot(u_time * 0.19 + spinBoost * 0.7 + u_tilt.y * 1.4);

                float activeEnergy = max(u_pulse, u_hold * 0.35);
                float wave = sin(length(p) * 6.0 - u_time * 6.0) * activeEnergy * 0.20;
                
                vec3 q = p * 2.4 + vec3(0.0, 0.0, u_time * 0.6);
                float g1 = dot(sin(q), cos(q.yzx));
                float g2 = dot(sin(q * 2.1 - u_time * 0.8), cos(q.zxy * 2.1)) * 0.45;
                
                float sphere = length(p) - (1.15 + wave);
                return max(sphere, (g1 + g2) * 0.28);
            }

            void main() {
                vec2 uv = (gl_FragCoord.xy - 0.5 * u_res.xy) / min(u_res.x, u_res.y);
                
                vec2 camOffset = (u_touch - 0.5) * 0.8 + u_tilt * 0.5;
                vec3 ro = vec3(camOffset.x, camOffset.y, -3.1 + u_pulse * 0.38);
                vec3 rd = normalize(vec3(uv - camOffset * 0.25, 1.35));

                vec3 col = vec3(0.015, 0.004, 0.035);
                float bgGlow = exp(-length(uv - (u_touch - 0.5) * 0.6) * 2.6);
                col += vec3(0.28, 0.06, 0.55) * bgGlow * (0.45 + max(u_pulse, u_hold) * 0.65);

                float t = 0.0;
                for (int i = 0; i < 56; i++) {
                    vec3 p = ro + rd * t;
                    float d = map(p);
                    
                    float stepGlow = 0.016 / (0.025 + abs(d));

                    vec3 cPurple = vec3(0.62, 0.18, 0.98);
                    vec3 cPink   = vec3(0.95, 0.22, 0.75);
                    vec3 cCyan   = vec3(0.10, 0.88, 1.00);
                    
                    float mixFactor = 0.5 + 0.5 * sin(length(p) * 3.5 - u_time * 1.5);
                    vec3 layerCol = mix(cPurple, cPink, mixFactor);
                    layerCol = mix(layerCol, cCyan, clamp(u_pulse * 0.85 + smoothstep(1.1, 1.4, length(p)) * 0.35, 0.0, 1.0));

                    col += layerCol * stepGlow * 0.014;

                    if (d < 0.003 || t > 5.5) break;
                    t += max(d * 0.68, 0.022);
                }

                vec2 touchUV = (u_touch - 0.5) * vec2(u_res.x / min(u_res.x, u_res.y), u_res.y / min(u_res.x, u_res.y));
                float distToTouch = length(uv - touchUV);
                float ring = smoothstep(0.04, 0.0, abs(distToTouch - (1.0 - u_pulse) * 0.9)) * u_pulse;
                col += vec3(0.25, 0.90, 1.0) * ring * 1.4;

                col = 1.0 - exp(-col * 1.35);
                col = pow(col, vec3(1.15));

                gl_FragColor = vec4(col, 1.0);
            }
        """.trimIndent()

        fun onTouch(x: Float, y: Float, trigger: Boolean, down: Boolean) {
            targetTouchX = x
            targetTouchY = y
            isHolding = down
            if (trigger) pulse = 1.0f
        }

        fun triggerBeat(strength: Float) {
            pulse = max(pulse, strength)
        }

        fun setTilt(x: Float, y: Float) {
            targetTiltX = x
            targetTiltY = y
        }

        private fun compileShader(type: Int, src: String): Int {
            val s = GLES20.glCreateShader(type)
            GLES20.glShaderSource(s, src)
            GLES20.glCompileShader(s)
            return s
        }

        override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
            val vs = compileShader(GLES20.GL_VERTEX_SHADER, vsCode)
            val fs = compileShader(GLES20.GL_FRAGMENT_SHADER, fsCode)
            program = GLES20.glCreateProgram().also {
                GLES20.glAttachShader(it, vs)
                GLES20.glAttachShader(it, fs)
                GLES20.glLinkProgram(it)
            }
        }

        override fun onSurfaceChanged(gl: GL10?, w: Int, h: Int) {
            width = w.coerceAtLeast(1).toFloat()
            height = h.coerceAtLeast(1).toFloat()
            GLES20.glViewport(0, 0, w, h)
        }

        override fun onDrawFrame(gl: GL10?) {
            val t = (SystemClock.elapsedRealtime() - startTime) * 0.001f

            touchX += (targetTouchX - touchX) * 0.14f
            touchY += (targetTouchY - touchY) * 0.14f
            tiltX  += (targetTiltX - tiltX) * 0.08f
            tiltY  += (targetTiltY - tiltY) * 0.08f
            pulse  *= 0.91f
            hold   += ((if (isHolding) 1f else 0f) - hold) * 0.12f

            GLES20.glUseProgram(program)
            val posLoc = GLES20.glGetAttribLocation(program, "pos")
            GLES20.glEnableVertexAttribArray(posLoc)
            GLES20.glVertexAttribPointer(posLoc, 2, GLES20.GL_FLOAT, false, 0, quadBuffer)

            GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "u_res"), width, height)
            GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "u_time"), t)
            GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "u_touch"), touchX, touchY)
            GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "u_pulse"), pulse)
            GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "u_hold"), hold)
            GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "u_tilt"), tiltX, tiltY)

            GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)
        }
    }
}

                    }
