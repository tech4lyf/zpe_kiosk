package com.example.touzpe.deskboard

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.RelativeLayout
import com.example.touzpe.R
import com.example.touzpe.controller.AppController
import com.example.touzpe.recharges.PrivacyPolicyActivity

class MordenSideBarScreen : AppCompatActivity() {
    private lateinit var rlSupport:RelativeLayout
    private lateinit var termsConditionRl:RelativeLayout
    private lateinit var aboutUsRl:RelativeLayout
    private lateinit var termsAndcondtions:RelativeLayout
    private lateinit var privacyPolicyRl:RelativeLayout
    private lateinit var aboutUs:RelativeLayout
    private lateinit var refundAndCancllecd:RelativeLayout
    private lateinit var grievancee:RelativeLayout
    private lateinit var contactUs:RelativeLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_morden_side_bar_screen)
        bindview()
    }
    private fun bindview(){
        rlSupport=findViewById(R.id.productPurchaseRl)
        termsConditionRl=findViewById(R.id.termsConditionRl)
        aboutUsRl=findViewById(R.id.aboutUsRl)
        aboutUs=findViewById(R.id.aboutUs)
        contactUs=findViewById(R.id.contactUs)
        grievancee=findViewById(R.id.grievancee)
        refundAndCancllecd=findViewById(R.id.refundAndCancllecd)
        privacyPolicyRl=findViewById(R.id.privacyPolicyRl)
        termsAndcondtions=findViewById(R.id.termsAndcondtions)

        rlSupport.setOnClickListener {
            startActivity(Intent(this,LestChatScreen::class.java))
        }
        privacyPolicyRl.setOnClickListener {
           voidUrl(AppController.privacyPolicy,"Privacy Policy")


        }
        termsConditionRl.setOnClickListener {
            startActivity(Intent(this,MyOffers::class.java))
        }
        aboutUsRl.setOnClickListener {
            startActivity(Intent(this,MyNotificationsList::class.java))
        }
        aboutUs.setOnClickListener {
            voidUrl(AppController.aboutUs,"About Us")
        }

        refundAndCancllecd.setOnClickListener {
            voidUrl(AppController.refundAndCancellactions,"Refund & Cancellation")

        }
        termsAndcondtions.setOnClickListener {
            voidUrl(AppController.termsAndCondtions,"Terms & Conditions")

        }
        contactUs.setOnClickListener {
            voidUrl(AppController.contactUs,"Contact us")
        }
        grievancee.setOnClickListener {
            voidUrl(AppController.grivancyUrl,"Grievance")
        }
    }
    private fun voidUrl(url:String, titile:String){
        val intent = Intent(this, PrivacyPolicyActivity::class.java)

// Attach the data to the intent
        intent.putExtra("URL", url)
        intent.putExtra("titile", titile)

        startActivity(intent)

    }
}