package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class MyAddressResponseModel(


    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("address_list")
    val result: List<address_list?>? = null,


    @field:SerializedName("status_desc")
    val statusDesc: String? = null,
)

data class address_list(

    @field:SerializedName("address_id")
    val address_id: String? = null,

    @field:SerializedName("address")
    val address: String? = null,

    @field:SerializedName("tehsil")
    val tehsil: String? = null,

    @field:SerializedName("district")
    val district: String? = null,

    @field:SerializedName("state")
    val state: String? = null,

    @field:SerializedName("pincode")
    val pincode: String? = null,

    @field:SerializedName("isdefault")
    val isdefault: Boolean? = null,

)
