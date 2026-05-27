package com.tech4lyf.zpe_kiosk

import android.R
import android.app.Activity
import android.app.AlertDialog
import android.app.PendingIntent
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import com.fingpay.microatmsdk.MicroAtmLoginScreen
import com.fingpay.microatmsdk.utils.Constants
import com.google.gson.Gson
import com.hoho.android.usbserial.driver.UsbSerialPort
import com.hoho.android.usbserial.driver.UsbSerialProber
import com.sdk.matmsdk.di.matmModule
import com.sdk.matmsdk.ui.MatmActivity
import com.sdk.matmsdk.utils.MATMOnFinishListener
import com.sdk.matmsdk.utils.MatmSdkConstants
import com.tech4lyf.zpe_kiosk.PosUsbPrinter.posSetup
import dev.testing.cashinoprinter.bill.BillData
import dev.testing.cashinoprinter.bill.generateImage
import io.flutter.embedding.android.FlutterActivity
import io.flutter.plugin.common.MethodChannel
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import org.koin.android.java.KoinAndroidApplication.create
import org.koin.core.context.startKoin
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.random.Random


class MainActivity : FlutterActivity(), MATMOnFinishListener {
    private val CHANNEL = "com.tech4lyf.zpe_kiosk"
    var UsbRelayModules: Array<UsbDevice>? = null
    private val CODE = 1
    var _bundle: Bundle? = null
    var relMgr:RelayManager = RelayManager(context);

    private val REQUEST_CODE = 101 // Request code to identify response from App B
    private val REQUEST_CODE_MATM = 103 // Request code to identify response from App B
    private val REQUEST_CODEAEPS = 102 // Request code to identify response from App B
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val koin = create(this)
            .modules(matmModule)

        startKoin(koin)


        MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            if (call.method == "openAcceptActivity") {
                val lAmt = call.argument<Int>("lAmt")
                openAcceptActivity(lAmt)
            }
            else if (call.method == "printReceipt") {
                val amt = call.argument<String>("amt")
                val rId = call.argument<String>("retId")
                val type = call.argument<String>("type")
                val txnId = call.argument<String>("txnId")
                val isWal = call.argument<Boolean>("isWalTxn")
                val wBal = call.argument<String>("wBal")
                _printReceipt(amt,rId,txnId,type,isWal,wBal);
            }
            else if (call.method == "openMatmActivity") {
                Log.e("PARAMS",""+call.arguments);
                val amt = call.argument<String>("amt")
                val rId = call.argument<String>("retId")
                val type = call.argument<String>("type")
                val txnId = call.argument<String>("txnId")
                val dev = call.argument<String>("dev")
                Toast.makeText(applicationContext,"AMOUNT::${amt} DEV::${dev}", Toast.LENGTH_SHORT).show()
//                openMatmActivity(amt)
//                startMatmActivity(type,amt,rId,txnId)
                callMATMSDKApp(type,rId,amt,txnId,dev)
                // Use parameterValue as needed
                // Your code to open the MatmActivity
            }
//            else if (call.method == "openMatmActivity") {
//                val amt = call.argument<String>("amt")
//                val rId = call.argument<String>("retId")
//                val cmpin = call.argument<String>("cmpin")
//                Toast.makeText(applicationContext,"AMOUNT::${amt}",Toast.LENGTH_SHORT).show()
////                openMatmActivity(amt)
//                startMatmActivity(amt,"CW",rId,cmpin)
//                // Use parameterValue as needed
//                // Your code to open the MatmActivity
//            }
            else if (call.method == "openMatmBActivity") {
                val amt = call.argument<String>("amt")
                val rId = call.argument<String>("retId")
                val cmpin = call.argument<String>("cmpin")
                Toast.makeText(applicationContext,"AMOUNT::${amt}",Toast.LENGTH_SHORT).show()
//                openMatmActivity(amt)
                startMatmActivity("0","BE",rId,cmpin)
                // Use parameterValue as needed
                // Your code to open the MatmActivity
            }
            else if (call.method == "openAepsActivity") {
                val amt = call.argument<String>("amt")
                val type = call.argument<String>("action")
                val rId = call.argument<String>("rId")
                Log.e("AEPSARGS::",call.arguments.toString());
                Toast.makeText(applicationContext,"AMOUNT::${amt}",Toast.LENGTH_SHORT).show()
                checkAppInstalledOrNot(amt,type,rId);
                // Use parameterValue as needed
                // Your code to open the MatmActivity
            }
            else  if (call.method == "launchAppBAndPerformAction") {
                val amt = call.argument<String>("amt")
                val action = call.argument<String>("action")
                launchAppBAndPerformAction(amt,action)
                result.success("Action initiated") // Return success status
            }
            else  if (call.method == "dispense") {
                val amt = call.argument<String>("amt")
                val device: UsbDevice? = getConnectedUsbDevice("Prolific Technology Inc.", "USB-Serial Controller")
                if (device != null) {
                    if (usbManager.hasPermission(device)) {
                        connectToSerialDevice(device, amt, 500, 100)
                    } else {
                        requestUsbPermission(device=device,amt=amt)
                    }
                } else {
                    result.error("UNAVAILABLE", "No serial device found.", null)
                }
                result.success("DISPENSESUCCESS") // Return success status
            }
            else  if (call.method == "launchAepsPerformAction") {
                val amt = call.argument<String>("amt")
                val action = call.argument<String>("action")
                launchAepsPerformAction(amt,action)
                result.success("Action initiated") // Return success status
            }
            else  if (call.method == "lockCmd") {
                relMgr.refreshUsbPorts();
                val swFlag = call.argument<Boolean>("swFlag")
                turnOnOffRelay(swFlag)
                result.success("Action initiated") // Return success status
            }
            else  if (call.method == "printReceipt") {
                val amt = call.argument<String>("amt")
                printRec(amt)
                result.success("Action initiated") // Return success status
            }
            else {
                result.notImplemented() // Method not implemented
            }

        }
    }
    private fun launchAppBAndPerformAction(amt:String?,action:String?) {
        val intent = Intent()
        intent.component = ComponentName("com.tech4lyf.matmandroid", "com.tech4lyf.matmandroid.MainActivity") // Change package and activity name accordingly
        intent.putExtra("ACTION", action) // Send any necessary data
        intent.putExtra("amount", amt) // Send any necessary data
        startActivityForResult(intent, REQUEST_CODE)
    }

    private fun launchAepsPerformAction(amt:String?,action:String?) {
        val intent = Intent()
        intent.component = ComponentName("com.tech4lyf.aepsandroid", "com.tech4lyf.aepsandroid.MainActivity") // Change package and activity name accordingly
        intent.putExtra("ACTION", action) // Send any necessary data
        intent.putExtra("amount", amt) // Send any necessary data
        startActivityForResult(intent, REQUEST_CODEAEPS)
    }

    private fun openAcceptActivity(lAmt:Int?) {
        val intent = Intent(this, AcceptActivity::class.java)
        intent.putExtra("lAmt",lAmt)
        startActivityForResult(intent, 123) // Using a requestCode to identify the result
    }
    private fun openMatmActivity(amt:String?) {

        Log.e("MATM","$amt");
        val _intent = Intent(this, MatmActivity::class.java)
        _intent.putExtra("amt",amt)
//        startActivity(_intent)
        startActivityForResult(intent, REQUEST_CODE_MATM);


        // Implement the functionality using the Third Party SDK
        // For example:
        // ThirdPartySDK.performAction();
//        startMATM(amt, "CW")
//        startActivityForResult(intent, REQUEST_CODE) // Using a requestCode to identify the result
    }

    private fun openAepsActivity(amt:String?) {
        val intent = Intent(this, AepsActivity::class.java)
        intent.putExtra("amt",amt)
        startActivityForResult(intent, 456) // Using a requestCode to identify the result
    }




    private fun appInstalledOrNot(uri: String): Boolean {
        val pm = packageManager
        try {
            pm.getPackageInfo(uri, PackageManager.GET_ACTIVITIES)
            return true
        } catch (e: PackageManager.NameNotFoundException) {
        }
        return false
    }

    private fun checkAppInstalledOrNot(amt: String?,type: String?,rId: String?) {
//        val installed = appInstalledOrNot("com.aeps.aeps_api_user_sandbox")
        Log.e("RID::", rId!!);
        Log.e("AMT::",amt!!);
        Log.e("TYPE::",type!!);
        val installed = appInstalledOrNot("com.aeps.aeps_api_user_production")
        try {
            if (installed) {
//                sendDataToService("com.aeps.aeps_api_user_sandbox")
                sendDataToService("com.aeps.aeps_api_user_production",amt,type,rId)
            } else {
                showAlert()
                Toast.makeText(this, "App not installed!", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }



    fun redirectToAppStore() {
//        val uri = Uri.parse("https://liveappstore.in/shareapp?com.aeps.aeps_api_user_sandbox=")
        val uri = Uri.parse("https://liveappstore.in/shareapp?com.aeps.aeps_api_user_production=")
        val goToMarket = Intent(Intent.ACTION_VIEW, uri)
        goToMarket.addFlags(
            Intent.FLAG_ACTIVITY_NO_HISTORY or
                    Intent.FLAG_ACTIVITY_NEW_DOCUMENT or
                    Intent.FLAG_ACTIVITY_MULTIPLE_TASK
        )
        try {
            startActivity(goToMarket)
        } catch (e: ActivityNotFoundException) {
            try {
//                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://liveappstore.in/shareapp?com.aeps.aeps_api_user_sandbox=")))
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://liveappstore.in/shareapp?com.aeps.aeps_api_user_production=")))
            } catch (exception: Exception) {
                Toast.makeText(this, "App Not Found", Toast.LENGTH_SHORT).show()
            }
        }
    }



    fun showAlert() {
        try {
            val alertbuilderupdate: AlertDialog.Builder
            alertbuilderupdate =
                AlertDialog.Builder(this, R.style.Theme_Material_Light_Dialog_Alert)
            alertbuilderupdate.setCancelable(false)
            val message = "Please download the AEPS SERVICE app ."
            alertbuilderupdate.setTitle("Alert")
                .setMessage(message)
                .setPositiveButton("Download Now",
                    DialogInterface.OnClickListener { dialog, which -> redirectToAppStore() })
                .setNegativeButton("Not Now",
                    DialogInterface.OnClickListener { dialog, which -> dialog.dismiss() })
            val alert11: AlertDialog = alertbuilderupdate.create()
            alert11.show()
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    fun intentToString(intent: Intent?): String {
        if (intent == null) return ""
        val stringBuilder = StringBuilder("action: ")
            .append(intent.action)
            .append(" data: ")
            .append(intent.dataString)
            .append(" extras: ")
        for (key in intent.extras!!.keySet()) stringBuilder.append(key).append("=").append(
            intent.extras!![key]
        ).append(" ")
        return stringBuilder.toString()
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Log.e("ONACTIVITYRESULT","RESCODE "+resultCode)
        Log.e("ONACTIVITYRESULT","REQCODE "+requestCode)
        Log.e("INTTOS::",intentToString(data))
        if (requestCode == 123 && resultCode == RESULT_OK) {
            val message = data?.getStringExtra("message")
            val up500 = data?.getStringExtra("up500")
            val up200 = data?.getStringExtra("up200")
            val up100 = data?.getStringExtra("up100")
            val upTot = data?.getStringExtra("upTot")

            val parameters = hashMapOf<String, Any?>(
                "message" to message,
                "up500" to up500,
                "up200" to up200,
                "up100" to up100,
                "upTot" to upTot,
            )
            MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                .invokeMethod("sendDataToFlutter", parameters)
        }
            else  if(requestCode==80 && resultCode==-1){
            val message = data?.getStringExtra("data")
            val txnAmt = data?.getStringExtra("transactionAmount")
            Log.e("AEPSMSG",message!!.toString())
            var jsonData=JSONObject(message)
            Log.e("AEPSJSON",jsonData.toString())
            Log.e("TXNAMT",txnAmt!!.toString())

            val dataObject = JSONObject(message)
//            Log.e("")

            // Convert JSONObject to HashMap

            val parameters = hashMapOf<String, Any?>(
                "apiComment" to jsonData.getString("apiComment"),
                "apiTid" to jsonData.getString("apiTid"),
                "authCode" to jsonData.getString("authCode"),
                "balance" to jsonData.getString("balance"),
                "bankName" to jsonData.getString("bankName"),
                "status" to jsonData.getString("status"),
                "transactionMode" to jsonData.getString("transactionMode"),
                "transactionMode" to jsonData.getString("transactionMode"),
                "createdDate" to jsonData.getString("createdDate"),
                "transactionAmount" to txnAmt

            )

            MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                .invokeMethod("sendDataToFlutter", parameters)


        }
//        else  if (requestCode == REQUEST_CODE) {
//
//            if (resultCode == RESULT_OK) {
//                val response = data?.getStringExtra("RESPONSE")
//                val TXN_ID = data?.getStringExtra("TXN_ID")
//                val TIME_STAMP = data?.getStringExtra("TIME_STAMP")
//                val TRANS_STATUS = data?.getBooleanExtra("TRANS_STATUS",false)
//                val CARDMESSAGE = data?.getStringExtra("CARDMESSAGE")
//                val CARD_NAME = data?.getStringExtra("CARD_NAME")
//                val TRANS_AMOUNT = data?.getDoubleExtra("TRANS_AMOUNT",0.0)
//                val BALANCE_AMOUNT = data?.getDoubleExtra("BALANCE_AMOUNT",0.0)
//                Toast.makeText(this, "Response from App B: $response", Toast.LENGTH_SHORT).show()
//                val parameters = hashMapOf<String, Any?>(
//                    "TXN_ID" to TXN_ID,
//                    "TIME_STAMP" to TIME_STAMP,
//                    "TRANS_AMOUNT" to TRANS_AMOUNT,
//                    "BALANCE_AMOUNT" to BALANCE_AMOUNT,
//                    "TRANS_STATUS" to TRANS_STATUS,
//                    "CARDMESSAGE" to CARDMESSAGE,
//                    "CARD_NAME" to CARD_NAME
//                    // add more parameters as needed
//                )
//                MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
//                    .invokeMethod("aeps", parameters)
//            } else {
//                Toast.makeText(this, "Failed to perform action in App B", Toast.LENGTH_SHORT).show()
//            }
//        }
//        else if (requestCode === REQUEST_CODE && resultCode === RESULT_OK && data != null) {
//            val cardStatus = data.getBooleanExtra("CARD_STATUS", false)
//            val cardType = data.getStringExtra("CARD_TYPE")
//            val cardMessage = data.getStringExtra("CARD_MESSAGE")
//
//            // Now you have the card status, type, and message
//            Log.d("ActivityA", "Card Status: $cardStatus")
//            Log.d("ActivityA", "Card Type: $cardType")
//            Log.d("ActivityA", "Card Message: $cardMessage")
//
//            // Handle the data as needed
//            Toast.makeText(
//                this,
//                "Card Status: $cardStatus, Card Type: $cardType, Card Message: $cardMessage",
//                Toast.LENGTH_SHORT
//            ).show()
//        }
//        else  if (requestCode == REQUEST_CODEAEPS) {
//            if (resultCode == RESULT_OK) {
//                val response = data?.getStringExtra("RESPONSE")
//                val TXN_ID = data?.getStringExtra("TXN_ID")
//                val TIME_STAMP = data?.getStringExtra("TIME_STAMP")
//                val TRANS_STATUS = data?.getBooleanExtra("TRANS_STATUS",false)
//                val CARDMESSAGE = data?.getStringExtra("CARDMESSAGE")
//                val CARD_NAME = data?.getStringExtra("CARD_NAME")
//                val TRANS_AMOUNT = data?.getDoubleExtra("TRANS_AMOUNT",0.0)
//                val BALANCE_AMOUNT = data?.getDoubleExtra("BALANCE_AMOUNT",0.0)
//                Toast.makeText(this, "Response from App B: $response", Toast.LENGTH_SHORT).show()
//                val parameters = hashMapOf<String, Any?>(
//                    "TXN_ID" to TXN_ID,
//                    "TIME_STAMP" to TIME_STAMP,
//                    "TRANS_AMOUNT" to TRANS_AMOUNT,
//                    "BALANCE_AMOUNT" to BALANCE_AMOUNT,
//                    "TRANS_STATUS" to TRANS_STATUS,
//                    "CARDMESSAGE" to CARDMESSAGE,
//                    "CARD_NAME" to CARD_NAME
//                    // add more parameters as needed
//                )
//                MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
//                    .invokeMethod("cardWD", parameters)
//            } else {
//                Toast.makeText(this, "Failed to perform action in App B", Toast.LENGTH_SHORT).show()
//            }
//        }
        else if (requestCode == REQUEST_CODE_MATM && resultCode == Activity.RESULT_OK && data != null) {
            val cardStatus = data.getBooleanExtra("CARD_STATUS", false)
            val cardType = data.getStringExtra("CARD_TYPE")
            val cardMessage = data.getStringExtra("CARD_MESSAGE")
            val cardBal = data.getDoubleExtra("CARD_BAL",0.0)

            // Now you have the card status, type, and message
            Log.d("ActivityA", "Card Status: $cardStatus")
            Log.d("ActivityA", "Card Type: $cardType")
            Log.d("ActivityA", "Card Message: $cardMessage")
            Log.d("ActivityA", "Card Balance: $cardBal")

            // Handle the data as needed
            Toast.makeText(
                this,
                "Card Status: $cardStatus, Card Type: $cardType, Card Message: $cardMessage",
                Toast.LENGTH_SHORT
            ).show()
            val message: MutableMap<String, Any> = HashMap()
            message["status"] = "$cardStatus"
            message["type"] = "$cardType"
            message["msg"] = "$cardMessage"
            message["bal"] = "$cardBal"
//            sendCallbackToFlutter(message)

            MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                .invokeMethod("sendAtmDataToFlutter", message)

        }
        else {
            Log.e("ERROR","ERROR in "+resultCode)
            Log.e("ERROR","ERROR1 in "+requestCode)
//            Toast.makeText(applicationContext, "Something went wrong!", Toast.LENGTH_SHORT).show()
//            finish()
        }
//        if (resultCode == RESULT_OK && requestCode == REQUEST_CODE_MATM) {
//            val bundle = data!!.extras
//            if (bundle != null) {
//                for (key in bundle.keySet()) {
//                    _bundle = bundle
//                    Log.e("Tag", key + " : " + if (bundle[key] != null) bundle[key] else "NULL")
//                }
//                val type = bundle.getString("TRANS_TYPE", "")
//                val msg = bundle.getString("MESSAGE", "")
//                val status = bundle.getBoolean("TRANS_STATUS", false)
//                val bal = bundle.getDouble("BALANCE_AMOUNT", 0.0)
//                Log.e("CARDSTATUS", status.toString())
//                Log.e("CARDTYPE", type)
//                Log.e("CARDMESSAGE", msg)
//                Log.e("CARDBAL", ""+bal)
//                if (status == true) {
//                    if (type == "WDLS") {
//                        if (msg == "Request Completed") {
//                            Toast.makeText(
//                                applicationContext,
//                                "Transaction Success!",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                            try {
//                                val message: MutableMap<String, Any> = HashMap()
//                                message["status"] = "$status"
//                                message["type"] = "$type"
//                                message["msg"] = "$msg"
//                                message["bal"] = "$bal"
////                                    dispense();
//                                MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
//                                    .invokeMethod("sendDataToFlutter", message)
//                            } catch (e: java.lang.Exception) {
//                                e.printStackTrace()
//                            }
//                        }
//                    }
//                    else if (type == "BAL") {
//                        print("BALANCECHECK")
//                        if (msg == "Request Completed") {
//                            Toast.makeText(
//                                applicationContext,
//                                "Transaction Success!",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                            try {
//                                val message: MutableMap<String, Any> = HashMap()
//                                message["status"] = "$status"
//                                message["type"] = "$type"
//                                message["msg"] = "$msg"
//                                message["bal"] = "$bal"
////                                    dispense();
//                                MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
//                                    .invokeMethod("sendDataToFlutter", message)
//                            } catch (e: java.lang.Exception) {
//                                e.printStackTrace()
//                            }
//                        }
//                    }
//                } else {
////                    Toast.makeText(this, "Transaction failed! due to $msg", Toast.LENGTH_SHORT)
////                        .show()
//                    //                        sendMqtt("{\"devid\":\""+macid+"\",\"devtype\":\"esp\",\"cmd\":\"card_off\"}","dayatm");
////                        Toast.makeText(this, ""+msg, Toast.LENGTH_SHORT).show();
//                }
//                Log.e("RESP", data.extras!!.keySet().toString())
//            } else {
////                finish()
//            }
//        }

        if (data != null && resultCode == RESULT_OK) {
            if (requestCode == 80) {
                var transactionData = ""
                var clientRefId = ""
                if (data.hasExtra("data")) {
                    transactionData = data.getStringExtra("data").toString()
                }
                if (data.hasExtra("clientRefId")) {
                    clientRefId = data.getStringExtra("clientRefId").toString()
                }
            }
        }



    }

    fun _printReceipt(amt:String?,rId:String?,txnId: String?,txnType: String?,isWal:Boolean?,wBal:String?){
        val intent = Intent()
        intent.setComponent(ComponentName("com.tech4lyf.printservice", "com.tech4lyf.printservice.MainActivity"))
        intent.putExtra("rId", rId)
        intent.putExtra("txnId", txnId)
        intent.putExtra("amt", amt)
        intent.putExtra("isWalTxn", true)
        intent.putExtra("tType", txnType)
        intent.putExtra("wBal", wBal)
        startActivity(intent)

    }

    fun printRec(amt:String?)
    {
        try {
            lateinit var usbManager: UsbManager
            posSetup(context)
            usbManager = getSystemService(Context.USB_SERVICE) as UsbManager
            val device = PosUsbPrinter.searchAndSelectUsbPost(this@MainActivity)
            PosUsbPrinter.usbPrintOpen(this)
            printReceipt(this,amt)
        }
        catch (ex:Exception)
        {
            Toast.makeText(context,"Unable to Print ${ex}",Toast.LENGTH_SHORT).show()
        }

    }

    var TAG="PRINT";
    private fun printReceipt(activity: Activity,amt:String?) {
        Log.d(TAG, "printReceipt: start")
        val bitmap: Bitmap?
        GlobalScope.launch {
            var bitmap: Bitmap? = createBitmap(
                this@MainActivity,
                BillData(
                    paid = "Not Paid",
                    token = "NKIOSKG3001",
                    date = "2023-08-11",
                    patientDetails = "Arun Kumar/25yrs/M, A123123",
                    docterName = "Dr.Aby Thomas",
                    transId = "8fi000w9w2",
                    rrn = "R72345",
                    billNo = "B8232323",
                    consultationFee = "400",
                    totalFee = "500",
                    generatedDate = "14-070-2023 11:30:00 am"
                )
            )

            if (bitmap != null) {

            }
            bitmap?.let {
                Log.d(TAG, "printReceipt.print: start")
                PosUsbPrinter.print(activity.applicationContext, bitmap, nPrintWidth = 600)
            }
        }


    }
    private fun createBitmap(activity: Activity, billData: BillData): Bitmap? {

        return generateImage(activity.applicationContext, billData)

    }

    fun turnOnOffRelay(swFlag:Boolean?)
    {
        if (swFlag != null) {12
            relMgr.turnOnOffRelay(swFlag,this)
        }
    }

    fun startMATM(amt: String?, action: String) {
        val timeStamp = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()).toString()
        val txnId = "ZPEATM$timeStamp"
        val intent = Intent(
            applicationContext,
            MicroAtmLoginScreen::class.java
        )
        intent.putExtra(Constants.MERCHANT_USERID, "ZRT3324867")
        intent.putExtra(Constants.MERCHANT_PASSWORD, "122333")
        intent.putExtra(Constants.AMOUNT, amt)
        intent.putExtra(Constants.REMARKS, "")
        intent.putExtra(Constants.MOBILE_NUMBER, "7824043013")
        intent.putExtra(Constants.AMOUNT_EDITABLE, false)
        intent.putExtra(Constants.TXN_ID, txnId)
        intent.putExtra(Constants.SUPER_MERCHANTID, "1232")
        intent.putExtra(Constants.IMEI, "1234567890")
        intent.putExtra(Constants.LATITUDE, 13.1072)
        intent.putExtra(Constants.LONGITUDE, 80.1312)
        if (action == "CW") {
            Log.e("ACTION::", "CASH_WITHDRAWAL")
            intent.putExtra(Constants.TYPE, Constants.CASH_WITHDRAWAL)
        } else if (action == "BE") {
            Log.e("ACTION::", "BALANCE_ENQUIRY")
            intent.putExtra(Constants.TYPE, Constants.BALANCE_ENQUIRY)
        }


//                intent.putExtra(Constants.MICROATM_MANUFACTURER, Constants.MoreFun);
        Log.e("RESP::", "CARDINIT")
        startActivityForResult(intent, CODE)
    }

    private fun startMatmActivity(amt:String?,action:String?,rId:String?,cmpin:String?) {
        val intent = Intent(this, MatmActivity::class.java)
        intent.putExtra("amt", amt) // Example amount, replace with your data
        intent.putExtra("action", action) // Example amount, replace with your data
        intent.putExtra("retId", rId) // Example amount, replace with your data
        intent.putExtra("cmpin", cmpin) // Example amount, replace with your data
        if(action.equals("BE")) {
            Toast.makeText(applicationContext, "BALANCE ENQUIRY",Toast.LENGTH_LONG).show()
        }
        else{
            Toast.makeText(applicationContext, "CASH WITHDRAW",Toast.LENGTH_LONG).show()
        }
        startActivityForResult(intent, REQUEST_CODE_MATM)
    }

    private fun sendCallbackToFlutter(message: Map<String, Any>) {
        MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
            .invokeMethod("callbackFromNative", message)

    }

    private fun createMap(key: String, value: Any): Map<String, Any> {
        val map: MutableMap<String, Any> = HashMap()
        map[key] = value
        return map
    }


    private fun callMATMSDKApp(type: String?, rId: String?, amt: String?, txnId: String?,dev: String?) {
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
        dataModel.device_type = dev
        dataModel.userName = rId
        dataModel.loginID = rId //Sdk user
        dataModel.clientID = "3XtB2wnkGFZA1F6y48sM8KL1JAuTTg5fySMJTVDTqeXNqzcx" //Client ID
        dataModel.clientSecret = "37yIJDMWQo5dLm0WMKa1tVwfdEeEdHIiZgiRCx5l0RWpa4b2fsyFIdXgnzRsaEJF" //Client Secret key
        dataModel.apiUserName = "izetpeapi"
        dataModel.shop_name = "ZPE"
        dataModel.brand_name = "iServeU"
        dataModel.device_name = dev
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

    private fun sendDataToService(packageName: String,amt: String?,type: String?,rId: String?) {
        val dataModel = AepsDataModel()
        dataModel.clientRefID = "REF0123"+Random.nextInt().toString()
        dataModel.paramB = ""
        dataModel.paramC = ""
        dataModel.applicationType = ""
        dataModel.clientID = "3XtB2wnkGFZA1F6y48sM8KL1JAuTTg5fySMJTVDTqeXNqzcx"
        dataModel.clientSecret = "37yIJDMWQo5dLm0WMKa1tVwfdEeEdHIiZgiRCx5l0RWpa4b2fsyFIdXgnzRsaEJF"
        dataModel.userNameFromCoreApp = rId
        dataModel.API_USER_NAME_VALUE = "izetpeapi"
        dataModel.SHOP_NAME = "ZPEATM"
        dataModel.BRAND_NAME = "IZETPE"
        dataModel.location = "Navaindia CBE"
        dataModel.agent = "Zpe Retailer"
        dataModel.bankCode = "common"
        dataModel.transactionType = type
        dataModel.skipReceipt=true;
        dataModel.transactionAmount=amt;

        Log.e("DMRID",dataModel.userNameFromCoreApp);
        Log.e("DMAMT",dataModel.transactionAmount);
        Log.e("DMTYPE",dataModel.transactionType);


        val gson = Gson()
        val getData = gson.toJson(dataModel)
        try{
            val manager = packageManager
            val intent = manager.getLaunchIntentForPackage(packageName)
            intent!!.addCategory(Intent.CATEGORY_LAUNCHER)
            intent.flags = 0
            intent.putExtra("dataToService", getData)
            startActivityForResult(intent,80)
        }catch(e: Exception){
            Toast.makeText(this, "Application Not Found", Toast.LENGTH_SHORT).show()
        }
    }

    private lateinit var usbManager: UsbManager
    private var usbSerialPort: UsbSerialPort? = null

    private fun getConnectedUsbDevice(manufacturerName: String,amt:String): UsbDevice? {
        usbManager = getSystemService(Context.USB_SERVICE) as UsbManager
        val availableDrivers = UsbSerialProber.getDefaultProber().findAllDrivers(usbManager)

        for (driver in availableDrivers) {
            val device = driver.device

            // Check manufacturer and product names
            if (device.manufacturerName!!.contains( manufacturerName)) {
                return device
            }
        }
        return null
    }

    private val ACTION_USB_PERMISSION = "com.tech4lyf.zpe_kiosk.USB_PERMISSION"

    private fun requestUsbPermission(device: UsbDevice,amt:String?) {
        val permissionIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(ACTION_USB_PERMISSION),
            PendingIntent.FLAG_IMMUTABLE // Use FLAG_IMMUTABLE
        )
        usbManager.requestPermission(device, permissionIntent)

        // Manually handle the result of the permission request (without a broadcast)
        if (usbManager.hasPermission(device)) {
            connectToSerialDevice(device, amt, 500, 100)
        } else {
            Toast.makeText(this, "Permission denied for device", Toast.LENGTH_SHORT).show()
        }
    }

    private fun connectToSerialDevice(device: UsbDevice, damt: String?, upp_denomination: Int, low_denomination: Int) {
        usbManager = getSystemService(Context.USB_SERVICE) as UsbManager
        val driver = UsbSerialProber.getDefaultProber().probeDevice(device)

        if (driver == null) {
            Toast.makeText(this, "No serial driver found", Toast.LENGTH_SHORT).show()
            return
        }

        val connection = usbManager.openDevice(driver.device) ?: return

        // Get the first port on the driver
        usbSerialPort = driver.ports[0]

        try {
            usbSerialPort?.open(connection)
            usbSerialPort?.setParameters(
                9600, // Baud rate
                8,    // Data bits
                UsbSerialPort.STOPBITS_2,
                UsbSerialPort.PARITY_NONE
            )

            val amt1: Int = damt!!.toInt()
            val num2: Int = amt1 / upp_denomination
            val upcount1 = num2 / 10
            val upcount2 = num2 % 10
            val num3 = (amt1 % upp_denomination) / low_denomination

            val data: MutableMap<String?, Any?> = HashMap()
            data["cmd"] = "count"
            data["data"] = (num2 + num3).toString()
            val lowcount1 = num3 / 10
            val lowcount2 = num3 % 10
            val jsonObject = JSONObject(data)

            val checksum: Int =
                (48 + upcount1) xor (48 + upcount2) xor (48 + lowcount1) xor (48 + lowcount2) xor 3

            (48 + upcount1) xor (48 + upcount2) xor (48 + lowcount1) xor (48 + lowcount2) xor 3
            // Prepare the byte array to send
            val inp = byteArrayOf(
                4,
                80,
                2,
                86,
                (48 + (num2 / 10)).toByte(),
                (48 + (num2 % 10)).toByte(),
                (48 + (num3 / 10)).toByte(),
                (48 + (num3 % 10)).toByte(),
                3,
                checksum.toByte() // Example checksum
            );

            usbSerialPort?.write(inp, 1000)

            // Receive data
            val buffer = ByteArray(16)
            val numBytesRead = usbSerialPort?.read(buffer, 1000) ?: 0
            val response = buffer.decodeToString(0, numBytesRead)
            Toast.makeText(this, "Received: $response", Toast.LENGTH_SHORT).show()

        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        } finally {
            usbSerialPort?.close()
        }
    }



}
