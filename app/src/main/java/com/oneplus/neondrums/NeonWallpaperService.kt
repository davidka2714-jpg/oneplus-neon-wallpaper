package com.oneplus.neondrums

import android.annotation.SuppressLint
import android.app.Presentation
import android.content.Context
import android.graphics.Color
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.os.Bundle
import android.service.wallpaper.WallpaperService
import android.view.Display
import android.view.MotionEvent
import android.view.SurfaceHolder
import android.view.View
import android.view.WindowManager
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient

class NeonWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine = WebEngine()

    inner class WebEngine : Engine() {
        private var virtualDisplay: VirtualDisplay? = null
        private var presentation: WallpaperPresentation? = null

        override fun onCreate(surfaceHolder: SurfaceHolder) {
            super.onCreate(surfaceHolder)
            setTouchEventsEnabled(true)
        }

        override fun onSurfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
            super.onSurfaceChanged(holder, format, width, height)
            releaseDisplay()

            val dm = getSystemService(Context.DISPLAY_SERVICE) as DisplayManager
            val density = resources.displayMetrics.densityDpi

            virtualDisplay = dm.createVirtualDisplay(
                "NeonWallpaperDisplay",
                width,
                height,
                density,
                holder.surface,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY
            )

            virtualDisplay?.display?.let { display ->
                presentation = WallpaperPresentation(applicationContext, display).apply {
                    show()
                }
            }
        }

        override fun onTouchEvent(event: MotionEvent) {
            super.onTouchEvent(event)
            presentation?.dispatchTouch(event)
        }

        override fun onVisibilityChanged(visible: Boolean) {
            super.onVisibilityChanged(visible)
            if (visible) {
                presentation?.onResume()
            } else {
                presentation?.onPause()
            }
        }

        override fun onSurfaceDestroyed(holder: SurfaceHolder) {
            releaseDisplay()
            super.onSurfaceDestroyed(holder)
        }

        private fun releaseDisplay() {
            presentation?.dismiss()
            presentation = null
            virtualDisplay?.release()
            virtualDisplay = null
        }
    }

    private class WallpaperPresentation(context: Context, display: Display) : Presentation(context, display) {
        private var webView: WebView? = null

        @SuppressLint("SetJavaScriptEnabled")
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            window?.setType(WindowManager.LayoutParams.TYPE_PRIVATE_PRESENTATION)
            window?.addFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED)

            webView = WebView(context).apply {
                setBackgroundColor(Color.BLACK)
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                settings.allowFileAccess = true
                settings.allowContentAccess = true
                settings.mediaPlaybackRequiresUserGesture = false
                settings.cacheMode = WebSettings.LOAD_NO_CACHE
                setLayerType(View.LAYER_TYPE_HARDWARE, null)
                webViewClient = WebViewClient()
                loadUrl("file:///android_asset/wallpaper.html")
            }
            setContentView(webView!!)
        }

        fun dispatchTouch(event: MotionEvent) {
            webView?.dispatchTouchEvent(event)
        }

        fun onResume() {
            webView?.onResume()
        }

        fun onPause() {
            webView?.onPause()
        }

        override fun dismiss() {
            webView?.destroy()
            webView = null
            super.dismiss()
        }
    }
}
