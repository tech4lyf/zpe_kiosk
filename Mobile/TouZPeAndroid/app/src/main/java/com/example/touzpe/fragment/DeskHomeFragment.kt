package com.example.touzpe.fragment

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.example.touzpe.R
import com.example.touzpe.adapter.MySliderImageAdapter
import com.example.touzpe.recharges.BroadBankRecharge
import com.example.touzpe.recharges.DTHRecharge
import com.example.touzpe.recharges.Electricity
import com.example.touzpe.recharges.FastTagReachage
import com.example.touzpe.recharges.InsuranceBillPayment
import com.example.touzpe.recharges.LoanRepayment
import com.example.touzpe.recharges.LpgGasBill
import com.example.touzpe.recharges.MobileRechanges
import com.example.touzpe.recharges.MobileRechargePoastpaid
import com.example.touzpe.recharges.WaterBill
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.google.gson.JsonObject
import com.smarteist.autoimageslider.IndicatorView.animation.type.IndicatorAnimationType
import com.smarteist.autoimageslider.SliderAnimations
import com.smarteist.autoimageslider.SliderView
import com.smartpay.web_service.model.TransactionsfDetailsReponseModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DeskHomeFragment : Fragment() {
    var a = 2

    //define the view
    private var root: View? = null
    var progressDialog: ProgressDialog? = null
    var prefManager: PrefManager? = null

    //define the image slider
    private lateinit var imageSlider: SliderView
    private var layoutseeall: LinearLayout? = null




    private lateinit var cvMobileRechanges: LinearLayout
    private lateinit var dthRechages: LinearLayout
    private lateinit var layoutMobilePostPaid: LinearLayout
    private lateinit var layoutElectricity: LinearLayout
    private lateinit var layoutWater: LinearLayout
    private lateinit var layoutBalance: CardView
    private lateinit var tvWalletBalance: TextView

    private lateinit var layoutwalletBalance: LinearLayout
    private lateinit var layoutWalletBalaceshow: LinearLayout
    private lateinit var layoutLPG: LinearLayout
    private lateinit var layoutFastTag: LinearLayout
    private lateinit var layoutBroadBank: LinearLayout
    private lateinit var layoutLoanRepayment: LinearLayout
    private lateinit var layoutInsurance: LinearLayout
    //define the view


    ///define the see all
    private lateinit var tvSeeAll: TextView
    private lateinit var tvWalletbalance: TextView


    //define the all the recharge
    private lateinit var parentMobileRechanges: CardView
    private lateinit var llmobilePrepaid:LinearLayout
    private lateinit var llDTH:LinearLayout
    private lateinit var llMobilePostpaid:LinearLayout
    private lateinit var llElectiry:LinearLayout
    private lateinit var llWaterBill:LinearLayout
    private lateinit var llGasBill:LinearLayout
    private lateinit var llFastTag:LinearLayout
    private lateinit var llLoanRepayment:LinearLayout
    private lateinit var llBroadBank:LinearLayout
    private lateinit var llInsurance:LinearLayout
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        root
        root =inflater.inflate(R.layout.fragment_desk_home, container, false)
        bindview()
        return  root
    }

    private fun bindview() {
        prefManager = PrefManager(requireContext())
        llDTH = root!!.findViewById(R.id.llDTH)
        llInsurance = root!!.findViewById(R.id.llInsurance)
        llBroadBank = root!!.findViewById(R.id.llBroadBank)
        llLoanRepayment = root!!.findViewById(R.id.llLoanRepayment)
        llFastTag = root!!.findViewById(R.id.llFastTag)
        llGasBill = root!!.findViewById(R.id.llGasBill)
        llWaterBill = root!!.findViewById(R.id.llWaterBill)
        llElectiry = root!!.findViewById(R.id.llElectiry)
        llMobilePostpaid = root!!.findViewById(R.id.llMobilePostpaid)

        progressDialog = Utitlity.getInstance().getProgressDialog(requireContext(), Constants.p_dialog_mgs)
        imageSlider = root!!.findViewById(R.id.slider)
        cvMobileRechanges = root!!.findViewById(R.id.cvMobileRechanges)
        llmobilePrepaid = root!!.findViewById(R.id.llmobilePrepaid)
        parentMobileRechanges = root!!.findViewById(R.id.parentMobileRechanges)
        dthRechages = root!!.findViewById(R.id.layoutDTH)
        layoutMobilePostPaid = root!!.findViewById(R.id.layoutMobilePostPaid)
        layoutElectricity = root!!.findViewById(R.id.layoutElectricity)
        layoutWater = root!!.findViewById(R.id.layoutWater)
        layoutLPG = root!!.findViewById(R.id.layoutLPG)
        tvWalletBalance = root!!.findViewById(R.id.tvWalletBalance)
        layoutFastTag = root!!.findViewById(R.id.layoutFastTag)
        layoutBalance = root!!.findViewById(R.id.layoutBalance)
        layoutInsurance = root!!.findViewById(R.id.layoutInsurance)
        layoutBroadBank = root!!.findViewById(R.id.layoutBroadBank)
        layoutLoanRepayment = root!!.findViewById(R.id.layoutLoanRepayment)

        llmobilePrepaid.setOnClickListener {
            startActivity(Intent(context, MobileRechanges::class.java))
        }

        llInsurance.setOnClickListener {
            startActivity(Intent(context, InsuranceBillPayment::class.java))
        }
        llBroadBank.setOnClickListener {
            startActivity(Intent(context, BroadBankRecharge::class.java))
        }
        llLoanRepayment.setOnClickListener {
            startActivity(Intent(context, LoanRepayment::class.java))
        }
        llFastTag.setOnClickListener {
            startActivity(Intent(context, FastTagReachage::class.java))
        }

        llGasBill.setOnClickListener {
            startActivity(Intent(context, LpgGasBill::class.java))
        }
        llWaterBill.setOnClickListener {
            startActivity(Intent(context, WaterBill::class.java))
        }
        llDTH.setOnClickListener {
            startActivity(Intent(context, DTHRecharge::class.java))
        }
        llMobilePostpaid.setOnClickListener {
            startActivity(Intent(context, MobileRechargePoastpaid::class.java))
        }
        llElectiry.setOnClickListener {
            startActivity(Intent(context, Electricity::class.java))
        }

        getWalletBalance()


        imageslider()
        setCV()

    }

    private fun setCV(){
        parentMobileRechanges.setCardBackgroundColor(getResources().getColor(android.R.color.white));

    }

    //image slider
//    private fun imageslider() {
//        val imageList: ArrayList<String> = ArrayList()
//        imageList.add("https://thumbs.dreamstime.com/z/branding-ecommerce-sales-website-marketing-flat-design-banner-illustration-showing-online-concept-e-business-to-purchase-103949402.jpg")
//        imageList.add("https://www.shutterstock.com/image-vector/flat-ecommerce-banner-online-shopping-260nw-1411197623.jpg")
//        imageList.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQCbB08v3-Z_s5ZxQudJuitZj13e0s3RFkLBg&usqp=CAU")
//        imageList.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQCbB08v3-Z_s5ZxQudJuitZj13e0s3RFkLBg&usqp=CAU")
//        setImageInSlider(imageList)
//    }
//
//    private fun setImageInSlider(images: ArrayList<String>) {
//        val adapter = MySliderImageAdapter(requireActivity())
//        imageSlider.startAutoCycle()
//        imageSlider.setIndicatorAnimation(IndicatorAnimationType.DROP)
//        imageSlider.setSliderTransformAnimation(SliderAnimations.DEPTHTRANSFORMATION)
//        adapter.renewItems(images)
//        imageSlider.setSliderAdapter(adapter)
//        imageSlider.isAutoCycle = true
//        imageSlider.startAutoCycle()
//    }

    private fun imageslider() {
        val imageList: ArrayList<Int> = ArrayList()
        imageList.add(R.drawable.slider1) // Replace "image1" with the actual name of your drawable resource
        imageList.add(R.drawable.slider2) // Replace "image2" with the actual name of your drawable resource
        imageList.add(R.drawable.slider3) // Replace "image3" with the actual name of your drawable resource
        imageList.add(R.drawable.slider4) // Replace "image4" with the actual name of your drawable resource
        setImageInSlider(imageList)
    }

    private fun setImageInSlider(images: ArrayList<Int>) {
        val adapter = MySliderImageAdapter(requireActivity())
        imageSlider.setIndicatorAnimation(IndicatorAnimationType.DROP)
        imageSlider.setSliderTransformAnimation(SliderAnimations.DEPTHTRANSFORMATION)
        adapter.renewItems(images)
        imageSlider.setSliderAdapter(adapter)
        imageSlider.isAutoCycle = true
        imageSlider.startAutoCycle()
    }





    fun getWalletBalance() {
        try {
            Utitlity.hideKeyboard(requireActivity())
            this.progressDialog!!.show()
            val jsonObject = JsonObject()

            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).walletBalance(jsonObject)
                .enqueue(object : Callback<TransactionsfDetailsReponseModel> {
                    override fun onResponse(
                        call: Call<TransactionsfDetailsReponseModel>,
                        response: Response<TransactionsfDetailsReponseModel>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.status == true) {

                            layoutBalance.visibility = View.GONE

                            tvWalletBalance.setText("Main Wallet Balance "+getResources().getString(R.string.rs)+" "+ response.body()!!.user_balance!!.balance_main)


                        } else {
                            layoutBalance.visibility = View.GONE
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                requireActivity()
                            )
                        }
                    }

                    override fun onFailure(call: Call<TransactionsfDetailsReponseModel>, t: Throwable) {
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
