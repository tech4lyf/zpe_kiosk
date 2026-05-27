package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class MarginIndexResponseModel(


    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("margin_list")
    val result: List<margin_list?>? = null,


    @field:SerializedName("status_desc")
    val statusDesc: String? = null,


    @field:SerializedName("total_commission")
    val total_commission: Double? = null,


    @field:SerializedName("total_tds")
    val total_tds: Double? = null,

    @field:SerializedName("total_netcommission")
    val total_netcommission: Double? = null,
)

data class margin_list(

    @field:SerializedName("Status")
    val status: String? = null,

    @field:SerializedName("Transaction No")
    val transactionNo: String? = null,

    @field:SerializedName("trans_id")
    val transactionID: String? = null,

    @field:SerializedName("srno")
    val srNo: Int? = null,

    @field:SerializedName("Amount")
    val amount: String? = null,

    @field:SerializedName("tds")
    val tds: String? = null,

    @field:SerializedName("category")
    val category: String? = null,

    @field:SerializedName("remark")
    val remark: String? = null,


    @field:SerializedName("commissions")
    val commission: String? = null,

    @field:SerializedName("date")
    val date: String? = null,

    @field:SerializedName("Request ID")
    val requestID: String? = null,

    @field:SerializedName("ReceiptURL")
    val receiptURL: String? = null,

    @field:SerializedName("Bank Name")
    val bankName: String? = null,

    @field:SerializedName("Account Name")
    val accountName: String? = null,

    @field:SerializedName("GST(18%)")
    val gST18: String? = null,

    @field:SerializedName("Confirm Date")
    val confirmDate: String? = null,

    @field:SerializedName("IFSC Code")
    val iFSCCode: String? = null,

    @field:SerializedName("Deposit Date")
    val depositDate: String? = null,

    @field:SerializedName("Request Date")
    val requestDate: String? = null,

    @field:SerializedName("Net Amount")
    val netAmount: String? = null,

    @field:SerializedName("Pin Qty")
    val pinQty: String? = null,

    @field:SerializedName("service_provider")
    val serviceProvider: String? = null,

    @field:SerializedName("amount_range")
    val amountRange: String? = null,

    @field:SerializedName("commissions_prime")
    val commission_prime:String? = null,

    @field:SerializedName("isactive")
    val isActive: String    ? = null,

    @field:SerializedName("charges")
    val charges: String? = null,

    @field:SerializedName("Account No")
    val accountNo: String? = null
)
