package com.example.touzpe.authScreen

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.touzpe.R
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.example.touzpe.web_service.model.UserId_Varify_responseModel
import com.google.gson.JsonObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ForgetMPIN : AppCompatActivity() {
    //defint the all the view
    private lateinit var tvSendCode: Button

    var progressDialog: ProgressDialog? = null
    var prefManager: PrefManager? = null
    private lateinit var etMobileNumber: EditText
    private lateinit var tvSignup: TextView
    var mobileNumber = "";
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forget_mpin)
        init()
    }

    //insilizing the all the widgetes
    private fun init() {
        prefManager = PrefManager(this)
        tvSendCode = findViewById(R.id.btnLogin)
        etMobileNumber = findViewById(R.id.etMobileNumber)
        tvSignup = findViewById(R.id.tvSignup)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)

        tvSendCode.setOnClickListener {
            //startActivity(Intent(this, OTPVerificationScreen::class.java))
            mobileNumber = etMobileNumber.text.toString();
            if (mobileNumber.length <= 9) {
                Utitlity.getInstance().showSnackBar("Please Enter Valid Mobile Number", this)
            } else {
                onpressFogetPassword()
            }
        }
        tvSignup.setOnClickListener {
            onBackPressed()
        }
    }

    fun onpressFogetPassword() {
        try {
            Utitlity.hideKeyboard(this)
            progressDialog?.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("user_mobile", mobileNumber)
            jsonObject.addProperty("mac_address", prefManager?.macAddress)
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress())
            jsonObject.addProperty(
                "latitude",
                prefManager?.getLatitude()
            )
            jsonObject.addProperty(
                "longitude",
                prefManager?.longitude
            )
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).forgetPassword(jsonObject)
                .enqueue(object : Callback<UserId_Varify_responseModel> {
                    override fun onResponse(
                        call: Call<UserId_Varify_responseModel>,
                        response: Response<UserId_Varify_responseModel>
                    ) {
                        progressDialog?.dismiss()
                        if (response.body()!!.isStatus == true) {
                            Utitlity.getInstance()
                                .showSnackBar(response.body()!!.statusDesc, this@ForgetMPIN)
                            //

                            startActivity(
                                Intent(
                                    this@ForgetMPIN,
                                    OTPForForgetMPIN::class.java
                                ).putExtra(
                                    "requestId", response.body()!!
                                        .requestid
                                ).putExtra("validSecond", response.body()!!.validseconds)
                                    .putExtra("mobileNumber", mobileNumber)
                            )
                            finish()

//
                        } else {
                            Utitlity.getInstance()
                                .showSnackBar(response.body()!!.statusDesc, this@ForgetMPIN)
                        }
                    }

                    override fun onFailure(call: Call<UserId_Varify_responseModel>, t: Throwable) {
                        progressDialog?.dismiss()
                    }
                })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            this.progressDialog?.dismiss()
            return
        }
    }
    private fun showSuccessAlert() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.success_dialog)
        dialog.window!!.setLayout(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT
        )
        dialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window!!.setGravity(Gravity.CENTER)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        dialog.show()
        val retryTv = dialog.findViewById<TextView>(R.id.tv_okay)
        val cancelTv = dialog.findViewById<TextView>(R.id.tv_message)
        cancelTv.setText("MPIN Changed Successfully!!")
        retryTv.setOnClickListener {
            dialog.dismiss()
            finish()
            startActivity(Intent(this, LoginScreen::class.java))
        }
        cancelTv.setOnClickListener {
            dialog.dismiss()
            finish()
        }

    }
}