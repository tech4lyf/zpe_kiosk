package com.tech4lyf.zpe_kiosk;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.fingpay.microatmsdk.MicroAtmLoginScreen;
import com.fingpay.microatmsdk.utils.Constants;

import java.util.concurrent.TimeUnit;

public class MatmActivity extends AppCompatActivity {

    boolean isOpen=false;
    String amt="0";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matm);

        Intent intent = getIntent();
        if(intent != null) {
            Bundle extras = intent.getExtras();
            if(extras != null) {
                isOpen=true;
                amt = extras.getString("amt"); // Retrieve the value using the same key
                // Now you have the data
                Toast.makeText(this, "Amount::"+amt, Toast.LENGTH_SHORT).show();

            }
        }
        cardSwipe();


    }

    @Override
    protected void onResume() {
        super.onResume();
//        cardSwipe();

    }

    void cardSwipe()
    {
        String timeStamp = String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
        String txnId="ZPEATM" + timeStamp;

        Intent intent = new Intent(getApplicationContext(), MicroAtmLoginScreen.class);

        intent.putExtra(Constants.MERCHANT_USERID, "ZRT3324867");

        intent.putExtra(Constants.MERCHANT_PASSWORD, "122333");

        intent.putExtra(Constants.AMOUNT, amt);

        intent.putExtra(Constants.REMARKS, "");

        intent.putExtra(Constants.MOBILE_NUMBER, "7824043013");

        intent.putExtra(Constants.AMOUNT_EDITABLE, false);

        intent.putExtra(Constants.TXN_ID, txnId);

        intent.putExtra(Constants.SUPER_MERCHANTID, "1232");

        intent.putExtra(Constants.IMEI, "1234567890");

        intent.putExtra(Constants.LATITUDE, 13.1072);

        intent.putExtra(Constants.LONGITUDE, 80.1312);

        if(amt=="0") {
            intent.putExtra(Constants.TYPE, Constants.BALANCE_ENQUIRY);
        }
        else{
            intent.putExtra(Constants.TYPE, Constants.CASH_WITHDRAWAL);
        }

        Log.e("INTENT VALUES",intentToString(intent));

//                intent.putExtra(Constants.MICROATM_MANUFACTURER, Constants.MoreFun);

        startActivityForResult(intent,123);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        Toast.makeText(this, "App EXIT", Toast.LENGTH_SHORT).show();


    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (resultCode == RESULT_OK && requestCode == 123) {

                Bundle bundle = data.getExtras();
                if (bundle != null) {
                    for (String key : bundle.keySet()) {
                        Log.e("Tag", key + " : " + (bundle.get(key) != null ? bundle.get(key) : "NULL"));
                    }

                    String type = bundle.getString("TRANS_TYPE", "");
                    String msg = bundle.getString("MESSAGE", "");
                    Boolean status = bundle.getBoolean("TRANS_STATUS", false);

                    Log.e("CARDSTATUS", String.valueOf(status));
                    Log.e("CARDTYPE", type);
                    Log.e("CARDMESSAGE", msg);


                    if (status == true) {
                        if (type.equals("WDLS")) {
                            if (msg.equals("Request Completed")) {
                                Toast.makeText(getApplicationContext(), "Transaction Success!", Toast.LENGTH_SHORT).show();
                                try {
//                                    dispense();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } else {
//                        Toast.makeText(getActivity(), "Transaction failed! due to "+msg, Toast.LENGTH_SHORT).show();
//                        sendMqtt("{\"devid\":\""+macid+"\",\"devtype\":\"esp\",\"cmd\":\"card_off\"}","dayatm");
////                        Toast.makeText(getActivity(), ""+msg, Toast.LENGTH_SHORT).show();
                    }


//                Log.e("RESP", data.getExtras().keySet().toString());
//                new CheckTXN().execute();
                }
            }
            finish();

//                Log.e("RESP", data.getExtras().keySet().toString());
//                new CheckTXN().execute();
//
//
//            }
//        }
        }
        catch (Exception ex)
        {
            ex.toString();
            Toast.makeText(getApplicationContext(), "Something went wrong!", Toast.LENGTH_SHORT).show();
        }
//        new CheckTXN().execute();
    }

    public static String intentToString(Intent intent) {
        if (intent == null)
            return "";

        StringBuilder stringBuilder = new StringBuilder("action: ")
                .append(intent.getAction())
                .append(" data: ")
                .append(intent.getDataString())
                .append(" extras: ")
                ;
        for (String key : intent.getExtras().keySet())
            stringBuilder.append(key).append("=").append(intent.getExtras().get(key)).append(" ");

        return stringBuilder.toString();

    }

}