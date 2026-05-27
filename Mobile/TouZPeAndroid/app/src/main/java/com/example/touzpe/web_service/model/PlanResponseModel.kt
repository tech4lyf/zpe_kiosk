package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

class PlanResponseModel {

    @field:SerializedName("status_desc")
    val statusDesc: String? = null


    @field:SerializedName("plan_data")
    val planData: plan_data? = null


    @field:SerializedName("minikyc_status")
    val minikyc_status: Boolean? = null

    @field:SerializedName("status")
    val status: Boolean? = null


}

data class plan_data(
    @field:SerializedName("FULLTT")
    val fulltt: List<TOPUP?>? = null,

    @field:SerializedName("TOPUP")
    val topup: List<TOPUP>? = null,

    @field:SerializedName("3G/4G")
    val rechag: List<TOPUP>? = null,

    @field:SerializedName("name")
    val name: String? = "Jio"

) : Serializable

data class FULLTT(

    @field:SerializedName("validity")
    val validity: String? = null,

    @field:SerializedName("rs")
    val rs: String? = null,

    @field:SerializedName("desc")
    val desc: String? = null,

    @field:SerializedName("ast_update")
    val ast_update: String? = null,

    ) : Serializable

data class TOPUP(
    @field:SerializedName("validity")
    val validity: String? = null,

    @field:SerializedName("rs")
    val rs: String? = null,

    @field:SerializedName("desc")
    val desc: String? = null,

    @field:SerializedName("ast_update")
    val ast_update: String? = null,
) : Serializable
data class rechag(
    @field:SerializedName("validity")
    val validity: String? = null,

    @field:SerializedName("rs")
    val rs: String? = null,

    @field:SerializedName("desc")
    val desc: String? = null,

    @field:SerializedName("ast_update")
    val ast_update: String? = null,
) : Serializable
