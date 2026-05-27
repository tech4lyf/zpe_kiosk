package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class WalletResponseModel(
    @field:SerializedName("status")
    val status: Boolean? = null,
)
