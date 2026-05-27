package com.tech4lyf.zpe_kiosk;

import static org.koin.core.context.DefaultContextExtKt.startKoin;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;
import org.koin.android.java.KoinAndroidApplication;
import org.koin.core.KoinApplication;

import java.util.Random;
import com.google.gson.Gson;

import com.sdk.matmsdk.di.MatmModuleKt;
import com.sdk.matmsdk.ui.MatmActivity;
import com.sdk.matmsdk.utils.MATMOnFinishListener;
import com.sdk.matmsdk.utils.MatmSdkConstants;

public class MAtmActivity extends AppCompatActivity implements MATMOnFinishListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_matm);

        KoinApplication koin = KoinAndroidApplication
                .create(this)
                .modules(MatmModuleKt.getMatmModule());

        startKoin(koin);

        Intent intent = getIntent();

        String type="";
        String rId="";
        String amt="";
        String txnId="";

        Log.e("INTENTTOSTRING",""+intentToString(intent));
        if(intent != null) {
            Bundle extras = intent.getExtras();
            if(extras != null) {

                type = extras.getString("type"); // Retrieve the value using the same key
                rId= extras.getString("rId"); // Retrieve the value using the same key
                amt = extras.getString("amt"); // Retrieve the value using the same key
                txnId = extras.getString("txnId"); // Retrieve the value using the same key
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

        callMATMSDKApp(type,rId,amt,txnId);

    }


    private void callMATMSDKApp(String type,String rId,String amt,String txnId) {
        if (false) {

        } else {

        }
        DataModel dataModel = new DataModel();
//        if (false) {
//            dataModel.setTransactionType("0");
//            dataModel.setTransactionAmount("0");
//        } else if (true) {
            dataModel.setTransactionType(type);
            dataModel.setTransactionAmount(amt);
//        }
        Random random = new Random();

        // Generating a random integer between 0 (inclusive) and 100 (exclusive)
        int randomNumber = random.nextInt(100);

//
        dataModel.setApplicationType("");
        dataModel.setDevice_type("Wiseasy");
        dataModel.setUserName(rId);
        dataModel.setLoginID(rId); //Sdk user
        dataModel.setClientID("3XtB2wnkGFZA1F6y48sM8KL1JAuTTg5fySMJTVDTqeXNqzcx"); //Client ID
        dataModel.setClientSecret("37yIJDMWQo5dLm0WMKa1tVwfdEeEdHIiZgiRCx5l0RWpa4b2fsyFIdXgnzRsaEJF");//Client Secret key
        dataModel.setApiUserName("izetpeapi");
        dataModel.setShop_name("ZPE");
        dataModel.setBrand_name("iServeU");
        dataModel.setDevice_name("Wiseasy");
        dataModel.setClientRefID(txnId);
        dataModel.setParamB("branch1");
        dataModel.setParamC("loanID1234");
        dataModel.setUser_mobile_number("9962571648");
        dataModel.setSkipReceipt(true);
        MatmSdkConstants.Companion.setMATMOnFinishListener(this);
        Intent intent = new Intent(MAtmActivity.this, MatmActivity.class);
        Gson gson = new Gson();
        String getdata = gson.toJson(dataModel);
        intent.putExtra("data", getdata);
        startActivity(intent);
    }

    @Override
    public void onMatmSDKFinish(@Nullable String s, @Nullable String s1, @Nullable String s2, @Nullable JSONObject jsonObject) {
        Log.e("S",s);
        Log.e("S1",s1);
        Log.e("S2",s2);
        Log.e("JSONOBJ",jsonObject.toString());
        Toast.makeText(this, "Txn Completed", Toast.LENGTH_SHORT).show();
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