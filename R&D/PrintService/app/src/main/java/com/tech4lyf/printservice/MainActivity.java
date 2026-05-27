package com.tech4lyf.printservice;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            String extraData = getIntent().getStringExtra("rId");
            if (extraData != null) {
                Toast.makeText(this, "Received data: " + extraData, Toast.LENGTH_LONG).show();

                PrintHelper printHelper = new PrintHelper(getIntent().getStringExtra("rId"),
                        getIntent().getStringExtra("txnId"),
                        getIntent().getStringExtra("amt"),
                        getIntent().getBooleanExtra("isWalTxn",false),
                        getIntent().getStringExtra("tType"),
                        getIntent().getStringExtra("wBal"),
                        getApplicationContext());
                finish();
            } else {
                Toast.makeText(this, "Use Master App", Toast.LENGTH_LONG).show();
                finish();

            }
        }
        catch (Exception ex)
        {
            Toast.makeText(this, "Use Master App", Toast.LENGTH_LONG).show();
            finish();
        }

//        printHelper.print();

    }
}