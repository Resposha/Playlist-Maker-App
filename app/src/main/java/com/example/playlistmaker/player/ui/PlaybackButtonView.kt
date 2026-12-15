package com.example.playlistmaker.player.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import androidx.annotation.AttrRes
import androidx.annotation.StyleRes
import com.example.playlistmaker.R

class PlaybackButtonView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes defStyleAttr: Int = 0,
    @StyleRes defStyleRes: Int = 0,
) : View(context, attrs, defStyleAttr, defStyleRes) {
    private val playImage: Drawable?
    private val pauseImage: Drawable?
    private var isPlaying: Boolean = false

    init {
        context.theme.obtainStyledAttributes(
            attrs,
            R.styleable.PlaybackButtonView,
            defStyleAttr,
            defStyleRes
        ).apply {
            try {
                playImage = getDrawable(R.styleable.PlaybackButtonView_playImageResId)
                pauseImage = getDrawable(R.styleable.PlaybackButtonView_pauseImageResId)
            } finally {
                recycle()
            }
        }

        isClickable = true
        isFocusable = true
        updateContentDescription()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        playImage?.setBounds(0, 0, w, h)
        pauseImage?.setBounds(0, 0, w, h)
    }

    override fun onDraw(canvas: Canvas) {
        val currentImage = if (isPlaying) pauseImage else playImage
        currentImage?.draw(canvas)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (!isEnabled) return false

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                return true
            }
            MotionEvent.ACTION_UP -> {
                performClick()
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    override fun getAccessibilityClassName(): CharSequence {
        return Button::class.java.name
    }

    private fun updateContentDescription() {
        contentDescription = context.getString(
            if (isPlaying) R.string.pause else R.string.play
        )
    }

    fun setPlaying(isPlaying: Boolean) {
        if (this.isPlaying != isPlaying) {
            this.isPlaying = isPlaying
            updateContentDescription()
            invalidate()
        }
    }
}