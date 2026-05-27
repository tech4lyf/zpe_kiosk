package dev.testing.cashinoprinter.bill

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import com.izettle.html2bitmap.Html2Bitmap
import com.izettle.html2bitmap.content.WebViewContent
import org.apache.velocity.Template
import org.apache.velocity.VelocityContext
import org.apache.velocity.runtime.RuntimeServices
import org.apache.velocity.runtime.RuntimeSingleton
import org.apache.velocity.runtime.parser.node.SimpleNode
import java.io.StringWriter

val imageUrl = "file:///android_drawable/logopng.png"

fun billTemplate(billData: BillData): String {
    with(billData) {
        return """
          
          ""${'"'}
           <!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>SVG Circle Example</title>
</head>
<body>
    
   <?xml version="1.0" encoding="utf-8"?>
<!-- Generator: Adobe Illustrator 27.6.1, SVG Export Plug-In . SVG Version: 6.00 Build 0)  -->

      
        <div style="display:flex;height:100vh; width:100%; justify-content:center; align-items:center;">
            <div style="min-width:300px; width:400px;background:#fff;padding:20px;   ">
                <h2 style="padding:15px 0; margin:0;text-align: center;font-family: sans-serif; border-top:2px solid #333;border-bottom:2px solid #333;">Transaction Receipt</h2>
                <p style="font-family: sans-serif;color:#333">Date: <span>29/02/2024:04:32 PM</span></p>
                <p style="font-family: sans-serif;color:#333">Machine ID: <span>ZPE0123456</span></p>
                <div style="font-weight:500">
                    <div style="font-family: sans-serif;color:#333; display:flex; justify-content: space-between;align-items: center;">
                        <p>Transaction ID:</p>
                        <p>XXXXXXXXXX</p>
                    </div>
                    <div style="font-family: sans-serif;color:#333; display:flex; justify-content: space-between;align-items: center;">
                        <p>Transaction Amount:</p>
                        <p>&#8377; 100.00</p>
                    </div>
                    <div style="font-family: sans-serif;color:#333; display:flex; justify-content: space-between;align-items: center;">
                        <p>Transaction Status:</p>
                        <p>SUCCESS</p>
                    </div>
                    <div style="font-family: sans-serif;color:#333; display:flex; justify-content: space-between;align-items: center;">
                        <p>Balance Amount:</p>
                        <p>&#8377; 2000.00</p>
                    </div>
                     <p style="font-family: sans-serif;color:#333; text-align:center; border-bottom:1px solid #555; margin:0; padding:10px 0;">Customer Support: +91 98438 98458 </p>
                <p style="font-family: sans-serif;color:#333; text-align:center;margin:0; padding:10px 0;">Thank You for Using Zpe ATM</p>
                </div>
               
                <br/>
                <br/>
                <br/>
                <br/>
                <br/>
                <br/>
                <br/>
                <br/>
                <br/>
            </div>
        </div>

    </body>
</html>




            
        """.trimIndent()
    }
}

data class BillData(
    var paid: String = "",
    var token: String = "",
    var date: String = "",
    var patientDetails: String = "",
    var docterName: String = "",
    var transId: String = "",
    var rrn: String = "",
    var billNo: String = "",
    var consultationFee: String = "",
    var totalFee: String = "",
    var generatedDate: String = ""
)


fun generateTemplate(data: BillData): String? {
    try {
        val rs: RuntimeServices = RuntimeSingleton.getRuntimeServices()
        val sr = billTemplate(data)
        val sn: SimpleNode = rs.parse(sr, "print")
        val t = Template()
        t.setRuntimeServices(rs)
        t.data = sn
        t.initDocument()
        val vc = VelocityContext()
        val sw = StringWriter()
        t.merge(vc, sw)
        return sw.toString()
    } catch (e: Exception) {
        Log.e("billTemplate", "Error creating velocity Template", e)
    }
    return null
}

fun generateImage(context: Context, data: BillData): Bitmap? {
    val content = generateTemplate(data)
    return Html2Bitmap.Builder().setContext(context).setContent(WebViewContent.html(content))
        .build().bitmap
}