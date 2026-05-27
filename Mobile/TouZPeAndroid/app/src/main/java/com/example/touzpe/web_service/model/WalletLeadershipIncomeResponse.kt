package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class WalletLeadershipIncomeResponse(

	@field:SerializedName("statement")
	val result: List<IncomeItems?>? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("balance")
	val balance: String? = null,

	@field:SerializedName("balance_locked")
	val locked: String? = null,

	@field:SerializedName("balance_unclear")
	val uncleared: String? = null,

	@field:SerializedName("status")
	val status: Boolean? = null
)

data class IncomeItems(

	@field:SerializedName("bal_open")
	val openingBal: String? = null,

	@field:SerializedName("debit")
	val debit: String? = null,

	@field:SerializedName("credit")
	val credit: String? = null,

	@field:SerializedName("srno")
	val srNo: Int? = null,

	@field:SerializedName("bal_close")
	val closingBal: String? = null,

	@field:SerializedName("date")
	val date: String? = null,

	@field:SerializedName("trans_id")
	val transactionID: String? = null,

	@field:SerializedName("remark")
	val remark: String? = null
)
