package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class ReportDetailResponse(


    @field:SerializedName("orders_list")
    val result: List<orders_list?>? = null,


    @field:SerializedName("banklist")
    val banklist: List<banklist?>? = null,


    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("state")
    val state: String? = null,

    @field:SerializedName("getDefault_circle_code")
    val getDefault_circle_code: String? = null,


    @field:SerializedName("status")
    val status: Boolean? = null,


    @field:SerializedName("news_title")
    val news_title: String? = null,


    @field:SerializedName("news_details")
    val news_details: String? = null,


    @field:SerializedName("news_date")
    val news_date: String? = null,


    @field:SerializedName("trans_status")
    val trans_status: String? = null,


    @field:SerializedName("app_status")
    val app_status: Int? = null


)

data class orders_list(

    @field:SerializedName("status")
    val status: String? = null,


    @field:SerializedName("pincode")
    val pincode: String? = null,


    @field:SerializedName("aadhaar_no")
    val aadhaar_no: String? = null,


    @field:SerializedName("pan_no")
    val pan_no: String? = null,


    @field:SerializedName("docs_pancard")
    val docs_pancard: String? = null,


    @field:SerializedName("city")
    val city: String? = null,


    @field:SerializedName("state")
    val state: String? = null,


    @field:SerializedName("district")
    val district: String? = null,


    @field:SerializedName("service_type")
    val service: String? = null,

    @field:SerializedName("trans_logo")
    val trans_logo: String? = null,

    @field:SerializedName("service_provider")
    val serviceProvider: String? = null,

    @field:SerializedName("bankname")
    val bankname: String? = null,

    @field:SerializedName("account_payee")
    val accountPayee: String? = null,

    @field:SerializedName("account_no")
    val account_no: String? = null,

    @field:SerializedName("ifsc_code")
    val ifsc_code: String? = null,

    @field:SerializedName("trans_amount")
    val trans_amount: String? = null,

    @field:SerializedName("trans_status")
    val trans_status: String? = null,

    @field:SerializedName("amount")
    val transactionAmount: String? = null,

    @field:SerializedName("service_account")
    val serviceAccount: String? = null,


    @field:SerializedName("Bank RRN")
    val bankRRN: String? = null,

    @field:SerializedName("Terminal ID")
    val TerminalID: String? = null,

    @field:SerializedName("cashback")
    val cashback: String? = null,

    @field:SerializedName("trans_date")
    val date: String? = null,

    @field:SerializedName("request_date")
    val request_date: String? = null,

    @field:SerializedName("operator_id")
    val operatorID: String? = null,

    @field:SerializedName("cashback_code")
    val couponCode: String? = null,

    @field:SerializedName("amount_inwords")
    val amountInWords: String? = null,


    @field:SerializedName("trans_amount_inwords")
    val tAmountInWords: String? = null,

    @field:SerializedName("commissions")
    val commissions: String? = null,

    @field:SerializedName("trans_remark")
    val remark: String? = null,

    @field:SerializedName("customer_mobile")
    val customerMobile: String? = null,

    @field:SerializedName("charges")
    val charges: String? = null,

    @field:SerializedName("trans_type")
    val trans_type: String? = null,

    @field:SerializedName("payment_mode")
    val payment_mode: String? = null,

    @field:SerializedName("trans_charges")
    val charge: String? = null,

    @field:SerializedName("bank_amount")
    val amount: String? = null,

    @field:SerializedName("customer_name")
    val customerName: String? = null,

    @field:SerializedName("Deposit Date")
    val depositDate: String? = null,

    @field:SerializedName("request_type")
    val requestType: String? = null,


    @field:SerializedName("refund_date")
    val refdate: String? = null,

    @field:SerializedName("bank_ref_id")
    val bankReferenceID: String? = null,

    @field:SerializedName("receipt_url")
    val receiptURL: String? = null,

    @field:SerializedName("date_approve")
    val dateApprove: String? = null,


    @field:SerializedName("bank_trans_id")
    val bank_trans_id: String? = null,

    @field:SerializedName("trans_id")
    val transactionID: String? = null,

    @field:SerializedName("beneficiary")
    val beneficiary: List<Beneficiary?>? = null,

    @field:SerializedName("remitter")
    val remitter: List<Remitter?>? = null
)


data class banklist(

    @field:SerializedName("bank_name")
    val bank_name: String? = null,


    @field:SerializedName("bank_ifsc")
    val bank_ifsc: String? = null,


    )


data class Beneficiary(
    @field:SerializedName("Beneficiary Name")
    val beneficiaryName: String? = null,

    @field:SerializedName("Beneficiary A/c")
    val beneficiaryAcc: String? = null,

    @field:SerializedName("Bank Name")
    val bankName: String? = null,

    @field:SerializedName("Bank IFSC")
    val bankIFSC: String? = null
)

data class Remitter(
    @field:SerializedName("Remitter Name")
    val remitterName: String? = null,

    @field:SerializedName("Remitter Mobile")
    val remitterMobile: String? = null
)
