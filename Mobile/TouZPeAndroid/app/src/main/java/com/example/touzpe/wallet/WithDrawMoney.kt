package com.example.touzpe.wallet

import android.app.ProgressDialog
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.touzpe.R
import com.example.touzpe.adapter.AdapterWalletInstractions
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.google.gson.JsonObject
import com.smartpay.web_service.model.KycResponseModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.File

class WithDrawMoney : AppCompatActivity() {
    var progressDialog: ProgressDialog? = null

    private lateinit var etAmount: EditText
    private lateinit var etConfirmAmount: EditText
    private lateinit var etBankaccountName: EditText
    private lateinit var etMPIN: EditText
    var prefManager: PrefManager? = null
    private lateinit var tv_titile: TextView
    private lateinit var iv_back: ImageView
    private lateinit var etBankName: EditText
    private lateinit var etBankType: EditText
    private lateinit var etBankCharge: EditText
    private lateinit var etAccountAccount: EditText
    private lateinit var etBankIfSc: EditText
    private lateinit var instractionsRecyclerview: RecyclerView
    private lateinit var spinerBank: Spinner
    private var imageUri: Uri? = null
    var slectedBankId = ""
    var selectedBankPositions = 0;
    private var expensepic: File? = null
    private var bank_name: ArrayList<String>? = null
    private var bankId: ArrayList<String>? = null
    private var netBankingBanks: ArrayList<String>? = null
    private lateinit var tvBankName: TextView
    private lateinit var submitTv: AppCompatButton
    private var filePath: String = ""
    private lateinit var chargesDetails: LinearLayout
    private lateinit var tvCharges: TextView
    private lateinit var tvMini: TextView
    private lateinit var bankIfScCode: TextView
    private lateinit var bankCharges: TextView
    private lateinit var BankType: TextView
    private lateinit var tvMax: TextView
    private lateinit var layoutBankcharge: LinearLayout
    private lateinit var webview: WebView
    var redirctUrl = ""
    var docurl: String? = null
    private lateinit var btnCheckStatus: AppCompatButton
    var transactionsIdForcheckStatus = "";
    var i = 0;
    private lateinit var spinerBanks: Spinner
    private lateinit var layoutSelectesBanks: RelativeLayout
    private lateinit var goToSdk: AppCompatButton
    var paymentId = ""
    var finalOrderId = ""
    var amount = ""
    var confirmAmont = ""
    var mpin = ""

    var transactionsId = ""

    var userToken = ""
    var finaltoken = ""
    private lateinit var tvOffer: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_with_draw_money)
        bindview()
    }
    private fun bindview(){
        prefManager = PrefManager(this)
        bank_name = java.util.ArrayList()
        bankId = java.util.ArrayList()
        layoutSelectesBanks = findViewById(R.id.layoutSelectesBanks)
        netBankingBanks = java.util.ArrayList()
        bank_name!!.add("Select Bank")
        bankId!!.add("Select Bank")
        goToSdk = findViewById(R.id.goToSdk)
        etAccountAccount = findViewById(R.id.etAccountAccount)
        etBankaccountName = findViewById(R.id.etBankaccountName)

        etAmount = findViewById(R.id.amountEdit)
        etBankCharge = findViewById(R.id.etBankCharge)
        etConfirmAmount = findViewById(R.id.editConfirmAmount)
        etMPIN = findViewById(R.id.editMPIN)
        tvCharges = findViewById(R.id.tvUPIName)
        tvMini = findViewById(R.id.tvAccountHolderName)
        bankCharges = findViewById(R.id.bankCharges)
        BankType = findViewById(R.id.BankType)
        tvMax = findViewById(R.id.paymenttype)
        bankIfScCode = findViewById(R.id.bankIfScCode)
        tv_titile = findViewById(R.id.tv_titile)
        tvOffer= findViewById(R.id.tvWalletBalance);
        etBankName = findViewById(R.id.etBankName)
        layoutBankcharge = findViewById(R.id.layoutBankcharge)
        iv_back = findViewById(R.id.iv_back)
        chargesDetails = findViewById(R.id.layoutCharges);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)
        submitTv = findViewById(R.id.submitTv);
        spinerBanks = findViewById(R.id.spinerBanks)
        instractionsRecyclerview = findViewById(R.id.recyclerviewInstractions)
        spinerBank = findViewById(R.id.spinnerStatus)
        etBankType = findViewById(R.id.etBankType)
        withDrawPaymentPageload()
        etBankIfSc=findViewById(R.id.etBankIfSc)

        tv_titile.setText("Withdraw Wallet into Bank A/c")
        iv_back.setOnClickListener {
            onBackPressed()
        }


        submitTv.setOnClickListener {
            var  amount= etAmount.text.toString()
            var mpin = etMPIN.text.toString()

            if (amount.length <=0){
                Utitlity.getInstance().showSnackBar("Please Enter Amount", this)
            }else if (mpin.length <=0){
                Utitlity.getInstance().showSnackBar("Please Enter MPIN", this)

            }else if (mpin.length <=3){
                Utitlity.getInstance().showSnackBar("Please Enter Valid MPIN", this)
            }else {


                submitWithDrawRequest(bankId!!.get(selectedBankPositions), amount, mpin)
            }
        }




        spinerBank.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItem = parent.getItemAtPosition(position) as String

                if (position != 0) {

                    selectedBankPositions = position;
                    slectedBankId = bankId!!.get(position);
                    getSelectedBankDetails(bankId!!.get(position))

                    chargesDetails.visibility = View.VISIBLE

                } else {
                    selectedBankPositions = position;
                    chargesDetails.visibility = View.GONE
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Do nothing
            }
        }

    }


    fun withDrawPaymentPageload() {
        try {
            Utitlity.hideKeyboard(this)
            this.progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).withDrawPageLoad(jsonObject)
                .enqueue(object : Callback<KycResponseModel> {
                    override fun onResponse(
                        call: Call<KycResponseModel>,
                        response: Response<KycResponseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.status == true) {


                            //  setRecyclerView();


                            //setRecyclerView();
                            instractionsRecyclerview.setLayoutManager(LinearLayoutManager(this@WithDrawMoney))
                            val adapterInstruction = AdapterWalletInstractions(
                                this@WithDrawMoney,
                                response.body()!!.instruction_list
                            )

                            for (i in 0 until response!!.body()!!.banks_list?.size!!) {

                                bank_name!!.add(response!!.body()!!.banks_list?.get(i)?.bank_name.toString())
                                bankId!!.add(response!!.body()!!.banks_list?.get(i)?.bank_id.toString())

                            }
                            set_spinner_value()


                            instractionsRecyclerview.setAdapter(adapterInstruction)
                          //  tvOffer.visibility = View.GONE


                                tvOffer.setText("Main Wallet Balance "+getResources().getString(R.string.rs)+" "+response.body()!!.wallet_balance)


                        }


                    }

                    override fun onFailure(call: Call<KycResponseModel>, t: Throwable) {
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
    private fun set_spinner_value() {
        val aa: ArrayAdapter<*> =
            ArrayAdapter<Any?>(
                this, android.R.layout.simple_spinner_item,
                bank_name!! as List<Any?>
            )
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //Setting the ArrayAdapter data on the Spinner
        spinerBank.setAdapter(aa)
    }


    fun getSelectedBankDetails(bank_id:String) {
        try {
            Utitlity.hideKeyboard(this)
            this.progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            jsonObject.addProperty("bank_id", bank_id)
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).withDrawSelectedBankDetails(jsonObject)
                .enqueue(object : Callback<KycResponseModel> {
                    override fun onResponse(
                        call: Call<KycResponseModel>,
                        response: Response<KycResponseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.status == true) {
                            tvOffer.visibility= View.VISIBLE


                            etBankName.setText(""+response.body()!!.bank_details?.get(0)?.bank_account_name)
                            etBankName.isEnabled=false

                            //    tvMini.setText("" + response.body()?.bank_details?.get(0)?.bank_account)
                            etAccountAccount.setText("" + response.body()?.bank_details?.get(0)?.bank_account)
                            etAccountAccount.isEnabled=false
                            // tvMax.setText("" + response.body()!!.bank_details?.get(0)?.bank_account_name)

                            // tvCharges.setText("" + response.body()!!.bank_details?.get(0)?.bank_name)
                            etBankaccountName.setText(""+ response.body()!!.bank_details?.get(0)?.bank_name)
                            etBankaccountName.isEnabled=false
                            // bankIfScCode.setText("" + response.body()!!.bank_details?.get(0)?.bank_ifsc)
                            etBankIfSc.setText(""+ response.body()!!.bank_details?.get(0)?.bank_ifsc)
                            etBankIfSc.isEnabled=false
                            BankType.setText("" + response.body()!!.bank_details?.get(0)?.bank_type)
                            etBankType.setText("" + response.body()!!.bank_details?.get(0)?.bank_type)
                            etBankType.isEnabled=false

                            bankCharges.setText("" + response.body()!!.bank_details?.get(0)?.bank_charges)
                            etBankCharge.setText("" + response.body()!!.bank_details?.get(0)?.bank_charges)
                            etBankCharge.isEnabled=false


                        }


                    }

                    override fun onFailure(call: Call<KycResponseModel>, t: Throwable) {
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



    fun submitWithDrawRequest(bank_id:String, amount:String, mpin:String) {
        try {
            Utitlity.hideKeyboard(this)
            this.progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            jsonObject.addProperty("bank_id", bank_id)
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress())
            jsonObject.addProperty("amount", amount)
            jsonObject.addProperty("mpin", mpin)
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).submitWithDrawRequest(jsonObject)
                .enqueue(object : Callback<KycResponseModel> {
                    override fun onResponse(
                        call: Call<KycResponseModel>,
                        response: Response<KycResponseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.status == true) {

                            Utitlity.getInstance().showSnackBar(response.body()!!.statusDesc,this@WithDrawMoney)

                            onBackPressed()
                            response.body()!!.trans_id?.let { navigateionToDetailspage(it) }


                        }else{
                            Utitlity.getInstance().showSnackBar(response.body()!!.statusDesc,this@WithDrawMoney)
                        }


                    }

                    override fun onFailure(call: Call<KycResponseModel>, t: Throwable) {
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


    private fun navigateionToDetailspage(transactionsId:String){
        val intent = Intent(this, AddFundListDetails::class.java,)
        intent.putExtra("transId", transactionsId)
        intent .putExtra("type", "trans")
        startActivity(intent)
        finish()

    }
}