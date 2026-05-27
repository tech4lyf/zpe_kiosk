package com.security.savehumanity.Model

import com.google.gson.annotations.SerializedName

data class SupportListResponse(

	@field:SerializedName("results")
	val data: List<DataItem?>? = null,

	@field:SerializedName("status")
	val status: Boolean? = null,

	@field:SerializedName("tickets_all")
	val alltickets: String? = null,

	@field:SerializedName("tickets_pending")
	val pendingtickets: String? = null,

	@field:SerializedName("tickets_closed")
	val closedtickets: String? = null,

	@field:SerializedName("status_desc")
	val status_desc: String? = null
)

data class DataItem(

	@field:SerializedName("subject")
	val Subject: String? = null,

	@field:SerializedName("ticket_id")
	val TransRefID: String? = null,

	@field:SerializedName("date_support")
	val DateSupport: String? = null,

	@field:SerializedName("date_closed")
	val DateClosed: String? = null,

	@field:SerializedName("status")
	val Status: String? = null
)