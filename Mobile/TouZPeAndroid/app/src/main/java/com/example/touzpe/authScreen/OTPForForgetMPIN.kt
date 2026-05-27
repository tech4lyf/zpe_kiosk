package com.example.touzpe.authScreen

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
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

class OTPForForgetMPIN : AppCompatActivity() {

    //define the all the widgetes

    var prefManager: PrefManager? = null
    var progressDialog: ProgressDialog? = null
    private lateinit var etFirst: EditText
    private lateinit var etSecond: EditText
    private lateinit var etThired: EditText
    private lateinit var etForth: EditText
    private lateinit var etFifth: EditText
    private lateinit var etSix: EditText
    private lateinit var tvMobileNumber: TextView
    private lateinit var tvnewMPIN: EditText
    private lateinit var tvOldMPIN: EditText

    //defin ethe forget mpi request id
    private lateinit var tvRequestId: TextView
    var otp = "";
    var newMPIN = ""
    var oldMPIN = ""

    var requrestId = "";
    var firstName = ""
    var userFastName = "";
    var userLastName = ""
    var userFatherName = ""
    var userMobileNumber = ""
    var userEmailAddress = "";

    //defint the button
    private lateinit var btnVerifyOTP: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otpfor_forget_mpin)
        init()
    }


    private fun init() {
        etFirst = findViewById(R.id.etFirst)
        tvMobileNumber = findViewById(R.id.tvMobileNumber);
        etSecond = findViewById(R.id.etSecond)
        etThired = findViewById(R.id.etThired)
        etForth = findViewById(R.id.etForth)
        etFifth = findViewById(R.id.etFifth)
        etSix = findViewById(R.id.etSixth)
        btnVerifyOTP = findViewById(R.id.btnLogin)
        tvnewMPIN = findViewById(R.id.etMobileNumber);
        tvOldMPIN = findViewById(R.id.etNewMPIN);
        tvRequestId = findViewById(R.id.tvRequestId)

        prefManager = PrefManager(this)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)
        getIntentby()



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
            newMPIN = tvnewMPIN.text.toString()
            oldMPIN = tvOldMPIN.text.toString();
            otp =
                etFirst.text.toString() + etSecond.text.toString() + etThired.text.toString() + etForth.text.toString() + etFifth.text.toString() + etSix.text.toString()
            if (otp.length <= 5) {
                Utitlity.getInstance().showSnackBar(
                    "Enter OTP", this
                )

            } else if (newMPIN.length <= 5) {
                Utitlity.getInstance().showSnackBar(
                    "Enter Valid New MPIN ", this
                )

            } else if (oldMPIN.length <= 5) {
                Utitlity.getInstance().showSnackBar(
                    "Enter Valid Confirm New MPIN", this
                )

            } else {
                userVerifyOTP()
            }
            //  userVerifyOTP();
        }
    }

    private fun getIntentby() {
        if (intent != null) {
            requrestId = intent.getStringExtra("requestId").toString()
            userFastName = intent.getStringExtra("validSecond").toString()
            userMobileNumber = intent.getStringExtra("mobileNumber").toString()
            tvMobileNumber.setText("" + userMobileNumber)
            tvRequestId.setText("Request#" + requrestId)
        }


    }

    fun userVerifyOTP() {
        try {
            Utitlity.hideKeyboard(this)
            progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("user_mobile", userMobileNumber)
            jsonObject.addProperty("otpcheck", otp)
            jsonObject.addProperty("requestid", requrestId)
            jsonObject.addProperty("mac_address", prefManager?.macAddress)
            jsonObject.addProperty("user_mpin", newMPIN)
            jsonObject.addProperty("user_mpin_confirm", oldMPIN)
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress())
            jsonObject.addProperty(
                "latitude",
                prefManager!!.getLatitude()
            )
            jsonObject.addProperty(
                "longitude",
                prefManager!!.getLongitude()
            )
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).forgetMPINValidations(jsonObject)
                .enqueue(object : Callback<UserId_Varify_responseModel> {
                    override fun onResponse(
                        call: Call<UserId_Varify_responseModel>,
                        response: Response<UserId_Varify_responseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.isStatus == true) {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@OTPForForgetMPIN
                            )


                            showSuccessAlert();
//                        Bundle bundle = new Bundle();
//                        bundle.putString("json", jsonObject.toString());
//                        bundle.putString("from", "register");
//                        bundle.putString("requestid", ((UserId_Varify_responseModel) response.body()).getRequestid());
//                        bundle.putString("validseconds", ((UserId_Varify_responseModel) response.body()).getValidseconds());
//                        bundle.putString("message", ((UserId_Varify_responseModel) response.body()).getStatusDesc());
//
//                        bundle.putString("mnumber", et_mobile.getText().toString().trim());
//                        Utitlity.getInstance().showSnackBar(((UserId_Varify_responseModel) response.body()).getStatusDesc(), RegistractionsFragment.this.getActivity());
//                        Fragment newFragment = new OTP_VarifyFragment();
//                        newFragment.setArguments(bundle);
//                        FragmentTransaction trasection = getFragmentManager().beginTransaction();
//                        if (!newFragment.isAdded()) {
//                            try {
//                                getFragmentManager().beginTransaction();
//                                trasection.replace(R.id.container_main, newFragment);
//                                trasection.addToBackStack("Register");
//                                trasection.commit();
//                            } catch (Exception e) {
//                            }
//                        } else {
//                            trasection.show(newFragment);
//                        }
                        } else {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@OTPForForgetMPIN

                            )
                        }
                    }

                    override fun onFailure(call: Call<UserId_Varify_responseModel>, t: Throwable) {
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