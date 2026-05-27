package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class RegVerifyResponsemodel(

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("merchantid")
    val merchantid: String? = null,

    @field:SerializedName("merchantpin")
    val merchantpin: String? = null,

    @field:SerializedName("supermerchantid")
    val supermerchantid: String? = null,

    @field:SerializedName("session_token")
    val session_token: String? = null,

    @field:SerializedName("status")
    val status: Boolean? = null
)