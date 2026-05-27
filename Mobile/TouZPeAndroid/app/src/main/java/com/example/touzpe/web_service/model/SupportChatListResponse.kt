package com.security.savehumanity.Model

import com.google.gson.annotations.SerializedName

data class SupportChatListResponse(

	@field:SerializedName("chat_list")
	val chatlist: List<chat_list?>? = null,

	@field:SerializedName("memberphoto")
	val memberphoto: String? = null,

	@field:SerializedName("company_photo")
	val companyphoto: String? = null,

	@field:SerializedName("ticket_id")
	val transrefid: String? = null,

	@field:SerializedName("subject")
	val subject: String? = null,

	@field:SerializedName("status")
	val status: Boolean? = null,

	@field:SerializedName("status_desc")
	val status_desc: String? = null
)

data class chat_list(

	@field:SerializedName("description")
	val description: String? = null,

	@field:SerializedName("date_support")
	val date_support: String? = null,

	@field:SerializedName("reply_by")
	val reply_by: String? = null
)


