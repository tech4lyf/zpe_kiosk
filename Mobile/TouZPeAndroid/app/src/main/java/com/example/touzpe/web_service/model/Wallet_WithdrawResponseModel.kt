package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class AepsDataResponse(

	@field:SerializedName("withdraw_instr")
	val reqWithdraw: List<ReqTransferItem?>? = null,

	@field:SerializedName("req_transfer")
	val reqTransfer: List<ReqTransferItem?>? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("balance")
	val balance: String? = null,

	@field:SerializedName("bank_acc_holder")
	val bankAccHolder: String? = null,

	@field:SerializedName("bank_ifsc")
	val bankIfsc: String? = null,

	@field:SerializedName("bank_name")
	val bankName: String? = null,

	@field:SerializedName("request_type")
	val reqType: List<ReqTypeItem?>? = null,

	@field:SerializedName("status")
	val status: Boolean? = null,

	@field:SerializedName("bank_acc_no")
	val bankAccNo: String? = null
)

data class ReqTransferItem(

	@field:SerializedName("inst_name")
	val name: String? = null,

	@field:SerializedName("inst_id")
	val id: Int? = null
)

data class ReqTypeItem(

	@field:SerializedName("req_id")
	val reqId: String? = null,

	@field:SerializedName("req_name")
	val reqName: String? = null
)