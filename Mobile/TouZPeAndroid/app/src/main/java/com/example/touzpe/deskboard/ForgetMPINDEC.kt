package com.example.touzpe.deskboard

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.widget.AppCompatButton
import com.example.touzpe.R

class ForgetMPINDEC : AppCompatActivity() {
    private lateinit var btnSendOTP: AppCompatButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forget_mpindec)
        init()
    }
    private fun init(){
        btnSendOTP=findViewById(R.id.btnLogin)

        btnSendOTP.setOnClickListener {
            startActivity(Intent(this, AlForgetMPIN::class.java))
            finish()
        }

    }
}