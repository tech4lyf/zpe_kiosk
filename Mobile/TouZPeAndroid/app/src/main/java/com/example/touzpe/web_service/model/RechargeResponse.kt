package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class RechargeResponse(

    @field:SerializedName("trans_status")
    val responseStatus: String? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("trans_id")
    val trans_id: String? = null,

    @field:SerializedName("minikyc_status")
    val minikyc_status: Boolean? = null,

    @field:SerializedName("status")
    val status: Boolean? = null,

    )
