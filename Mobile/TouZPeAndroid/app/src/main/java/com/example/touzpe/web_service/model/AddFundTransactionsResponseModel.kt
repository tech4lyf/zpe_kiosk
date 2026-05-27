package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class AddFundTransactionsResponseModel(
    @field:SerializedName("status")
    val status: Boolean? = null,
    @field:SerializedName("status_desc")
    val status_desc: String? = null,
    @field:SerializedName("order_status")
    val order_status: String? = null,
    @field:SerializedName("trans_id")
    val trans_id: String? = null,
    @field:SerializedName("order_id")
    val order_id: String? = null,
    @field:SerializedName("user_token")
    val user_token: String? = null,
    @field:SerializedName("token")
    val token: String? = null,
    @field:SerializedName("redirect_url")
    val redirect_url: String? = null,

    @field:SerializedName("instructions_list")
    val instructions_lists: List<instructions_lists?>? = null,


    @field:SerializedName("bank_details")
    val details_Bank: List<details_Bank>? = null,
)
data class details_Bank(
    @field:SerializedName("bank_name")
    val bank_name: String? = null,

);
data class instructions_lists(
    @field:SerializedName("bank_name")
    val bank_name: String? = null,

    )





