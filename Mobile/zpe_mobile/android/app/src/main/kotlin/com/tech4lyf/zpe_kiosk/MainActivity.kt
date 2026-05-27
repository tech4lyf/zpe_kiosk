package com.tech4lyf.zpe_kiosk

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import io.flutter.embedding.android.FlutterActivity

import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    private val CHANNEL = "com.tech4lyf.zpe_kiosk"

    private val REQUEST_CODE = 101 // Request code to identify response from App B
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            if (call.method == "openAcceptActivity") {
                openAcceptActivity()
            }
            else if (call.method == "openMatmActivity") {
                val amt = call.argument<String>("amt")
                Toast.makeText(applicationContext,"AMOUNT::${amt}",Toast.LENGTH_SHORT).show()
                openMatmActivity(amt)
                // Use parameterValue as needed
                // Your code to open the MatmActivity
            }
            else  if (call.method == "launchAppBAndPerformAction") {
                val amt = call.argument<String>("amt")
                launchAppBAndPerformAction(amt)
                result.success("Action initiated") // Return success status
            } else {
                result.notImplemented() // Method not implemented
            }

        }
    }
    private fun launchAppBAndPerformAction(amt:String?) {
        val intent = Intent()
        intent.component = ComponentName("com.tech4lyf.matmandroid", "com.tech4lyf.matmandroid.MainActivity") // Change package and activity name accordingly
        intent.putExtra("ACTION", "PERFORM_ACTION") // Send any necessary data
        intent.putExtra("amount", amt) // Send any necessary data
        startActivityForResult(intent, REQUEST_CODE)
    }

    private fun openAcceptActivity() {
        val intent = Intent(this, AcceptActivity::class.java)
        startActivityForResult(intent, 123) // Using a requestCode to identify the result
    }

    private fun openMatmActivity(amt:String?) {
        val intent = Intent(this, MatmActivity::class.java)
        intent.putExtra("amt",amt)
        startActivityForResult(intent, 123) // Using a requestCode to identify the result
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 123 && resultCode == RESULT_OK) {
            val message = data?.getStringExtra("message")
            MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                .invokeMethod("sendDataToFlutter", message)
        }
        else  if (requestCode == REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                val response = data?.getStringExtra("RESPONSE")
                val TXN_ID = data?.getStringExtra("TXN_ID")
                val TIME_STAMP = data?.getStringExtra("TIME_STAMP")
                val TRANS_STATUS = data?.getBooleanExtra("TRANS_STATUS",false)
                val CARDMESSAGE = data?.getStringExtra("CARDMESSAGE")
                val TRANS_AMOUNT = data?.getDoubleExtra("TRANS_AMOUNT",0.0)
                val BALANCE_AMOUNT = data?.getDoubleExtra("BALANCE_AMOUNT",0.0)
                Toast.makeText(this, "Response from App B: $response", Toast.LENGTH_SHORT).show()
                val parameters = hashMapOf<String, Any?>(
                    "TXN_ID" to TXN_ID,
                    "TIME_STAMP" to TIME_STAMP,
                    "TRANS_AMOUNT" to TRANS_AMOUNT,
                    "BALANCE_AMOUNT" to BALANCE_AMOUNT,
                    "TRANS_STATUS" to TRANS_STATUS,
                    "CARDMESSAGE" to CARDMESSAGE
                    // add more parameters as needed
                )
                MethodChannel(flutterEngine!!.dartExecutor.binaryMessenger, CHANNEL)
                    .invokeMethod("cardWD", parameters)
            } else {
                Toast.makeText(this, "Failed to perform action in App B", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
