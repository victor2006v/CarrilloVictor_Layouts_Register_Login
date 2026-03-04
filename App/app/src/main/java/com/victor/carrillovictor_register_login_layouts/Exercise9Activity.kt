package com.victor.carrillovictor_register_login_layouts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class Exercise9Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise9)

        findViewById<Button>(R.id.btnSendEx9).setOnClickListener {
            Toast.makeText(this, R.string.registration_complete, Toast.LENGTH_SHORT).show()
        }
    }
}