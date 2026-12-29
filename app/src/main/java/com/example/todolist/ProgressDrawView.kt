package com.example.todolist

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.RectF
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class ProgressDrawView(context: Context, attrs: AttributeSet? = null /*status: String*/) :
    View(context, attrs) {

    var status = "In-Progress"

    var nextX = 50f
    var nextY = 50f
    val bwidth = 200
    val bheight = 200
    var bitmap: Bitmap
    var rect: RectF

    init {
        var id = R.drawable.task_in_progress

        if (status == "Complete") {
            id = R.drawable.task_completed
        } else if (status == "Incomplete") {
            id = R.drawable.task_incomplete
        }

        val options = BitmapFactory.Options()
        options.inSampleSize = 3

        bitmap = BitmapFactory.decodeResource(
            getResources(),
            id,
            options
        )
        //Draw bitmap in rectangle
        rect = RectF()
        rect.left = nextX
        rect.right = nextY
        rect.top = nextX + bwidth
        rect.bottom = nextY + bheight
    }

    override fun onDraw(canvas: Canvas) {
        canvas.drawBitmap(bitmap,nextX, nextY, null)
        //canvas.drawBitmap(bitmap, null, rect, null)
    }
}