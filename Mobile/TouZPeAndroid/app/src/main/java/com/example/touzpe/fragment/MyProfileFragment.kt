package com.example.touzpe.fragment

import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import com.example.touzpe.R
import com.example.touzpe.authScreen.LoginScreen
import com.example.touzpe.deskboard.BankKycList
import com.example.touzpe.deskboard.ChangeMPIN
import com.example.touzpe.deskboard.KycStatus
import com.example.touzpe.deskboard.MarginIndex
import com.example.touzpe.deskboard.MyAddressList
import com.example.touzpe.deskboard.MyServicess
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.example.touzpe.web_service.model.ProfileDetails
import com.google.gson.JsonObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MyProfileFragment : Fragment() {
    // TODO: Rename and change types of parameters
    //define the address
    private lateinit var tvAddress: RelativeLayout

    private lateinit var cardviewCartlist: RelativeLayout
    var prefManager: PrefManager? = null

    var progressDialog: ProgressDialog? = null

    //define the change password
    private lateinit var cvChangePassword: RelativeLayout
    private lateinit var layoutMyAccount: RelativeLayout

    //define the report
    private lateinit var cardviewLogOut: RelativeLayout

    //define the edit profile
    private lateinit var ivEditProfile: ImageView
    private lateinit var tvMobileNumber: TextView
    private lateinit var ivProfile: ImageView

    //define for the chane mpin
    private lateinit var cvChangeMPIN: RelativeLayout
    private lateinit var tvUserName: TextView
    private lateinit var cvMarginIndex: RelativeLayout
    private lateinit var cvMyServices: RelativeLayout
    private lateinit var cvLogOut: RelativeLayout
    private lateinit var cardFullkyc: RelativeLayout
    private lateinit var cardBankKyc: RelativeLayout
    private lateinit var cardHistory: RelativeLayout
    private lateinit var cardviewReport: RelativeLayout
    private lateinit var cardviewAddWalletReport:RelativeLayout
    private lateinit var cardViewWallerReportList: RelativeLayout
    private lateinit var root: View


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        root= inflater.inflate(R.layout.fragment_my_profile, container, false)
        bindview()
        return  root
    }
    private fun  bindview(){
        prefManager = PrefManager(context)
        cvMarginIndex = root.findViewById(R.id.cardfav);
        cardviewReport = root.findViewById(R.id.cardviewWalletReport);
        cvMyServices = root.findViewById(R.id.cardsetting);
        cardViewWallerReportList = root.findViewById(R.id.cardViewWallerReportList);
        cardviewCartlist = root.findViewById(R.id.cartList)
        //  cardHistory = root.findViewById(R.id.cardviewreport)
        cardviewAddWalletReport = root.findViewById(R.id.cardviewAddFundReportsss)
        cardFullkyc = root.findViewById(R.id.cardFullkyc)
        cardBankKyc = root.findViewById(R.id.cardBankKyc)
        ivProfile = root.findViewById(R.id.iconProfile)
        tvAddress = root.findViewById(R.id.cardAddress)
        tvMobileNumber = root.findViewById(R.id.tvMobileNumber)
        tvUserName = root.findViewById(R.id.tvusername)
        progressDialog = Utitlity.getInstance().getProgressDialog(this.context, "Please wait...");
        cvChangePassword = root.findViewById(R.id.cardViewShippingAddress)
        cardviewLogOut = root.findViewById(R.id.cardlogout)
        ivEditProfile = root.findViewById(R.id.ivEditProfile)
        cvChangeMPIN = root.findViewById(R.id.cartList);
        cvLogOut = root.findViewById(R.id.cardviewReports);
        layoutMyAccount = root.findViewById(R.id.layoutMyAccount);

        cardviewLogOut.setOnClickListener {

            startActivity(Intent(context, KycStatus::class.java))
        }
        layoutMyAccount.setOnClickListener {

            startActivity(Intent(context, com.example.touzpe.deskboard.ProfileDetails::class.java))
        }
        cardBankKyc.setOnClickListener {

            startActivity(Intent(context, BankKycList::class.java))
        }
        cvMyServices.setOnClickListener {
            startActivity(Intent(context, MyServicess::class.java))

        }

        cvMarginIndex.setOnClickListener {

            startActivity(Intent(context, MarginIndex::class.java))

        }



        cvChangeMPIN.setOnClickListener {
startActivity(Intent(context, ChangeMPIN::class.java))
        }

        tvAddress.setOnClickListener {
            startActivity(Intent(context, MyAddressList::class.java))
        }
        ivEditProfile.setOnClickListener {
            startActivity(Intent(context, com.example.touzpe.deskboard.ProfileDetails::class.java))
        }

        cvLogOut.setOnClickListener {
           onPressLogout()
        }
    }

    private fun onPressLogout() {
        val dialog = context?.let { Dialog(it) }
        dialog!!.setContentView(R.layout.row_log_out)
        dialog.window!!.setLayout(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT
        )
        dialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window!!.setGravity(Gravity.CENTER)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        dialog.show()
        val tv_cancel = dialog.findViewById<TextView>(R.id.tv_cancel)
        val tv_logout = dialog.findViewById<TextView>(R.id.tv_log_out)

//
        tv_cancel.setOnClickListener { dialog.dismiss() }
        tv_logout.setOnClickListener {
            // CallLogout()
            getLogOut();
            dialog.dismiss()
        }
    }

    fun getLogOut() {
        try {

            this.progressDialog!!.show()
            val jsonObject = JsonObject()

            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress())
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).logOut(jsonObject)
                .enqueue(object : Callback<ProfileDetails> {
                    override fun onResponse(
                        call: Call<ProfileDetails>,
                        response: Response<ProfileDetails>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.isStatus == true) {
                            prefManager!!.clear()

                            startActivity(Intent(context, LoginScreen::class.java))
                            // finish()
                            requireActivity().finish();


                        } else {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                context as Activity?
                            )
                        }
                    }

                    override fun onFailure(
                        call: Call<ProfileDetails>,
                        t: Throwable
                    ) {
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