package com.moussa79m.ecommerce_app

import android.content.Context
import android.widget.Toast

class AppUtils {
    fun showToast(context: Context, message: String) {
        Toast.makeText(context,message, Toast.LENGTH_LONG).show()
    }
}