package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class AddMoneyLoadResponse(

    @field:SerializedName("addmoney_instr")
    val addmoneyInstr: List<InstructionsItem?>? = null,


    @field:SerializedName("instructions")
    val instructions: List<instructions?>? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("minimum_amt")
    val minimumAmt: Double? = null,

    @field:SerializedName("account_status")
    val account_status: String? = null,

    @field:SerializedName("status")
    val status: Boolean? = null
)

data class AddmoneyInstrItem(

    @field:SerializedName("inst_id")
    val instId: Int? = null,

    @field:SerializedName("inst_name")
    val instName: String? = null
)


data class InstructionsItem(

    @field:SerializedName("inst_id")
    val instId: Int? = null,

    @field:SerializedName("inst_name")
    val instName: String? = null
)


data class instructions(

    @field:SerializedName("inst_id")
    val instId: Int? = null,

    @field:SerializedName("inst_name")
    val instName: String? = null
)