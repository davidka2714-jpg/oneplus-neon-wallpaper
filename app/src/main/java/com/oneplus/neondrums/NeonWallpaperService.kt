package com.oneplus.neondrums

import android.graphics.*
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Handler
import android.os.Looper
import android.service.wallpaper.WallpaperService
import android.view.MotionEvent
import android.view.SurfaceHolder
import kotlin.math.*

class NeonWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine = NeonEngine()

    inner class NeonEngine : Engine() {
        private val handler = Handler(Looper.getMainLooper())
        private var visible = false
        private var time = 0f
        private var beatPulse = 0f
        private var isHolding = false
        private var beatStep = 0
        private var lastAutoBeat = 0L

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG)

        private val drawRunner = object : Runnable {
            override fun run() {
                drawFrame()
                if (visible) {
                    handler.postDelayed(this, 16L)
                }
            }
        }

        override fun onVisibilityChanged(visible: Boolean) {
            this.visible = visible
            if (visible) {
                handler.post(drawRunner)
            } else {
                handler.removeCallbacks(drawRunner)
            }
        }

        override fun onSurfaceDestroyed(holder: SurfaceHolder) {
            super.onSurfaceDestroyed(holder)
            visible = false
            handler.removeCallbacks(drawRunner)
        }

        override fun onTouchEvent(event: MotionEvent) {
            val holder = surfaceHolder ?: return
            val frame = holder.surfaceFrame
            val w = frame.width().coerceAtLeast(1)
            val h = frame.height().coerceAtLeast(1)

            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    isHolding = true
                    lastAutoBeat = System.currentTimeMillis()
                    val right = event.x > w / 2f
                    val bottom = event.y > h / 2f
                    val drum = when {
                        !right && !bottom -> 0
                        right && !bottom -> 1
                        !right && bottom -> 2
                        else -> 3
                    }
                    playDrum(drum)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    isHolding = false
                }
            }
            super.onTouchEvent(event)
        }

        private fun drawFrame() {
            val holder = surfaceHolder ?: return
            val canvas = try {
                holder.lockCanvas()
            } catch (e: Exception) {
                null
            } ?: return

            try {
                val w = canvas.width.toFloat()
                val h = canvas.height.toFloat()
                val cx = w / 2f
                val cy = h / 2f

                time += 0.035f
                beatPulse *= 0.88f

                if (isHolding && System.currentTimeMillis() - lastAutoBeat > 240L) {
                    lastAutoBeat = System.currentTimeMillis()
                    playDrum(beatStep % 4)
                    beatStep++
                }

                // Глубокий космический фон
                canvas.drawColor(Color.rgb(8, 10, 20))

                // Пульсирующее неоновое свечение за сферой
                val baseRadius = min(w, h) * (0.28f + beatPulse * 0.09f)
                val gradient = RadialGradient(
                    cx, cy, baseRadius * 1.8f,
                    intArrayOf(
                        Color.argb(140, 0, 230, 255),
                        Color.argb(80, 180, 0, 255),
                        Color.TRANSPARENT
                    ),
                    floatArrayOf(0.1f, 0.55f, 1f),
                    Shader.TileMode.CLAMP
                )
                glowPaint.shader = gradient
                canvas.drawCircle(cx, cy, baseRadius * 1.8f, glowPaint)

                // Вращающиеся 3D-кольца вокруг центра
                paint.style = Paint.Style.STROKE
                for (i in 0 until 5) {
                    val angle = time * (1f + i * 0.25f) + i
                    val rx = baseRadius * (1.1f + i * 0.14f)
                    val ry = rx * (0.35f + 0.25f * sin(angle))
                    paint.strokeWidth = 3f + beatPulse * 4f
                    paint.color = if (i % 2 == 0) {
                        Color.argb(190, 0, 240, 255)
                    } else {
                        Color.argb(190, 230, 40, 255)
                    }
                    canvas.save()
                    canvas.rotate(sin(time * 0.7f + i) * 35f, cx, cy)
                    canvas.drawOval(cx - rx, cy - ry, cx + rx, cy + ry, paint)
                    canvas.restore()
                }

                // Центральное неоновое ядро (3D-сфера)
                paint.style = Paint.Style.FILL
                val coreGrad = RadialGradient(
                    cx - baseRadius * 0.25f, cy - baseRadius * 0.25f, baseRadius,
                    intArrayOf(
                        Color.rgb(180, 255, 255),
                        Color.rgb(0, 180, 255),
                        Color.rgb(120, 0, 220),
                        Color.rgb(15, 10, 35)
                    ),
                    floatArrayOf(0f, 0.35f, 0.75f, 1f),
                    Shader.TileMode.CLAMP
                )
                paint.shader = coreGrad
                canvas.drawCircle(cx, cy, baseRadius * 0.78f, paint)
                paint.shader = null

                // Подсказки зон барабанов по 4 углам
                paint.color = Color.argb(110, 255, 255, 255)
                paint.textSize = w * 0.036f
                paint.textAlign = Paint.Align.CENTER
                canvas.drawText("KICK", w * 0.25f, h * 0.16f, paint)
                canvas.drawText("CLAP", w * 0.75f, h * 0.16f, paint)
                canvas.drawText("HI-HAT", w * 0.25f, h * 0.88f, paint)
                canvas.drawText("TOM", w * 0.75f, h * 0.88f, paint)

            } finally {
                holder.unlockCanvasAndPost(canvas)
            }
        }

        private fun playDrum(type: Int) {
            beatPulse = 1.0f
            Thread {
                try {
                    val sampleRate = 22050
                    val durationSec = if (type == 2) 0.08 else 0.18
                    val numSamples = (sampleRate * durationSec).toInt()
                    val buffer = ShortArray(numSamples)
                    var noiseSeed = 12345

                    for (i in 0 until numSamples) {
                        val t = i.toDouble() / sampleRate
                        val env = exp(-t * (if (type == 2) 45.0 else 18.0))
                        noiseSeed = (noiseSeed * 1103515245 + 12345)
                        val noise = ((noiseSeed shr 16) and 0x7FFF) / 16384.0 - 1.0

                        val sample = when (type) {
                            0 -> sin(2.0 * PI * (130.0 * exp(-t * 14.0) + 42.0) * t) * env
                            1 -> (noise * 0.75 + sin(2.0 * PI * 210.0 * t) * 0.25) * env
                            2 -> noise * env * 0.6
                            else -> sin(2.0 * PI * (220.0 * exp(-t * 9.0) + 85.0) * t) * env
                        }
                        buffer[i] = (sample.coerceIn(-1.0, 1.0) * Short.MAX_VALUE * 0.85).toInt().toShort()
                    }

                    val track = AudioTrack.Builder()
                        .setAudioAttributes(
                            AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_GAME)
                                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                                .build()
                        )
                        .setAudioFormat(
                            AudioFormat.Builder()
                                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                                .setSampleRate(sampleRate)
                                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                                .build()
                        )
                        .setBufferSizeInBytes(buffer.size * 2)
                        .setTransferMode(AudioTrack.MODE_STATIC)
                        .build()

                    track.write(buffer, 0, buffer.size)
                    track.play()
                    Thread.sleep((durationSec * 1000).toLong() + 30)
                    track.release()
                } catch (_: Exception) {
                }
            }.start()
        }
    }
}
