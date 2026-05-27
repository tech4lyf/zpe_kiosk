package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class BillerParamsResponse(

    @field:SerializedName("param5")
    val param5: String? = null,

    @field:SerializedName("biller_name")
    val billerName: String? = null,

    @field:SerializedName("ispartpayment")
    val ispartpayment: Boolean? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("biller_code")
    val billerCode: String? = null,

    @field:SerializedName("param3")
    val param3: String? = null,

    @field:SerializedName("param4")
    val param4: String? = null,

    @field:SerializedName("billers_type")
    val billersType: String? = null,
    @field:SerializedName("minikyc_status")
    val minikyc_status: Boolean? = null,

    @field:SerializedName("param1")
    val param1: String? = null,

    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("fetch_option")
    val fetchOption: Boolean? = null,

    @field:SerializedName("param2")
    val param2: String? = null,

    @field:SerializedName("trans_status")
    val trans_status: String? = null,

    @field:SerializedName("trans_id")
    val trans_id: String? = null,
    @field:SerializedName("return_transid")
    val return_transid: String? = null,

    @field:SerializedName("amount")
    val amount: String? = null,

    @field:SerializedName("due_date")
    val dua_date: String? = null,

    @field:SerializedName("name")
    val name: String? = null,

    @field:SerializedName("fetchid_return")
    val fatchid_return: String? = null,

    @field:SerializedName("return_fetchid")
    val return_fetchid: String? = null,

    @field:SerializedName("duedate")
    val duedate: String? = null,

    @field:SerializedName("bill_date")
    val billdate: String? = null,

    @field:SerializedName("transid_return")
    val transid_return: String? = null,

    @field:SerializedName("return_billid")
    val return_billid: String? = null,

    @field:SerializedName("refid_return")
    val refid_return: String? = null
)
