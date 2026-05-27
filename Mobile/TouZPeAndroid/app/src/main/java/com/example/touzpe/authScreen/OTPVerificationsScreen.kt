package com.example.touzpe.authScreen

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.widget.AppCompatButton
import com.example.touzpe.R
import com.example.touzpe.deskboard.HomeScreen

class OTPVerificationsScreen : AppCompatActivity() {
    private lateinit var  btnLogin:AppCompatButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otpverifications_screen)
        init()
    }
    private fun init(){
        btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener {
            startActivity(Intent(this,HomeScreen::class.java))
        }
    }
}