package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class BankAccountListResponse(

    @field:SerializedName("result")
    val result: List<BankAccountList?>? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("trans_id")
    val trans_id: String? = null



)

data class BankAccountList(

    @field:SerializedName("bankid")
    val bankid: Int? = null,

    @field:SerializedName("bank_id")
    val bank_id: Int? = null,

    @field:SerializedName("account")
    val account: String? = null,

    @field:SerializedName("bankname")
    val bankname: String? = null,

    @field:SerializedName("bank_name")
    val bank_name: String? = null,

    @field:SerializedName("accountno")
    val accountno: String? = null,

    @field:SerializedName("ifsccode")
    val ifsccode: String? = null
)
