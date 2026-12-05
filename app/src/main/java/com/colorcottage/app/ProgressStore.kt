package com.colorcottage.app

import android.content.Context

class ProgressStore(private val context: Context) {
    fun isCompleted(page: ColoringPage): Boolean {
        return context.getSharedPreferences("color_cottage_progress", Context.MODE_PRIVATE)
            .getBoolean("completed_${page.name}", false)
    }

    fun setCompleted(page: ColoringPage, completed: Boolean) {
        context.getSharedPreferences("color_cottage_progress", Context.MODE_PRIVATE)
            .edit()
            .putBoolean("completed_${page.name}", completed)
            .apply()
    }
}
