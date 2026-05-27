package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

class My_Wallet_BalanceResponseModel(


    @field:SerializedName("wallet_main")
    val mainwallet: Wallet? = null,


    @field:SerializedName("status")
    val status: Boolean? = null,


    @field:SerializedName("wallet_earn")
    val wallet_earn: wallet_earn? = null,



    @field:SerializedName("notifications")
    val notifications: Int? = null,



    @field:SerializedName("app_version")
    val app_version:String ? = null,


    @field:SerializedName("rewards_notify")
    val reword_notify: Int? = null,

    @field:SerializedName("isprime")
    val isprime: Boolean? = null,

    @field:SerializedName("isprime_notify")
    val isprime_notify: String? = null,


    )

data class Wallet(

    @field:SerializedName("balance")
    val balance: String? = null,

    @field:SerializedName("locked")
    val locked: String? = null,

    @field:SerializedName("uncleared")
    val uncleared: String? = null
)


data class wallet_earn(

    @field:SerializedName("balance")
    val balance: String? = null,

    @field:SerializedName("locked")
    val locked: String? = null,

    @field:SerializedName("uncleared")
    val uncleared: String? = null
)
