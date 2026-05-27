package com.tech4lyf.print_flutter

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.hardware.usb.UsbManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import dev.dotworld.test.usbprinter.PosUsbPrinter
import dev.testing.cashinoprinter.bill.BillData
import dev.testing.cashinoprinter.bill.generateImage
import io.flutter.embedding.android.FlutterActivity
import io.flutter.plugin.common.MethodChannel
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity: FlutterActivity() {

    private val CHANNEL = "com.tech4lyf.print_flutter"
    private lateinit var usbManager: UsbManager
    var TAG="USBPRINT::"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MethodChannel(
            flutterEngine!!.dartExecutor.binaryMessenger,
            CHANNEL
        ).setMethodCallHandler { call, result ->
            if (call.method == "printReceipt") {
                val amt = call.argument<String>("amt")
                _printReceipt(amt)
            }
            else {
                result.notImplemented() // Method not implemented
            }

        }
    }


            fun _printReceipt(amt:String?)
    {

        PosUsbPrinter.posSetup(this)
        usbManager = getSystemService(Context.USB_SERVICE) as UsbManager
        val device = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            PosUsbPrinter.searchAndSelectUsbPost(this@MainActivity)

        } else {
            TODO("VERSION.SDK_INT < LOLLIPOP")
        }
        var device1 = PosUsbPrinter.usbDevice()
        PosUsbPrinter.usbPrintOpen(this)
        printReceipt(this,amt)
        PosUsbPrinter.usbPrintClose()
        Log.d(TAG, "onCreate: device =$device1 ")

    }

    @SuppressLint("UseCompatLoadingForDrawables")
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
                    consultationFee = "$amt",
                    totalFee = "500",
                    generatedDate = "14-070-2023 11:30:00 am"
                )
            )

            if (bitmap != null) {
                runOnUiThread() {

                }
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

}
