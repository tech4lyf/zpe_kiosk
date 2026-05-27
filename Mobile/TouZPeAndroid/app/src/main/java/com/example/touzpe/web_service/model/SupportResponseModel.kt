package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class SupportResponseModel (

    @field:SerializedName("status")
    val status: Boolean? = null,
    @field:SerializedName("tickets_all")
    val tickets_all: String? = null,
    @field:SerializedName("tickets_pending")
    val tickets_pending: String? = null,
    @field:SerializedName("tickets_closed")
    val tickets_closed: String? = null,


    @field:SerializedName("status_desc")
    val statusDesc: String? = null,


    @field:SerializedName("ticket_list")
    val data: List<ticket_list?>? = null,



)


data class ticket_list(

    @field:SerializedName("ticket_id")
    val ticket_id: String? = null,

    @field:SerializedName("date_closed")
    val date_closed: String? = null,

    @field:SerializedName("date_support")
    val date_support: String? = null,

    @field:SerializedName("status")
    val status: String? = null,

    @field:SerializedName("subject")
    val subject: String? = null
)