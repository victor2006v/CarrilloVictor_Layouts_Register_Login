package com.victor.carrillovictor_register_login_layouts

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class Exercise7MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise7_menu)

        findViewById<Button>(R.id.btnLinear).setOnClickListener {
            startActivity(Intent(this, Exercise7LinearLayoutActivity::class.java))
        }
        findViewById<Button>(R.id.btnRelative).setOnClickListener {
            startActivity(Intent(this, Exercise7RelativeLayoutActivity::class.java))
        }
        findViewById<Button>(R.id.btnConstraint).setOnClickListener {
            startActivity(Intent(this, Exercise7ConstraintLayoutActivity::class.java))
        }
    }
}