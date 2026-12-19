package com.oneplus.neondrums

import android.service.wallpaper.WallpaperService
import android.view.MotionEvent
import android.view.SurfaceHolder
import android.webkit.WebSettings
import android.webkit.WebView

class NeonWallpaperService : WallpaperService() {
    override fun onCreateEngine(): Engine = WebEngine()

    inner class WebEngine : Engine() {
        private var webView: WebView? = null

        override fun onCreate(surfaceHolder: SurfaceHolder) {
            super.onCreate(surfaceHolder)
            setTouchEventsEnabled(true)

            webView = WebView(applicationContext).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                settings.mediaPlaybackRequiresUserGesture = false
                settings.cacheMode = WebSettings.LOAD_NO_CACHE
                setLayerType(WebView.LAYER_TYPE_HARDWARE, null)
                loadUrl("file:///android_asset/wallpaper.html")
            }
        }

        override fun onSurfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
            super.onSurfaceChanged(holder, format, width, height)
            webView?.layout(0, 0, width, height)
        }

        override fun onTouchEvent(event: MotionEvent) {
            super.onTouchEvent(event)
            webView?.dispatchTouchEvent(event)
        }

        override fun onVisibilityChanged(visible: Boolean) {
            super.onVisibilityChanged(visible)
            if (visible) webView?.onResume() else webView?.onPause()
        }

        override fun onDestroy() {
            webView?.destroy()
            webView = null
            super.onDestroy()
        }
    }
}
