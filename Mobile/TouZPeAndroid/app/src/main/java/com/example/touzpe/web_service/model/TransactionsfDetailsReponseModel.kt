package com.smartpay.web_service.model

import com.google.gson.annotations.SerializedName

data class TransactionsfDetailsReponseModel(


    @field:SerializedName("status_desc")
    val statusDesc: String? = null,
    @field:SerializedName("balance")
    val balance: String? = null,
    @field:SerializedName("amount")
    val amount: String? = null,
    @field:SerializedName("wallet_balance")
    val wallet_balance: String? = null,
    @field:SerializedName("amount_in_words")
    val amount_in_words: String? = null,
    @field:SerializedName("user_photo")
    val user_photo: String? = null,
    @field:SerializedName("trans_id")
    val trans_id: String? = null,
    @field:SerializedName("user_name")
    val user_name: String? = null,
    @field:SerializedName("valid_timer")
    val valid_timer: String? = null,

    @field:SerializedName("ischarges")
    val ischarges: Boolean? = null,

    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("isbank_trans_ids")
    val isbank_trans_ids: Boolean? = null,

    @field:SerializedName("orders_list")
    val orders_list: orders_list? = null,
    @field:SerializedName("coupon_details")
    val coupon_details: coupon_details? = null,
    @field:SerializedName("bank_trans_ids")
    val bank_trans_ids: bank_trans_ids? = null,
    @field:SerializedName("user_balance")
    val user_balance: user_balance? = null,
    @field:SerializedName("charges_details")
    val charges_details: charges_detailsModal? = null,
    @field:SerializedName("commission_details")
    val commission_details: commission_details? = null,
    @field:SerializedName("param_details")
    val param_details: param_details? = null,
    @field:SerializedName("bill_details")
    val bill_details: bill_details? = null,

    @field:SerializedName("iscoupon")
    val iscoupon: Boolean? = null,

    @field:SerializedName("iscommission")
    val iscommission: Boolean? = null,


    @field:SerializedName("isbill_details")
    val isbill_details: Boolean? = null


)


data class orders_list(
    @field:SerializedName("trans_logo")
    val trans_logo: String? = null,
    @field:SerializedName("trans_type")
    val trans_type: String? = null,
    @field:SerializedName("bank_reference_id")
    val bank_reference_id: String? = null,

    @field:SerializedName("trans_date")
    val trans_date: String? = null,

    @field:SerializedName("trans_status")
    val trans_status: String? = null,

    @field:SerializedName("charges")
    val charges: String? = null,

    @field:SerializedName("refund_date")
    val refund_date: String? = null,

    @field:SerializedName("trans_id")
    val trans_id: String? = null,

    @field:SerializedName("trans_remark")
    val trans_remark: String? = null,

    @field:SerializedName("order_id")
    val order_id: String? = null,

    @field:SerializedName("trans_amount")
    val trans_amount: String? = null,
    @field:SerializedName("service_provider")
    val service_provider: String? = null,
    @field:SerializedName("service_type")
    val service_type: String? = null,
    @field:SerializedName("approve_date")
    val approve_date: String? = null,
    @field:SerializedName("bank_operator_id")
    val bank_operator_id: String? = null,

    @field:SerializedName("operator_id")
    val operator_id: String? = null,

    @field:SerializedName("account_no")
    val account_no: String? = null,
    @field:SerializedName("amount_in_words")
    val amount_in_words: String? = null,
)

data class bank_trans_ids(
    @field:SerializedName("operator_id")
    val operator_id: String? = null,
    @field:SerializedName("order_id")
    val order_id: String? = null,
    @field:SerializedName("reference_id")
    val reference_id: String? = null,

    )

data class user_balance(
    @field:SerializedName("balance_main")
    val balance_main: String? = null,

    )

data class charges_detailsModal(
    @field:SerializedName("charges_type")
    val charges_type: String? = null,
    @field:SerializedName("charges_amount")
    val charges_amount: String? = null,

    )
data class coupon_details(
    @field:SerializedName("coupon_code")
    val coupon_code: String? = null,
    @field:SerializedName("coupon_amount")
    val coupon_amount: String? = null,

    )

data class commission_details(
    @field:SerializedName("commission_type")
    val commission_type: String? = null,
    @field:SerializedName("commission_amount")
    val commission_amount: String? = null,

    )


data class param_details(
    @field:SerializedName("param1")
    val param1: String? = null,
    @field:SerializedName("param2")
    val param2: String? = null,
    @field:SerializedName("param3")
    val param3: String? = null,
    @field:SerializedName("param4")
    val param4: String? = null,
    @field:SerializedName("param5")
    val param5: String? = null,

    )

data class bill_details(
    @field:SerializedName("customer_name")
    val customer_name: String? = null,
    @field:SerializedName("customer_mobile")
    val customer_mobile: String? = null,
    @field:SerializedName("bill_no")
    val bill_no: String? = null,
    @field:SerializedName("bill_date")
    val bill_date: String? = null,
    @field:SerializedName("bill_duedate")
    val bill_duedate: String? = null,

    )