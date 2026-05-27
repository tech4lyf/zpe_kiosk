package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class MyServicesResponseModel(


    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("services_list")
    val services_list: List<services_list?>? = null,


    @field:SerializedName("status_desc")
    val statusDesc: String? = null,


)

data class services_list(

    @field:SerializedName("name")
    val name: String? = null,

    @field:SerializedName("status")
    val status: String? = null,
//
//    @field:SerializedName("status_company")
//    val status_company: String? = null,


    @field:SerializedName("commissions_prime")
    val commission_prime:String? = null,

    @field:SerializedName("status_company")
    val status_company: Boolean? = null,


    )
