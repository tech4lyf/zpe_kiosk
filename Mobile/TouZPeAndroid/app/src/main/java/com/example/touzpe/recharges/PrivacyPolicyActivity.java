package com.example.touzpe.recharges;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.touzpe.R;

public class PrivacyPolicyActivity extends AppCompatActivity {
    private WebView webView;
    String receivedData="";

    private TextView tv_titile;
    private ImageView iv_back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacy_policy);
        bindview();
    }
    private void bindview(){
        webView = findViewById(R.id.webView);
        tv_titile = findViewById(R.id.tv_titile);
        iv_back  =findViewById(R.id.iv_back);

        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });


        // Inside PrivacyPolicyActivity

// Retrieve the data from the intent
         receivedData = getIntent().getStringExtra("URL");
         String titile = getIntent().getStringExtra("titile");
         webView.loadUrl(receivedData);


        tv_titile.setText(""+titile);

// Now you can use the receivedData in your PrivacyPolicyActivity


    }
}