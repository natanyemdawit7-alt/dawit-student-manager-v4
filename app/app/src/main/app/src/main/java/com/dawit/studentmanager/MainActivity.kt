package com.dawit.studentmanager

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Dawit Student Manager"
            textSize = 22f
            setPadding(32, 64, 32, 32)
        }
        setContentView(tv)
    }
}
