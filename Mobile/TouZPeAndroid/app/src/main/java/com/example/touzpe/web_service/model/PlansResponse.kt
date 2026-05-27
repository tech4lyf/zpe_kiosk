package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

class PlansResponse(

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("plan_data")
    val planData: List<PlanDataItem?>? = null,

    @field:SerializedName("billers_type")
    val billersType: String? = null,

    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("minikyc_status")
    val mini_kycstatus: Boolean? = null

) : Serializable


data class PlanDataItem(

    @field:SerializedName("name")
    val name: String? = null,

    @field:SerializedName("productList")
    val productList: List<ProductListItem?>? = null
) : Serializable

data class ProductListItem(

    @field:SerializedName("rs")
    val talktime: String? = null,

    @field:SerializedName("data")
    val data: String? = null,

    @field:SerializedName("displayName")
    val displayName: String? = null,

    @field:SerializedName("price")
    val price: Double? = null,

    @field:SerializedName("desc")
    val description: String? = null,

    @field:SerializedName("validity")
    val validity: String? = null,

    @field:SerializedName("circle")
    val circle: String? = null,

    @field:SerializedName("paytype")
    val paytype: String? = null
) : Serializable