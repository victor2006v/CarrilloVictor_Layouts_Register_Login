package com.victor.carrillovictor_register_login_layouts

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class Exercise10MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise10_menu)

        findViewById<Button>(R.id.btnHorizontal).setOnClickListener {
            startActivity(Intent(this, Exercise10HorizontalActivity::class.java))
        }
        findViewById<Button>(R.id.btnVertical).setOnClickListener {
            startActivity(Intent(this, Exercise10VerticalActivity::class.java))
        }
    }
}