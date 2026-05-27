package com.tech4lyf.zpe_matm

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import com.google.gson.Gson
import com.sdk.matmsdk.ui.MatmActivity
import com.sdk.matmsdk.utils.MATMOnFinishListener
import com.sdk.matmsdk.utils.MatmSdkConstants
import io.flutter.embedding.android.FlutterActivity
import io.flutter.plugin.common.MethodChannel
import org.json.JSONObject
import org.koin.android.java.KoinAndroidApplication
import org.koin.core.KoinApplication
import org.koin.core.context.GlobalContext.startKoin
import com.sdk.matmsdk.di.matmModule


class MainActivity: FlutterActivity(), MATMOnFinishListener {
    private val CHANNEL = "com.tech4lyf.zpe_matm"
    private val REQUEST_CODE_MATM = 103
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val koin: KoinApplication = KoinAndroidApplication
            .create(this)
            .modules(matmModule)

        startKoin(koin)
        MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            if (call.method == "openMatmActivity") {
                val amt = call.argument<String>("amt")
                val rId = call.argument<String>("retId")
                val type = call.argument<String>("type")
                val txnId = call.argument<String>("txnId")
                Toast.makeText(applicationContext,"AMOUNT::${amt}", Toast.LENGTH_SHORT).show()
//                openMatmActivity(amt)
//                startMatmActivity(type,amt,rId,txnId)
                callMATMSDKApp(type,rId,amt,txnId)
                // Use parameterValue as needed
                // Your code to open the MatmActivity
            }
        }
    }

    private fun startMatmActivity(type:String?,amt:String?,rId:String?,txnId:String?) {
        val intent = Intent(this, MAtmActivity::class.java)
        intent.putExtra("type", type) // Example amount, replace with your data
        intent.putExtra("amt", amt) // Example amount, replace with your data
        intent.putExtra("rId", rId) // Example amount, replace with your data
        intent.putExtra("txnId", txnId) // Example amount, replace with your data
        if(type.equals("0")) {
            Toast.makeText(applicationContext, "BALANCE ENQUIRY",Toast.LENGTH_LONG).show()
        }
        else{
            Toast.makeText(applicationContext, "CASH WITHDRAW",Toast.LENGTH_LONG).show()
        }
        startActivityForResult(intent, REQUEST_CODE_MATM)
    }

    private fun callMATMSDKApp(type: String?, rId: String?, amt: String?, txnId: String?) {
        if (false) {

        } else {

        }
        val dataModel = DataModel()
        //        if (false) {
//            dataModel.setTransactionType("0");
//            dataModel.setTransactionAmount("0");
//        } else if (true) {
        dataModel.transactionType = type
        dataModel.transactionAmount = amt
//        }


//
        dataModel.applicationType = ""
        dataModel.device_type = "" +
                "Wiseasy"
        dataModel.userName = rId
        dataModel.loginID = rId //Sdk user
        dataModel.clientID = "3XtB2wnkGFZA1F6y48sM8KL1JAuTTg5fySMJTVDTqeXNqzcx" //Client ID
        dataModel.clientSecret = "37yIJDMWQo5dLm0WMKa1tVwfdEeEdHIiZgiRCx5l0RWpa4b2fsyFIdXgnzRsaEJF" //Client Secret key
        dataModel.apiUserName = "izetpeapi"
        dataModel.shop_name = "ZPE"
        dataModel.brand_name = "iServeU"
        dataModel.device_name = "Wiseasy"
        dataModel.clientRefID = txnId
        dataModel.paramB = "branch1"
        dataModel.paramC = "loanID1234"
        dataModel.user_mobile_number = "9962571648"
        dataModel.skipReceipt = true
        MatmSdkConstants.Companion.MATMOnFinishListener=this
        val intent = Intent(this, MatmActivity::class.java)
        val gson = Gson()
        val getdata = gson.toJson(dataModel)
        intent.putExtra("data", getdata)
        Log.e("DMUSER",dataModel.userName);
        Log.e("DMUSER",dataModel.loginID);
        startActivity(intent)
    }

    override fun onMatmSDKFinish(s: String?, s1: String?, s2: String?, jsonObject: JSONObject?) {
        Log.e("S", s.toString())
        Log.e("S1", s1.toString())
        Log.e("S2", s2.toString())
        Log.e("JSONOBJ", jsonObject.toString())
        Toast.makeText(this, "Txn Completed", Toast.LENGTH_SHORT).show()
        sendResp(jsonObject)

    }

    fun sendResp(jsonObject: JSONObject?){
//        MethodChannel("channel_name").invokeMethod("callback_method", {})
        val parameters = hashMapOf<String, Any?>(
            "flag" to jsonObject!!["flag"],
            "tId" to jsonObject!!["TRANSACTION_ID"],
            "tType" to jsonObject!!["TRANSACTION_TYPE"],
            "tAmt" to jsonObject!!["TRANSACTION_AMOUNT"],
            "bAmt" to jsonObject!!["AMOUNT"],
            "msg" to jsonObject!!["status_code"],
        )
        MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
            .invokeMethod("matmResponse", parameters )
    }





}
