package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class AboutUsResponse(

	@field:SerializedName("data")
	val news: List<AboutItem?>? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("status")
	val status: Boolean? = null
)

data class AboutItem(

	@field:SerializedName("Heading")
	val Heading: String? = null,

	@field:SerializedName("Aboutus")
	val Aboutus: String? = null
)
