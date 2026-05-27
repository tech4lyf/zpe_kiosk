package com.tech4lyf.zpe_isu

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import io.flutter.embedding.android.FlutterActivity

import io.flutter.plugin.common.MethodChannel

class MainActivity: FlutterActivity() {

    private val CHANNEL = "com.tech4lyf.zpe_isu"

    private val REQUEST_CODE = 101
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MethodChannel(
            flutterEngine!!.dartExecutor.binaryMessenger,
            CHANNEL
        ).setMethodCallHandler { call, result ->
            if (call.method == "launchAppBAndPerformAction") {
                val amt = call.argument<Int>("amt")
                launchAppBAndPerformAction(amt)
                result.success("Action initiated") // Return success status
            } else {
                result.notImplemented() // Method not implemented
            }
        }
    }

    private fun launchAppBAndPerformAction(amt: Int?) {
        val intent = Intent()
        intent.component = ComponentName(
            "com.tech4lyf.isuandroid",
            "com.tech4lyf.isuandroid.MainActivity"
        ) // Change package and activity name accordingly
        intent.putExtra("ACTION", "PERFORM_ACTION") // Send any necessary data
        intent.putExtra("amount", amt) // Send any necessary data
        startActivityForResult(intent, REQUEST_CODE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_CODE) {
            if (resultCode == RESULT_OK) {


            } else {
                Toast.makeText(this, "Failed to perform action in App B", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
