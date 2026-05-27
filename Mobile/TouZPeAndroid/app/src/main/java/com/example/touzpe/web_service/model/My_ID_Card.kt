package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class My_ID_Card(


    @field:SerializedName("status")
    val status: Boolean? = null,


    @field:SerializedName("company")
    val compay: List<get_compay?>? = null,



    @field:SerializedName("user_mobile")
    val user_mobile: String? = null,


    @field:SerializedName("user_designation")
    val user_designation: String? = null,

    @field:SerializedName("user_dob")
    val user_dob: String? = null,


    @field:SerializedName("user_id")
    val user_id: String? = null,



    @field:SerializedName("user_status")
    val user_status: String? = null,





    @field:SerializedName("user_aadhaar")
    val user_aadhaar: String? = null,

    @field:SerializedName("VERIFIED")
    val VERIFIED: String? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("nominee")
    val nominee: Nominee? = null,

    )

data class get_compay(

    @field:SerializedName("name")
    val name: String? = null,


    @field:SerializedName("address")
    val address: String? = null,

    @field:SerializedName("email")
    val email: String? = null,


    @field:SerializedName("district")
    val district: String? = null,


    @field:SerializedName("state")
    val state: String? = null,


    @field:SerializedName("pincode")
    val pincode: String? = null,

    )
