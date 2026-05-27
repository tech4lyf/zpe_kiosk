package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class GetDynamicParams(

    @field:SerializedName("status")
    val status: Boolean? = null,

    @field:SerializedName("status_desc")
val status_desc: String? = null,
    @field:SerializedName("is_param1")
val is_param1: Boolean? = null,
    @field:SerializedName("is_param2")
val is_param2: Boolean? = null,
    @field:SerializedName("is_param3")
val is_param3: Boolean? = null,
    @field:SerializedName("is_param4")
val is_param4: Boolean? = null,
    @field:SerializedName("is_param5")
val is_param5: Boolean? = null,

//
//    @field:SerializedName("param1")
//val param1: List<param1>? = null,

    @field:SerializedName("param2")
val param2: List<param2>? = null,
//    @field:SerializedName("param3")
//val param3: List<param3>? = null,
//    @field:SerializedName("param4")
//val param4: List<param4>? = null,
//    @field:SerializedName("param5")
//val param5: List<param5>? = null,
)
//
//
//data class param1(
//    @field:SerializedName("name")
//    val name: String? = null,
//    @field:SerializedName("max_length")
//    val max_length: Int? = null,
//    @field:SerializedName("is_numeric")
//    val is_numeric: Boolean? = null,
//    @field:SerializedName("is_mandatory")
//    val is_mandatory: Boolean? = null,
//
//
//
//    )

//
data class param2(
    @field:SerializedName("name")
    val name: String? = null,
    @field:SerializedName("max_length")
    val max_length: Int? = null,
    @field:SerializedName("is_numeric")
    val is_numeric: Boolean? = null,
    @field:SerializedName("is_mandatory")
    val is_mandatory: Boolean? = null,



    )
//
//
//data class param3(
//    @field:SerializedName("name")
//    val name: String? = null,
//    @field:SerializedName("max_length")
//    val max_length: Int? = null,
//    @field:SerializedName("is_numeric")
//    val is_numeric: Boolean? = null,
//    @field:SerializedName("is_mandatory")
//    val is_mandatory: Boolean? = null,
//
//
//
//    )
//data class param4(
//    @field:SerializedName("name")
//    val name: String? = null,
//    @field:SerializedName("max_length")
//    val max_length: Int? = null,
//    @field:SerializedName("is_numeric")
//    val is_numeric: Boolean? = null,
//    @field:SerializedName("is_mandatory")
//    val is_mandatory: Boolean? = null,
//
//
//
//    )
//data class param5(
//    @field:SerializedName("name")
//    val name: String? = null,
//    @field:SerializedName("max_length")
//    val max_length: Int? = null,
//    @field:SerializedName("is_numeric")
//    val is_numeric: Boolean? = null,
//    @field:SerializedName("is_mandatory")
//    val is_mandatory: Boolean? = null,
//
//
//
//    )