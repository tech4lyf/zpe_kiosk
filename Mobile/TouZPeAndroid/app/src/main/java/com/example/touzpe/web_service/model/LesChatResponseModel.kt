package com.security.savehumanity.Model

import com.google.gson.annotations.SerializedName

data class LesChatResponseModel(



	@field:SerializedName("memberphoto")
	val memberphoto: String? = null,

	@field:SerializedName("companyphoto")
	val companyphoto: String? = null,

	@field:SerializedName("transrefid")
	val transrefid: String? = null,

	@field:SerializedName("subject")
	val subject: String? = null,

	@field:SerializedName("status")
	val status: Boolean? = null,

	@field:SerializedName("status_desc")
	val status_desc: String? = null
)
