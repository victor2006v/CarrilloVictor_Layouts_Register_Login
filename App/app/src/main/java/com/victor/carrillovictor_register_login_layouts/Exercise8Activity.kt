package com.victor.carrillovictor_register_login_layouts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class Exercise8Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise8)

        val etUser = findViewById<EditText>(R.id.etUsernameEx8)
        val etPass = findViewById<EditText>(R.id.etPasswordEx8)
        val btnConfirm = findViewById<Button>(R.id.btnConfirmEx8)

        btnConfirm.setOnClickListener {
            val user = etUser.text.toString()
            val pass = etPass.text.toString()
            val message = "User: $user, Password: $pass"
            
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            Log.d("Exercise8", message)
        }
    }
}