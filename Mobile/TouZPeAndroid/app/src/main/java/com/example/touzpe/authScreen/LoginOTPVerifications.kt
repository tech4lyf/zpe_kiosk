package com.example.touzpe.authScreen

import android.app.ProgressDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.touzpe.R
import com.example.touzpe.deskboard.HomeScreen
import com.example.touzpe.testing.Testing
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.example.touzpe.web_service.model.LoginResponseModel
import com.google.gson.JsonObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginOTPVerifications : AppCompatActivity() {

    var prefManager: PrefManager? = null
    var progressDialog: ProgressDialog? = null
    private lateinit var etFirst: EditText
    private lateinit var etSecond: EditText
    private lateinit var etThired: EditText
    private lateinit var etForth: EditText
    private lateinit var etFifth: EditText
    private lateinit var etSix: EditText
    private lateinit var tvMobileNumber: TextView
    private lateinit var tvRequestId: TextView
    var otp = "";

    //defint the button
    private lateinit var btnVerifyOTP: Button
    var requrestId = "";
    var firstName = ""
    var userFastName = "";
    var userLastName = ""
    var userFatherName = ""
    var userMobileNumber = ""
    var userEmailAddress = "";
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_otpverifications)
        init()
        getIntentby()
    }
    private fun getIntentby() {
        if (intent != null) {
            requrestId = intent.getStringExtra("requestId").toString()
            userFastName = intent.getStringExtra("firstName").toString()
            userLastName = intent.getStringExtra("lastName").toString()
            userFatherName = intent.getStringExtra("fatherName").toString()
            userMobileNumber = intent.getStringExtra("mobileNumber").toString()
            userEmailAddress = intent.getStringExtra("userEmail").toString()
            tvMobileNumber.setText("" + userMobileNumber)
            tvRequestId.setText("Request#"+requrestId)
        }


    }


    //insizinging the all the widgetes
    private fun init() {
        etFirst = findViewById(R.id.etFirst)
        tvRequestId = findViewById(R.id.tvRequestId)
        tvMobileNumber = findViewById(R.id.tvMobileNumber);
        etSecond = findViewById(R.id.etSecond)
        etThired = findViewById(R.id.etThired)
        etForth = findViewById(R.id.etForth)
        etFifth = findViewById(R.id.etFifth)
        etSix = findViewById(R.id.etSixth)
        btnVerifyOTP = findViewById(R.id.btnLogin)

        prefManager = PrefManager(this)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)



        etFirst.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (etFirst.text.toString().trim().length == 1) {
                    etSecond.requestFocus()
                }
            }

            override fun afterTextChanged(s: Editable) {

            }
        })

        etSecond.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (etSecond.text.toString().trim().length == 1) {
                    etThired.requestFocus()
                } else if (etSecond.text.toString().trim().isEmpty()) {
                    etFirst.requestFocus()
                }
            }

            override fun afterTextChanged(s: Editable) {

            }
        })


        etThired.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (etThired.text.toString().trim().length == 1) {
                    etForth.requestFocus()
                } else if (etThired.text.toString().trim().isEmpty()) {
                    etSecond.requestFocus()
                }
            }

            override fun afterTextChanged(s: Editable) {

            }
        })


        etForth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (etForth.text.toString().trim().length == 1) {
                    etFifth.requestFocus()
                } else if (etForth.text.toString().trim().isEmpty()) {
                    etThired.requestFocus()
                }
            }

            override fun afterTextChanged(s: Editable) {

            }
        })

        etFifth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (etFifth.text.toString().trim().length == 1) {
                    etSix.requestFocus()
                } else if (etFifth.text.toString().trim().isEmpty()) {
                    etForth.requestFocus()
                }
            }

            override fun afterTextChanged(s: Editable) {

            }
        })

        etSix.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (etSix.text.toString().trim().isEmpty()) {
                    etFifth.requestFocus()
                }
            }

            override fun afterTextChanged(s: Editable) {

            }
        })
        btnVerifyOTP.setOnClickListener {
            // startActivity(Intent(this, Testing::class.java))
            //userVerifyOTP()
            otp =
                etFirst.text.toString() + etSecond.text.toString() + etThired.text.toString() + etForth.text.toString() + etFifth.text.toString() + etSix.text.toString()
            if (otp.length <= 5) {
                Utitlity.getInstance().showSnackBar(
                    "Enter OTP",
                    this@LoginOTPVerifications
                )

            } else {
                userVerifyOTP()
            }
        }
    }

    fun userVerifyOTP() {
        try {
            Utitlity.hideKeyboard(this)
            progressDialog!!.show()
            val jsonObject = JsonObject()

            jsonObject.addProperty("user_mobile", userMobileNumber)
//            jsonObject.addProperty("user_password", userEmailAddress)
            jsonObject.addProperty("user_mpin", otp)
//            jsonObject.addProperty("requestid", requrestId)
            jsonObject.addProperty("mac_address", prefManager!!.macAddress)
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress())
            jsonObject.addProperty(
                "latitude",
                prefManager!!.getLatitude()
            )
            jsonObject.addProperty(
                "longitude",
                prefManager!!.longitude
            )
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).verifyLogin(jsonObject)
                .enqueue(object : Callback<LoginResponseModel> {
                    override fun onResponse(
                        call: Call<LoginResponseModel>,
                        response: Response<LoginResponseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.isStatus == true) {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@LoginOTPVerifications
                            )
//

                            prefManager!!.putStrring(Constants.Name, response.body()!!.user_name)
                            prefManager!!.set_notifications(response.body()!!.user_photo)
                            prefManager!!.setLoginDetail(
                                response.body()!!.session_token,
                                "",
                                "",
                                "",
                                response.body()!!.user_name,
                                "",
                                userEmailAddress,
                                userMobileNumber,
                                response.body()!!.isKyc_status,
                                response.body()!!.user_photo,
                                response.body()!!.user_photo, true
                            )
                            startActivity(
                                Intent(
                                    this@LoginOTPVerifications,
                                    Testing::class.java
                                )
                            );
                            finish()
                            this@LoginOTPVerifications.prefManager!!.setLoginDetail(
                                response.body()!!.session_token,
                                "",
                                "",
                                "",
                                "",
                                "",
                                "",
"",
                                "",
                                "",
                                "",
                                true
                            )


                        } else {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@LoginOTPVerifications
                            )
                        }
                    }

                    override fun onFailure(call: Call<LoginResponseModel>, t: Throwable) {
                        progressDialog!!.dismiss()
                    }
                })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            this.progressDialog!!.dismiss()
            return
        }
    }
}