package com.victor.carrillovictor_register_login_layouts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class Exercise7RelativeLayoutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise7_relative)

        findViewById<Button>(R.id.btnSendRelative).setOnClickListener {
            Toast.makeText(this, R.string.registration_complete, Toast.LENGTH_SHORT).show()
        }
    }
}