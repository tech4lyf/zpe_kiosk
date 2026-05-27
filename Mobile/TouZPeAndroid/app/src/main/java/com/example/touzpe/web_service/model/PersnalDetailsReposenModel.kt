package com.example.touzpe.web_service.model

import com.google.gson.annotations.SerializedName


data class PersnalDetailsReposenModel (

    @field:SerializedName("status")
    val status: Boolean? = null,


    @field:SerializedName("instruction_list")
    val instruction_list: List<instruction_list?>? = null,

//
//    @SerializedName("user_details")
//    private var user_details: user_details,


    @field:SerializedName("user_details")
    val user_details: user_details ,





    @field:SerializedName("status_desc")
    val statusDesc: String? = null,
)



data class instruction_list(

    @field:SerializedName("inst_name")
    val inst_name: String? = null,


    )


data class user_details(
    @SerializedName("unique_id")
    val unique_id: String? = null,

    @SerializedName("user_id")
    val userId: String? = null,

    @SerializedName("mobile")
    val mobile: String? = null,

    @SerializedName("name")
    val name: String? = null,

    @SerializedName("first_name")
    val first_name: String? = null,

    @SerializedName("last_name")
    val last_name: String? = null,

    @SerializedName("kyc_status")
    val kyc_status: String? = null,

    @SerializedName("pin_code")
    val pin_code: String? = null,

    @SerializedName("user_role")
    val user_role: String? = null,

    @SerializedName("email_id")
    val email_id: String? = null,

    @SerializedName("gender")
    val gender: String? = null,

    @SerializedName("fathername")
    val fathername: String? = null,

    @SerializedName("father_name")
    val father_name: String? = null,

    @SerializedName("aadhaar_no")
    val aadhaar_no: String? = null,

    @SerializedName("pan_no")
    val pan_no: String? = null,

    @SerializedName("district")
    val district: String? = null,

    @SerializedName("state")
    val state: String? = null,

    @SerializedName("address")
    val address: String? = null,

    @SerializedName("dob")
    val dob: String? = null,
)

