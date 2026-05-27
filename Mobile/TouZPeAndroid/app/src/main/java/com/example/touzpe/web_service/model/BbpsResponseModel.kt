package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class BbpsResponseModel(


    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("instructions_list")
    val instructions_list: List<instructions_list?>? = null,

    @field:SerializedName("document_list")
    val document_list: List<document_list?>? = null,


    @field:SerializedName("mybank_list")
    val mybank_list: List<mybank_list?>? = null,

    @field:SerializedName("bank_list")
    val bank_list: List<bank_list?>? = null,


    @field:SerializedName("kyc_list")
    val kyc_list: List<kyc_list?>? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,


    @field:SerializedName("total_commission")
    val total_commission: Double? = null,


    @field:SerializedName("total_tds")
    val total_tds: Double? = null,

    @field:SerializedName("total_netcommission")
    val total_netcommission: Double? = null,
)