package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class AccountDeactivateResponse(

    @field:SerializedName("instructions")
    val instructions: List<InstructionsItem?>? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,


    @field:SerializedName("minikyc_status")
    val minikyc_status: Boolean? = null,

    @field:SerializedName("account_status")
    val accountStatus: String? = null,

    @field:SerializedName("status")
    val status: Boolean? = null,


    )

