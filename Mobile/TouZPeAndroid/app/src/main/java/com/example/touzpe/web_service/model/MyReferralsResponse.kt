package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class MyReferralsResponse(

    @field:SerializedName("results")
    val result: List<MyReferrals?>? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("total")
    val total: Int = 0,


    @field:SerializedName("total_active")
    val total_active: Int = 0,


    @field:SerializedName("status")
    val status: Boolean? = null


)

data class MyReferrals(

    @field:SerializedName("unique_id")
    val memberID: String? = null,


    @field:SerializedName("email")
    val email: String? = null,

    @field:SerializedName("SrNo")
    val srNo: Int? = null,

    @field:SerializedName("pay_amount")
    val pay_amount: String? = null,


    @field:SerializedName("pay_process")
    val pay_process: String? = null,

    @field:SerializedName("mobile")
    val mobile: String? = null,


    @field:SerializedName("name")
    val memberName: String? = null,



    @field:SerializedName("sponsor_id")
    val sponsor_id: String? = null,

    @field:SerializedName("sponsor_name")
    val sponsor_name: String? = null,

    @field:SerializedName("sponsor_mobile")
    val sponsor_mobile: String? = null,

    @field:SerializedName("joining_date")
    val joiningDate: String? = null,

    @field:SerializedName("isprime")
    val isprime: Boolean? = null,


//    @field:SerializedName("pay_amount")
//    val payamount: Float? = null,
//
//    @field:SerializedName("pay_process")
//    val pay_process: Float? = null


)
