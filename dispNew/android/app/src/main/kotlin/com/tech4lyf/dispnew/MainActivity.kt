package com.tech4lyf.dispnew

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.hardware.usb.UsbManager
import android.widget.Toast
import com.hoho.android.usbserial.driver.UsbSerialDriver
import com.hoho.android.usbserial.driver.UsbSerialPort
import com.hoho.android.usbserial.driver.UsbSerialProber
import io.flutter.embedding.android.FlutterActivity
import io.flutter.plugin.common.MethodChannel
import org.json.JSONObject
import java.io.IOException
import com.tech4lyf.dispnew.*;


class MainActivity: FlutterActivity(){
    private val CHANNEL = "com.tech4lyf.dispnew"
    private lateinit var usbManager: UsbManager
    private var usbSerialPort: UsbSerialPort? = null
    private val broadcastReceiver: BroadcastReceiver? = null


    override fun configureFlutterEngine(flutterEngine: io.flutter.embedding.engine.FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            if (call.method == "dispense") {
                val serialData = connectToSerialDevice()
                if (serialData != null) {
                    result.success(serialData)
                } else {
                    result.error("UNAVAILABLE", "Could not connect to serial device.", null)
                }
            } else {
                result.notImplemented()
            }
        }
    }

    broadcastReceiver =
    object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (Constants.INTENT_ACTION_GRANT_USB.equals(intent.action)) {
                val granted = intent.getBooleanExtra(UsbManager.EXTRA_PERMISSION_GRANTED, false)
                connect(granted)
            }
        }
    }
    private fun connectToSerialDevice(): String? {
        usbManager = getSystemService(USB_SERVICE) as UsbManager
        val availableDrivers = UsbSerialProber.getDefaultProber().findAllDrivers(usbManager)

        if (availableDrivers.isEmpty()) {
            runOnUiThread {
                Toast.makeText(this, "No serial device found", Toast.LENGTH_SHORT).show()
            }
            return null
        }

        // Open a connection to the first available driver
        val driver: UsbSerialDriver = availableDrivers[0]
        val connection = usbManager.openDevice(driver.device) ?: return null

        // Get the first port on the driver
        usbSerialPort = driver.ports[0]

        try {
            usbSerialPort?.open(connection)
            usbSerialPort?.setParameters(
                9600, // Baud rate
                8,    // Data bits
                UsbSerialPort.STOPBITS_1,
                UsbSerialPort.PARITY_NONE
            )


            val amt1: Int = damt.toInt()

            val num2: Int = amt1 / upp_denomination
            val upcount1 = num2 / 10
            val upcount2 = num2 % 10
            val num3: Int = (amt1 % upp_denomination) / low_denomination

            val data: MutableMap<String?, Any?> = HashMap()
            data["cmd"] = "count"
            data["data"] = (num2 + num3).toString()

            val jsonObject = JSONObject(data)
            val msg = jsonObject.toString()

            println("NUM2: $num2")
            println("NUM3: $num3")

            val numberOfUpperNotes = 50 // Example value
            val numberOfLowerNotes = 100 // Example value

            val updateUC = numberOfUpperNotes - num2
            val updateLC = numberOfLowerNotes - num3
            println("UUC: $updateUC || ULC: $updateLC")

            val lowcount1 = num3 / 10
            val lowcount2 = num3 % 10

            val checksum =
                (48 + upcount1) xor (48 + upcount2) xor (48 + lowcount1) xor (48 + lowcount2) xor 3

            println("Checksum: $checksum")

            val inp = byteArrayOf(
                4,
                80,
                2,
                86,
                (48 + upcount1).toByte(),
                (48 + upcount2).toByte(),
                (48 + lowcount1).toByte(),
                (48 + lowcount2).toByte(),
                3,
                checksum.toByte()
            )

            println("Byte Array: $inp")
//            for (b in inp) {
//                print("$b ")
//            }
            // Send data
            val dataToSend = "Hello, Serial!".toByteArray()
            usbSerialPort?.write(inp, 1000)


            // Receive data
            val buffer = ByteArray(16)
            val numBytesRead = usbSerialPort?.read(buffer, 1000) ?: 0
            return buffer.decodeToString(0, numBytesRead)

        } catch (e: IOException) {
            e.printStackTrace()
            return null
        } finally {
            usbSerialPort?.close()
        }


    }



}
