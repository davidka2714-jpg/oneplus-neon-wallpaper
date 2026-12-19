package com.oneplus.neondrums

import android.content.Context
import android.hardware.*
import android.media.*
import android.opengl.*
import android.os.*
import android.service.wallpaper.WallpaperService
import android.view.*
import java.nio.*
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.*

class NeonWallpaperService : WallpaperService() {
    override fun onCreateEngine(): Engine = GLWallpaperEngine()

    inner class GLWallpaperEngine : Engine(), SensorEventListener {
        private var glView: WallpaperGLSurfaceView? = null
        private var renderer: NeonShaderRenderer? = null
        private var sensorMgr: SensorManager? = null
        private var accel: Sensor? = null
        private val handler = Handler(Looper.getMainLooper())
        private var holdRun: Runnable? = null
        private var loopRun: Runnable? = null
        private var beatStep = 0
        private var isDown = false

        inner class WallpaperGLSurfaceView(ctx: Context) : GLSurfaceView(ctx) {
            override fun getHolder(): SurfaceHolder = surfaceHolder
            fun onDestroy() = super.onDetachedFromWindow()
        }

        override fun onCreate(holder: SurfaceHolder) {
            super.onCreate(holder)
            setTouchEventsEnabled(true)
            sensorMgr = getSystemService(Context.SENSOR_SERVICE) as SensorManager
            accel = sensorMgr?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
            glView = WallpaperGLSurfaceView(applicationContext).apply {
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
                glView?.onResume()
                accel?.let { sensorMgr?.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME) }
            } else {
                stopGroove()
                glView?.onPause()
                sensorMgr?.unregisterListener(this)
            }
        }

        override fun onTouchEvent(event: MotionEvent) {
            val f = surfaceHolder.surfaceFrame
            val nx = (event.x / f.width().coerceAtLeast(1)).coerceIn(0f, 1f)
            val ny = (1f - event.y / f.height().coerceAtLeast(1)).coerceIn(0f, 1f)
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    isDown = true
                    renderer?.onTouch(nx, ny, true, true)
                    val drum = when {
                        nx < 0.5f && ny >= 0.5f -> 1
                        nx >= 0.5f && ny >= 0.5f -> 2
                        nx < 0.5f && ny < 0.5f -> 0
                        else -> 3
                    }
                    playDrum(drum)
                    startGroove()
                }
                MotionEvent.ACTION_MOVE -> if (isDown) renderer?.onTouch(nx, ny, false, true)
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    isDown = false
                    renderer?.onTouch(nx, ny, false, false)
                    stopGroove()
                }
            }
            super.onTouchEvent(event)
        }

        private fun startGroove() {
            stopGroove()
            holdRun = Runnable {
                beatStep = 0
                loopRun = object : Runnable {
                    override fun run() {
                        val s = beatStep % 16
                        if (s == 0 || s == 3 || s == 6 || s == 10) { playDrum(0); renderer?.triggerBeat(1f) }
                        if (s == 4 || s == 12 || s == 14) { playDrum(1); renderer?.triggerBeat(0.95f) }
                        if (s == 2 || s == 8 || s == 15) { playDrum(2); renderer?.triggerBeat(0.45f) }
                        if (s == 7 || s == 11) { playDrum(3); renderer?.triggerBeat(0.65f) }
                        beatStep++
                        handler.postDelayed(this, 128L)
                    }
                }
                handler.post(loopRun!!)
            }
            handler.postDelayed(holdRun!!, 320L)
        }

        private fun stopGroove() {
            holdRun?.let { handler.removeCallbacks(it) }
            loopRun?.let { handler.removeCallbacks(it) }
            holdRun = null
            loopRun = null
        }

        private fun playDrum(type: Int) {
            Thread {
                try {
                    val sr = 22050
                    val dur = if (type == 2) 0.07 else if (type == 1) 0.20 else 0.24
                    val n = (sr * dur).toInt()
                    val buf = ShortArray(n)
                    var seed = (System.nanoTime() and 0x7FFFFFFF).toInt()
                    for (i in 0 until n) {
                        val t = i.toDouble() / sr
                        seed = seed * 1103515245 + 12345
                        val noise = ((seed ushr 16) and 0x7FFF) / 16384.0 - 1.0
                        val envClap = if (t < 0.014) exp(-t * 90.0) else if (t < 0.028) exp(-(t - 0.014) * 90.0) else exp(-(t - 0.028) * 18.0)
                        val tomPhase = ((95.0 + 145.0 * exp(-t * 16.0)) * t) % 1.0
                        val smp = when (type) {
                            0 -> sin(2.0 * PI * (46.0 + 114.0 * exp(-t * 22.0)) * t) * exp(-t * 14.0) * 0.95
                            1 -> noise * envClap * 0.85
                            2 -> noise * exp(-t * 55.0) * 0.55
                            else -> (4.0 * abs(tomPhase - 0.5) - 1.0) * exp(-t * 15.0) * 0.85
                        }
                        buf[i] = (smp.coerceIn(-1.0, 1.0) * Short.MAX_VALUE).toInt().toShort()
                    }
                    val track = AudioTrack.Builder()
                        .setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
                        .setAudioFormat(AudioFormat.Builder().setEncoding(AudioFormat.ENCODING_PCM_16BIT).setSampleRate(sr).setChannelMask(AudioFormat.CHANNEL_OUT_MONO).build())
                        .setBufferSizeInBytes(buf.size * 2)
                        .setTransferMode(AudioTrack.MODE_STATIC)
                        .build()
                    track.write(buf, 0, buf.size)
                    track.play()
                    Thread.sleep((dur * 1000).toLong() + 30)
                    track.release()
                } catch (_: Exception) {}
            }.start()
        }

        override fun onSensorChanged(e: SensorEvent) {
            if (e.sensor.type == Sensor.TYPE_ACCELEROMETER) {
                renderer?.setTilt((-e.values[0] / 6f).coerceIn(-1f, 1f), ((e.values[1] - 4.5f) / 6f).coerceIn(-1f, 1f))
            }
        }
        override fun onAccuracyChanged(s: Sensor?, a: Int) {}
        override fun onSurfaceDestroyed(h: SurfaceHolder) {
            stopGroove()
            sensorMgr?.unregisterListener(this)
            glView?.onDestroy()
            glView = null
            super.onSurfaceDestroyed(h)
        }
    }

    private class NeonShaderRenderer : GLSurfaceView.Renderer {
        private var prog = 0
        private var w = 1f
        private var h = 1f
        private val t0 = SystemClock.elapsedRealtime()
        @Volatile private var tx = 0.5f; @Volatile private var ty = 0.5f
        @Volatile private var ttx = 0.5f; @Volatile private var tty = 0.5f
        @Volatile private var pulse = 0f; @Volatile private var hold = 0f
        @Volatile private var down = false
        @Volatile private var tiltX = 0f; @Volatile private var tiltY = 0f
        @Volatile private var tTiltX = 0f; @Volatile private var tTiltY = 0f

        private val qBuf: FloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer().put(floatArrayOf(-1f, -1f, 1f, -1f, -1f, 1f, 1f, 1f)).apply { position(0) }

        private val vs = "attribute vec2 pos; void main(){ gl_Position=vec4(pos,0.0,1.0); }"
        private val fs = listOf(
            "precision highp float;",
            "uniform vec2 u_res, u_touch, u_tilt;",
            "uniform float u_time, u_pulse, u_hold;",
            "mat2 rot(float a){ float s=sin(a),c=cos(a); return mat2(c,-s,s,c); }",
            "float map(vec3 p){",
            "  float sb=u_hold*1.1;",
            "  p.xz*=rot(u_time*0.28+sb+u_tilt.x*1.4);",
            "  p.xy*=rot(u_time*0.19+sb*0.7+u_tilt.y*1.4);",
            "  float wv=sin(length(p)*6.0-u_time*6.0)*max(u_pulse,u_hold*0.35)*0.20;",
            "  vec3 q=p*2.4+vec3(0.0,0.0,u_time*0.6);",
            "  float g=dot(sin(q),cos(q.yzx))+dot(sin(q*2.1-u_time*0.8),cos(q.zxy*2.1))*0.45;",
            "  return max(length(p)-(1.15+wv), g*0.28);",
            "}",
            "void main(){",
            "  vec2 uv=(gl_FragCoord.xy-0.5*u_res)/min(u_res.x,u_res.y);",
            "  vec2 co=(u_touch-0.5)*0.8+u_tilt*0.5;",
            "  vec3 ro=vec3(co,-3.1+u_pulse*0.38), rd=normalize(vec3(uv-co*0.25,1.35));",
            "  vec3 col=vec3(0.015,0.004,0.035)+vec3(0.28,0.06,0.55)*exp(-length(uv-(u_touch-0.5)*0.6)*2.6)*(0.45+max(u_pulse,u_hold)*0.65);",
            "  float t=0.0;",
            "  for(int i=0;i<56;i++){",
            "    vec3 p=ro+rd*t; float d=map(p);",
            "    float sg=0.016/(0.025+abs(d));",
            "    vec3 lc=mix(vec3(0.62,0.18,0.98),vec3(0.95,0.22,0.75),0.5+0.5*sin(length(p)*3.5-u_time*1.5));",
            "    lc=mix(lc,vec3(0.10,0.88,1.0),clamp(u_pulse*0.85+smoothstep(1.1,1.4,length(p))*0.35,0.0,1.0));",
            "    col+=lc*sg*0.014;",
            "    if(d<0.003||t>5.5)break;",
            "    t+=max(d*0.68,0.022);",
            "  }",
            "  vec2 tuv=(u_touch-0.5)*vec2(u_res.x/min(u_res.x,u_res.y),u_res.y/min(u_res.x,u_res.y));",
            "  col+=vec3(0.25,0.90,1.0)*smoothstep(0.04,0.0,abs(length(uv-tuv)-(1.0-u_pulse)*0.9))*u_pulse*1.4;",
            "  gl_FragColor=vec4(pow(1.0-exp(-col*1.35),vec3(1.15)),1.0);",
            "}"
        ).joinToString("\n")

        fun onTouch(x: Float, y: Float, tr: Boolean, dn: Boolean) { ttx=x; tty=y; down=dn; if(tr) pulse=1f }
        fun triggerBeat(s: Float) { pulse = max(pulse, s) }
        fun setTilt(x: Float, y: Float) { tTiltX=x; tTiltY=y }

        override fun onSurfaceCreated(gl: GL10?, c: EGLConfig?) {
            fun sh(t: Int, s: String) = GLES20.glCreateShader(t).also { GLES20.glShaderSource(it, s); GLES20.glCompileShader(it) }
            prog = GLES20.glCreateProgram().also { GLES20.glAttachShader(it, sh(GLES20.GL_VERTEX_SHADER, vs)); GLES20.glAttachShader(it, sh(GLES20.GL_FRAGMENT_SHADER, fs)); GLES20.glLinkProgram(it) }
        }
        override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) { w=width.coerceAtLeast(1).toFloat(); h=height.coerceAtLeast(1).toFloat(); GLES20.glViewport(0,0,width,height) }
        override fun onDrawFrame(gl: GL10?) {
            val t = (SystemClock.elapsedRealtime() - t0) * 0.001f
            tx+=(ttx-tx)*0.14f; ty+=(tty-ty)*0.14f; tiltX+=(tTiltX-tiltX)*0.08f; tiltY+=(tTiltY-tiltY)*0.08f; pulse*=0.91f; hold+=((if(down)1f else 0f)-hold)*0.12f
            GLES20.glUseProgram(prog)
            val p = GLES20.glGetAttribLocation(prog, "pos")
            GLES20.glEnableVertexAttribArray(p); GLES20.glVertexAttribPointer(p, 2, GLES20.GL_FLOAT, false, 0, qBuf)
            GLES20.glUniform2f(GLES20.glGetUniformLocation(prog, "u_res"), w, h)
            GLES20.glUniform1f(GLES20.glGetUniformLocation(prog, "u_time"), t)
            GLES20.glUniform2f(GLES20.glGetUniformLocation(prog, "u_touch"), tx, ty)
            GLES20.glUniform1f(GLES20.glGetUniformLocation(prog, "u_pulse"), pulse)
            GLES20.glUniform1f(GLES20.glGetUniformLocation(prog, "u_hold"), hold)
            GLES20.glUniform2f(GLES20.glGetUniformLocation(prog, "u_tilt"), tiltX, tiltY)
            GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)
        }
    }
}
