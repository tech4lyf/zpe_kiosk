package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class BankDetailResponse(

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("bank")
    val bank: Bank? = null,

    @field:SerializedName("bank_ifsc")
    val bankIfsc: String? = null,


    @field:SerializedName("walletkyc_status")
    val walletkyc_status: Boolean? = null,


    @field:SerializedName("bank_status")
    val bankStatus: String? = "",

    @field:SerializedName("acc_payee")
    val accPayee: String? = null,

    @field:SerializedName("remark")
    val remark: String? = null,

    @field:SerializedName("trans_type")
    val tranType: List<TranTypeItem?>? = null,

    @field:SerializedName("bank_list")
    val bankList: List<BankListItem?>? = null,

    @field:SerializedName("bank_id")
    val bankId: Int? = null,

    @field:SerializedName("bank_image")
    val bankImage: String? = null,

    @field:SerializedName("bank_name")
    val bankName: String? = null,

    @field:SerializedName("acc_no")
    val accNo: String? = null,

    @field:SerializedName("status")
    val status: Boolean? = null
)

data class TranTypeItem(

    @field:SerializedName("trans_name")
    val transName: String? = null,

    @field:SerializedName("trans_id")
    val transId: String? = null
)

data class BankListItem(

    @field:SerializedName("bank_name")
    val bankName: String? = null,

    @field:SerializedName("bank_ifsc")
    val bankIfsc: String? = null
)

data class Bank(

    @field:SerializedName("account_name")
    val bankAccountname: String? = null,

    @field:SerializedName("bank_name")
    val bankBankname: String? = null,

    @field:SerializedName("account_no")
    val bankAccountno: String? = null,

    @field:SerializedName("remark")
    val remark: String? = null,

    @field:SerializedName("docsurl")
    val docsurl: String? = null,

    @field:SerializedName("ifsc_code")
    val bankIfsccode: String? = null
)
