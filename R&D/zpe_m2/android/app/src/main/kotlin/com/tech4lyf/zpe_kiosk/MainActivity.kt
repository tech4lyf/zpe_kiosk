package com.tech4lyf.zpe_kiosk

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import com.fingpay.microatmsdk.MicroAtmLoginScreen
import com.fingpay.microatmsdk.utils.Constants
import com.tech4lyf.zpe_kiosk.PosUsbPrinter.posSetup
import dev.testing.cashinoprinter.bill.BillData
import dev.testing.cashinoprinter.bill.generateImage
import io.flutter.embedding.android.FlutterActivity
import io.flutter.plugin.common.MethodChannel
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class MainActivity : FlutterActivity() {
    private val CHANNEL = "com.tech4lyf.zpe_kiosk"
    var UsbRelayModules: Array<UsbDevice>? = null
    private val CODE = 1
    var _bundle: Bundle? = null
    var relMgr:RelayManager = RelayManager(context);

    private val REQUEST_CODE = 101 // Request code to identify response from App B
    private val REQUEST_CODEAEPS = 102 // Request code to identify response from App B
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            if (call.method == "openAcceptActivity") {
                val lAmt = call.argument<Int>("lAmt")
                openAcceptActivity(lAmt)
            }
            else if (call.method == "openMatmActivity") {
                val amt = call.argument<String>("amt")
                Toast.makeText(applicationContext,"AMOUNT::${amt}",Toast.LENGTH_SHORT).show()
                openMatmActivity(amt)
                // Use parameterValue as needed
                // Your code to open the MatmActivity
            }
            else if (call.method == "openAepsActivity") {
                val amt = call.argument<String>("amt")
                Toast.makeText(applicationContext,"AMOUNT::${amt}",Toast.LENGTH_SHORT).show()
                openAepsActivity(amt)
                // Use parameterValue as needed
                // Your code to open the MatmActivity
            }
            else  if (call.method == "launchAppBAndPerformAction") {
                val amt = call.argument<String>("amt")
                val action = call.argument<String>("action")
                launchAppBAndPerformAction(amt,action)
                result.success("Action initiated") // Return success status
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
        startActivity(_intent)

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

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 123 && resultCode == RESULT_OK) {
            val message = data?.getStringExtra("message")
            val up500 = data?.getStringExtra("up500")
            val up200 = data?.getStringExtra("up200")
            val up100 = data?.getStringExtra("up100")

            val parameters = hashMapOf<String, Any?>(
                "message" to message,
                "up500" to up500,
                "up200" to up200,
                "up100" to up100,
            )
            MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                .invokeMethod("sendDataToFlutter", parameters)
        }
        else  if (requestCode == REQUEST_CODE) {

            if (resultCode == RESULT_OK) {
                val response = data?.getStringExtra("RESPONSE")
                val TXN_ID = data?.getStringExtra("TXN_ID")
                val TIME_STAMP = data?.getStringExtra("TIME_STAMP")
                val TRANS_STATUS = data?.getBooleanExtra("TRANS_STATUS",false)
                val CARDMESSAGE = data?.getStringExtra("CARDMESSAGE")
                val CARD_NAME = data?.getStringExtra("CARD_NAME")
                val TRANS_AMOUNT = data?.getDoubleExtra("TRANS_AMOUNT",0.0)
                val BALANCE_AMOUNT = data?.getDoubleExtra("BALANCE_AMOUNT",0.0)
                Toast.makeText(this, "Response from App B: $response", Toast.LENGTH_SHORT).show()
                val parameters = hashMapOf<String, Any?>(
                    "TXN_ID" to TXN_ID,
                    "TIME_STAMP" to TIME_STAMP,
                    "TRANS_AMOUNT" to TRANS_AMOUNT,
                    "BALANCE_AMOUNT" to BALANCE_AMOUNT,
                    "TRANS_STATUS" to TRANS_STATUS,
                    "CARDMESSAGE" to CARDMESSAGE,
                    "CARD_NAME" to CARD_NAME
                    // add more parameters as needed
                )
                MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                    .invokeMethod("aeps", parameters)
            } else {
                Toast.makeText(this, "Failed to perform action in App B", Toast.LENGTH_SHORT).show()
            }
        }
        else  if (requestCode == REQUEST_CODEAEPS) {
            if (resultCode == RESULT_OK) {
                val response = data?.getStringExtra("RESPONSE")
                val TXN_ID = data?.getStringExtra("TXN_ID")
                val TIME_STAMP = data?.getStringExtra("TIME_STAMP")
                val TRANS_STATUS = data?.getBooleanExtra("TRANS_STATUS",false)
                val CARDMESSAGE = data?.getStringExtra("CARDMESSAGE")
                val CARD_NAME = data?.getStringExtra("CARD_NAME")
                val TRANS_AMOUNT = data?.getDoubleExtra("TRANS_AMOUNT",0.0)
                val BALANCE_AMOUNT = data?.getDoubleExtra("BALANCE_AMOUNT",0.0)
                Toast.makeText(this, "Response from App B: $response", Toast.LENGTH_SHORT).show()
                val parameters = hashMapOf<String, Any?>(
                    "TXN_ID" to TXN_ID,
                    "TIME_STAMP" to TIME_STAMP,
                    "TRANS_AMOUNT" to TRANS_AMOUNT,
                    "BALANCE_AMOUNT" to BALANCE_AMOUNT,
                    "TRANS_STATUS" to TRANS_STATUS,
                    "CARDMESSAGE" to CARDMESSAGE,
                    "CARD_NAME" to CARD_NAME
                    // add more parameters as needed
                )
                MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                    .invokeMethod("cardWD", parameters)
            } else {
                Toast.makeText(this, "Failed to perform action in App B", Toast.LENGTH_SHORT).show()
            }
        }
        if (resultCode == RESULT_OK && requestCode == CODE) {
            val bundle = data!!.extras
            if (bundle != null) {
                for (key in bundle.keySet()) {
                    _bundle = bundle
                    Log.e("Tag", key + " : " + if (bundle[key] != null) bundle[key] else "NULL")
                }
                val type = bundle.getString("TRANS_TYPE", "")
                val msg = bundle.getString("MESSAGE", "")
                val status = bundle.getBoolean("TRANS_STATUS", false)
                Log.e("CARDSTATUS", status.toString())
                Log.e("CARDTYPE", type)
                Log.e("CARDMESSAGE", msg)
                if (status == true) {
                    if (type == "WDLS") {
                        if (msg == "Request Completed") {
                            Toast.makeText(
                                applicationContext,
                                "Transaction Success!",
                                Toast.LENGTH_SHORT
                            ).show()
                            try {
//                                    dispense();
                            } catch (e: java.lang.Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
                } else {
                    Toast.makeText(this, "Transaction failed! due to $msg", Toast.LENGTH_SHORT)
                        .show()
                    //                        sendMqtt("{\"devid\":\""+macid+"\",\"devtype\":\"esp\",\"cmd\":\"card_off\"}","dayatm");
//                        Toast.makeText(this, ""+msg, Toast.LENGTH_SHORT).show();
                }
                Log.e("RESP", data.extras!!.keySet().toString())
            } else {
                finish()
            }
        } else {
            Toast.makeText(applicationContext, "Something went wrong!", Toast.LENGTH_SHORT).show()
            finish()
        }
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


}
