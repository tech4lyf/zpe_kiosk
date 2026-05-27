package com.example.touzpe.deskboard

import android.app.Dialog
import android.app.ProgressDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.example.touzpe.R
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.example.touzpe.web_service.model.ChangePasswordResponseModel
import com.google.gson.JsonObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AlForgetMPIN : AppCompatActivity() {
    //define the all the text box
    var prefManager: PrefManager? = null
    var progressDialog: ProgressDialog? = null
    private lateinit var etFirst: EditText
    private lateinit var etSecond: EditText
    private lateinit var etThired: EditText
    private lateinit var etForth: EditText
    private lateinit var etFifth: EditText
    private lateinit var etSix: EditText
    private lateinit var etNewPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var layoutOTP: LinearLayout
    private lateinit var tvTitle: TextView
    private lateinit var ivBack: ImageView
    var otp = "";

    //defint the button
    private lateinit var btnVerifyOTP: Button
    var requrestId = "";
    var oldpin = "";
    var newPin = "";
    private lateinit var tvRequestId: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_al_forget_mpin)
        init()
    }

    private fun init() {
        etFirst = findViewById(R.id.etFirst)
        ivBack = findViewById(R.id.iv_back)
        tvTitle = findViewById(R.id.tv_titile)
        tvRequestId = findViewById(R.id.tvRequestId)
        etSecond = findViewById(R.id.etSecond)
        etThired = findViewById(R.id.etThired)
        etForth = findViewById(R.id.etForth)
        layoutOTP = findViewById(R.id.layoutOtp)
        etFifth = findViewById(R.id.etFifth)
        etSix = findViewById(R.id.etSixth)
        btnVerifyOTP = findViewById(R.id.btnLogin)

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        prefManager = PrefManager(this)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)


        ivBack.setOnClickListener {
            onBackPressed()
        }
        tvTitle.setText("Forget MPIN")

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
        forGetPasswordAfterLogin();
        btnVerifyOTP.setOnClickListener {
            // startActivity(Intent(this, Testing::class.java))
            //userVerifyOTP()
            otp =
                etFirst.text.toString() + etSecond.text.toString() + etThired.text.toString() + etForth.text.toString() + etFifth.text.toString() + etSix.text.toString()

            newPin = etNewPassword.text.toString();
            oldpin = etConfirmPassword.text.toString()
            if (otp.length <= 5) {
                Utitlity.getInstance().showSnackBar(
                    "Please Enter Valid OTP ", this
                )
            } else if (newPin.length < 1) {
                Utitlity.getInstance().showSnackBar(
                    "Please Enter New MPIN ", this
                )

            } else if (oldpin.length < 1) {
                Utitlity.getInstance().showSnackBar(
                    "Please Enter Confirm MPIN ", this
                )

            } else if (oldpin.length < 4) {
                Utitlity.getInstance().showSnackBar(
                    "Confirm Password Must be Greater than 5 character ", this
                )
            } else if (newPin.length < 4) {
                Utitlity.getInstance().showSnackBar(
                    "Confirm Password Must be Greater then 5 character ", this
                )

            } else {
                //forGetPasswordAfterLogin()
                forGetPasswordAfterLoginValidations()

            }
//            userVerifyOTP();
        }
    }

    fun forGetPasswordAfterLogin() {
        try {
            progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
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
                .create(APIService::class.java) as APIService).afForgetMPINInisiate(jsonObject)
                .enqueue(object : Callback<ChangePasswordResponseModel> {
                    override fun onResponse(
                        call: Call<ChangePasswordResponseModel>,
                        response: Response<ChangePasswordResponseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.isStatus == true) {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc, this@AlForgetMPIN
                            )
                            layoutOTP.visibility = View.VISIBLE

                            requrestId = response!!.body()!!.requestid
                            tvRequestId.setText("Request ID : " + requrestId)
                            //showSuccessAlert()


                        } else {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@AlForgetMPIN
                            )
                        }
                    }

                    override fun onFailure(call: Call<ChangePasswordResponseModel>, t: Throwable) {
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

    private fun showSuccessAlert(dec: String) {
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
        cancelTv.setText("" + dec)
        retryTv.setOnClickListener {
            dialog.dismiss()
            finish()
            //  startActivity(Intent(this, UserLoginScreen::class.java))
        }


    }

    override fun onStart() {

        super.onStart()
    }

    fun forGetPasswordAfterLoginValidations() {
        try {
            Utitlity.hideKeyboard(this)
            progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress())
            jsonObject.addProperty("mpin_new", newPin)
            jsonObject.addProperty("mpin_confirm", oldpin)
            jsonObject.addProperty("requestid", requrestId)
            jsonObject.addProperty("otpcheck", otp)
            jsonObject.addProperty(
                "latitude",
                prefManager!!.getLatitude()
            )
            jsonObject.addProperty(
                "longitude",
                prefManager!!.longitude
            )
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).afLoginForgetMPINValidations(
                jsonObject
            )
                .enqueue(object : Callback<ChangePasswordResponseModel> {
                    override fun onResponse(
                        call: Call<ChangePasswordResponseModel>,
                        response: Response<ChangePasswordResponseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.isStatus == true) {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc, this@AlForgetMPIN
                            )

                            showSuccessAlert(response!!.body()!!.statusDesc)

                        } else {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@AlForgetMPIN
                            )
                        }
                    }

                    override fun onFailure(call: Call<ChangePasswordResponseModel>, t: Throwable) {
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