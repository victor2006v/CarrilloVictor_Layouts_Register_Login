package com.victor.carrillovictor_register_login_layouts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class Exercise7LinearLayoutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise7_linear)

        findViewById<Button>(R.id.btnSendLinear).setOnClickListener {
            Toast.makeText(this, R.string.registration_complete, Toast.LENGTH_SHORT).show()
        }
    }
}