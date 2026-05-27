package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class KycResponseModel(


    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("instructions_list")
    val instructions_list: List<instructions_list?>? = null,

    @field:SerializedName("charges_details")
    val charges_details:charges_details? = null,


    @field:SerializedName("instruction_list")
    val instruction_list: List<instruction_list?>? = null,
    @field:SerializedName("banks_list")
    val banks_list: List<banks_list?>? = null,

    @field:SerializedName("transfer_type")
    val transfer_type: List<transfer_type?>? = null,

    @field:SerializedName("payment_list")
    val payment_list: List<payment_list?>? = null,


    @field:SerializedName("document_list")
    val document_list: List<document_list?>? = null,


    @field:SerializedName("mybank_list")
    val mybank_list: List<mybank_list?>? = null,

    @field:SerializedName("bank_list")
    val bank_list: List<bank_list?>? = null,


    @field:SerializedName("bank_details")
    val bank_details: List<bank_details?>? = null,


    @field:SerializedName("kyc_list")
    val kyc_list: List<kyc_list?>? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,
    @field:SerializedName("trans_id")
    val trans_id: String? = null,
    @field:SerializedName("wallet_balance")
    val wallet_balance: String? = null,


    @field:SerializedName("total_commission")
    val total_commission: Double? = null,


    @field:SerializedName("total_tds")
    val total_tds: Double? = null,

    @field:SerializedName("total_netcommission")
    val total_netcommission: Double? = null,
)

data class instructions_list(

    @field:SerializedName("instructions")
    val instructions: String? = null,


    )

data class banks_list(

    @field:SerializedName("bank_id")
    val bank_id: String? = null,
    @field:SerializedName("bank_name")
    val bank_name: String? = null,


    )

data class transfer_type(

    @field:SerializedName("transfer_name")
    val transfer_name: String? = null,
    @field:SerializedName("transfer_code")
    val transfer_code: String? = null,


    )

data class payment_list(

    @field:SerializedName("payment_id")
    val payment_id: String? = null,
    @field:SerializedName("payment_name")
    val payment_name: String? = null,


    )

data class instruction_list(

    @field:SerializedName("inst_name")
    val inst_name: String? = null,


    )

data class document_list(

    @field:SerializedName("document_id")
    val document_id: String? = null,

    @field:SerializedName("document_value")
    val document_value: String? = null,


    )


data class bank_details(

    @field:SerializedName("bank_id")
    val bank_id: String? = null,

    @field:SerializedName("bank_name")
    val bank_name: String? = null,
    @field:SerializedName("bank_account")
    val bank_account: String? = null,
    @field:SerializedName("bank_account_name")
    val bank_account_name: String? = null,
    @field:SerializedName("bank_ifsc")
    val bank_ifsc: String? = null,
    @field:SerializedName("bank_type")
    val bank_type: String? = null,
    @field:SerializedName("bank_charges")
    val bank_charges: String? = null,


    )

data class bank_list(

    @field:SerializedName("bank_ifsc")
    val bank_ifsc: String? = null,

    @field:SerializedName("bank_name")
    val bank_name: String? = null,


    )

data class kyc_list(

    @field:SerializedName("kyc_id")
    val kyc_id: String? = null,
    @field:SerializedName("image_url")
    val image_url: String? = null,

    @field:SerializedName("document_type")
    val document_type: String? = null,


    @field:SerializedName("upload_date")
    val upload_date: String? = null,
    @field:SerializedName("remarks")
    val remarks: String? = null,


    @field:SerializedName("verify_date")
    val verify_date: String? = null,


    @field:SerializedName("verify_status")
    val verify_status: String? = null,


    )

data class mybank_list(

    @field:SerializedName("bank_id")
    val bank_id: String? = null,
    @field:SerializedName("bank_name")
    val bank_name: String? = null,

    @field:SerializedName("ifsc_code")
    val ifsc_code: String? = null,

    @field:SerializedName("user_name")
    val user_name: String? = null,

    @field:SerializedName("remarks")
    val remarks: String? = null,

    @field:SerializedName("account_no")
    val account_no: String? = null,

    @field:SerializedName("verify_date")
    val verify_date: String? = null,

    @field:SerializedName("verify_status")
    val verify_status: String? = null,
    @field:SerializedName("image_url")
    val image_url: String? = null,


    )

data class charges_details(

    @field:SerializedName("payment_id")
    val payment_id: String? = null,
    @field:SerializedName("payment_charges")
    val payment_charges: String? = null,

    @field:SerializedName("minimum_amount")
    val minimum_amount: String? = null,

    @field:SerializedName("maximum_amount")
    val maximum_amount: String? = null,


    )
