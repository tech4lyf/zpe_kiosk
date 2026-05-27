package com.tech4lyf.zpe_kiosk;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fingpay.microatmsdk.MicroAtmLoginScreen;
import com.fingpay.microatmsdk.utils.Constants;

import java.util.concurrent.TimeUnit;

public class MatmActivity1 extends AppCompatActivity {

    boolean isOpen=false;
    String amt="0";
    String rId="";
    String cmpin="";
    String action="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matm);

        Intent intent = getIntent();
        Log.e("INTENTTOSTRING",""+intentToString(intent));
        if(intent != null) {
            Bundle extras = intent.getExtras();
            Log.e("PARAMSZ",""+intentToString(intent));
            if(extras != null) {
                isOpen=true;
                amt = extras.getString("amt"); // Retrieve the value using the same key
                cmpin= extras.getString("cmpin"); // Retrieve the value using the same key
                rId = extras.getString("retId"); // Retrieve the value using the same key
                // Now you have the data
//                if(amt=="0"){
//                    action="BE"
//                }
//                else if(amt.){
//                    action="CW"
//                }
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

        Log.e("RETID",""+rId);
        Log.e("CMPIN",""+cmpin);
        String timeStamp = String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
        String txnId="ZPEATM" + timeStamp;

        Log.e("TXNID1",txnId);

        Intent intent = new Intent(getApplicationContext(), MicroAtmLoginScreen.class);

        intent.putExtra(Constants.MERCHANT_USERID, rId);

        intent.putExtra(Constants.MERCHANT_PASSWORD, cmpin);

//        intent.putExtra(Constants.AMOUNT, amt);

        intent.putExtra(Constants.REMARKS, "");

        intent.putExtra(Constants.MOBILE_NUMBER, "7824043013");

        intent.putExtra(Constants.AMOUNT_EDITABLE, false);

        intent.putExtra(Constants.TXN_ID, txnId);

        intent.putExtra(Constants.SUPER_MERCHANTID, "1232");

        intent.putExtra(Constants.IMEI, "1234567890");

        intent.putExtra(Constants.LATITUDE, 13.1072);

        intent.putExtra(Constants.LONGITUDE, 80.1312);

        if(amt.equals("0")) {
            intent.putExtra(Constants.TYPE, Constants.BALANCE_ENQUIRY);
        }
        else{
            intent.putExtra(Constants.AMOUNT, amt);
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

        String type="";
        String message="";
        Boolean status=false;
        Double bal=0.0;

        try {
            if (resultCode == RESULT_OK && requestCode == 123) {

                Bundle bundle = data.getExtras();
                if (bundle != null) {
                    for (String key : bundle.keySet()) {
                        Log.e("Tag", key + " : " + (bundle.get(key) != null ? bundle.get(key) : "NULL"));
                    }

                    type = bundle.getString("TRANS_TYPE", "");
                    message = bundle.getString("MESSAGE", "");
                    status = bundle.getBoolean("TRANS_STATUS", false);
                    bal = bundle.getDouble("BALANCE_AMOUNT", 0.0);

                    Log.d("CARDSTATUS1", String.valueOf(status));
                    Log.d("CARDTYPE", type);
                    Log.d("CARDMESSAGE", message);
                    Log.d("CARDBALANCE", ""+bal);


                    if (status == true) {
                        if (type.equals("WDLS")) {
                            if (message.equals("Request Completed")) {
                                Toast.makeText(getApplicationContext(), "Transaction Success!", Toast.LENGTH_SHORT).show();
                                try {

                                    sendResultToActivityA(status, type, message,bal);
//                                    dispense();

                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        if (type.equals("BAL")) {
                            if (message.equals("Request Completed")) {
                                Toast.makeText(getApplicationContext(), "Transaction Success!", Toast.LENGTH_SHORT).show();
                                try {

                                    sendResultToActivityA(status, type, message,bal);
//                                    dispense();

                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } else {
                        Toast.makeText(getApplicationContext(), "Transaction failed! due to "+message, Toast.LENGTH_SHORT).show();
//                        sendMqtt("{\"devid\":\""+macid+"\",\"devtype\":\"esp\",\"cmd\":\"card_off\"}","dayatm");
////                        Toast.makeText(getActivity(), ""+msg, Toast.LENGTH_SHORT).show();
                    }


//                Log.e("RESP", data.getExtras().keySet().toString());
//                new CheckTXN().execute();
                }
            }
//            finish();



//                Log.e("RESP", data.getExtras().keySet().toString());
//                new CheckTXN().execute();
//
//
//            }
//        }
        }
        catch(NullPointerException ex)
        {
            Log.e("ERROR1",ex.toString());
        }
//        catch (Exception ex)
//        {
//            ex.toString();
//            Log.e("ERROR1",ex.toString());
//            Toast.makeText(getApplicationContext(), "Something went wrong!!"+ex.toString(), Toast.LENGTH_SHORT).show();
//        }
//        new CheckTXN().execute();
        finish();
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

    private void sendResultToActivityA(boolean status, String type, String message,double bal) {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("CARD_STATUS", status);
        resultIntent.putExtra("CARD_TYPE", type);
        resultIntent.putExtra("CARD_MESSAGE", message);
        resultIntent.putExtra("CARD_BAL", bal);
        setResult(RESULT_OK, resultIntent);

    }

}