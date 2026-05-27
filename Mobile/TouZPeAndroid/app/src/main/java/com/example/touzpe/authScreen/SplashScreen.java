package com.example.touzpe.authScreen;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;

import com.example.touzpe.MainActivity;
import com.example.touzpe.R;
import com.example.touzpe.deskboard.HomeScreen;
import com.example.touzpe.testing.Testing;
import com.example.touzpe.testing.TestingTwo;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;

public class SplashScreen extends AppCompatActivity {
    public PrefManager prefManager;

    private static final int SPLASH_DURATION = 2000; // 2 seconds


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_splash_screen);
        prefManager = new PrefManager(this);

        String token = prefManager.getString(Constants.userID);

        if (token != null) {
            splash_screen_home();
        } else {
            splash_screen_login();
        }

    }
    private void splash_screen_home() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i = new Intent(SplashScreen.this, Testing.class);
                startActivity(i);
                finish();
            }
        }, 2000);
    }
    private void splash_screen_login() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i = new Intent(SplashScreen.this, LoginScreen.class);
                startActivity(i);
                finish();
            }
        }, 2000);
    }
}