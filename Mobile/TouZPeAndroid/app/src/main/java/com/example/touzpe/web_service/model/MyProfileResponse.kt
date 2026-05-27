package com.mayuronline.web_service.model

import com.google.gson.annotations.SerializedName

data class MyProfileResponse(

    @field:SerializedName("sponsor")
    val sponsor: Sponsor? = null,


    @field:SerializedName("company")
    val compay: List<company?>? = null,


    @field:SerializedName("banners")
    val banners: List<banners?>? = null,


    @field:SerializedName("address")
    val address: Address? = null,

    @field:SerializedName("user_designation")
    val user_designation: String? = null,


    @field:SerializedName("user_doj")
    val user_doj: String? = null,


    @field:SerializedName("user_aadhaar")
    val user_aadhaar: String? = null,


    @field:SerializedName("user_status")
    val user_status: String? = null,


    @field:SerializedName("user_id")
    val user_id: String? = null,

    @field:SerializedName("user_mobile")
    val user_mobile: String? = null,

    @field:SerializedName("user_dob")
    val user_dob: String? = null,

    @field:SerializedName("VERIFIED")
    val VERIFIED: String? = null,
    @field:SerializedName("trans_id")
    val trans_id: String? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("photo_url")
    val photo_url: String? = null,

    @field:SerializedName("nominee")
    val nominee: Nominee? = null,

    @field:SerializedName("user")
    val user: User? = null,

    @field:SerializedName("sidemenu")
    val sidemenu: Sidemenu? = null,




    @field:SerializedName("notifications")
    val notifications: Int? = null,




    @field:SerializedName("wallet_points")
    val wallet_points: wallet_points? = null,




    @field:SerializedName("status")
    val status: Boolean? = null,


    @field:SerializedName("isprime")
    val prime: Boolean? = null,

    @field:SerializedName("points_earned")
    val points_earned: Int? = null,

    @field:SerializedName("points_notify")
    val pointes_notify: String? = null,


    @field:SerializedName("points_process")
    val points_process: String? = null,
)

data class Nominee(

    @field:SerializedName("nominee_relation")
    val nomineeRelation: String? = null,

    @field:SerializedName("nominee_dob")
    val nomineeDob: String? = null,

    @field:SerializedName("nominee_name")
    val nomineeName: String? = null
)

data class Sponsor(

    @field:SerializedName("sponsor_name")
    val sponsorName: String? = null,

    @field:SerializedName("sponsor_id")
    val sponsorId: String? = null
)

data class Sidemenu(

    @field:SerializedName("user_is_pin_available")
    val user_is_pin_available: Boolean? = false,

    @field:SerializedName("current")
    val current: String? = null,

    @field:SerializedName("upcoming")
    val upcoming: String? = null
)



data class wallet_points(
    @field:SerializedName("credit_amount")
    val credit_amount: String? = null,

    @field:SerializedName("processing")
    val processing: String? = null,
)

data class User(

    @field:SerializedName("uniqueid")
    val uniqueid: String? = null,

    @field:SerializedName("gender")
    val gender: String? = null,

    @field:SerializedName("dob")
    val userDob: String? = null,


    @field:SerializedName("city")
    val city: String? = null,


    @field:SerializedName("district")
    val district: String? = null,


    @field:SerializedName("state")
    val state: String? = null,


    @field:SerializedName("pincode")
    val pincode: String? = null,


    @field:SerializedName("user_doj")
    val userDoj: String? = null,

    @field:SerializedName("verify_status")
    val userStatus: String? = null,

    @field:SerializedName("user_gender")
    val user_gender: String? = null,

    @field:SerializedName("emailid")
    val userEmail: String? = null,

    @field:SerializedName("user_id")
    val userId: String? = null,

    @field:SerializedName("mobile")
    val userMobile: String? = null,

    @field:SerializedName("name")
    val userName: String? = null,

    @field:SerializedName("panno")
    val userPan: String? = null,

    @field:SerializedName("aadhaarno")
    val userAadhaar: String? = null,

    @field:SerializedName("photo")
    val userPhoto: String? = null,

    @field:SerializedName("address")
    val address: String? = null,

    @field:SerializedName("roles")
    val userRole: String? = null
)

data class Address(

    @field:SerializedName("address_landmark")
    val addressLandmark: String? = null,

    @field:SerializedName("address_address")
    val addressAddress: String? = null,

    @field:SerializedName("address_state")
    val addressState: String? = null,

    @field:SerializedName("address_district")
    val addressDistrict: String? = null,

    @field:SerializedName("address_pincode")
    val addressPincode: String? = null,

    @field:SerializedName("address_city")
    val addressCity: String? = null
)

data class company(

    @field:SerializedName("name")
    val name: String? = null,


    @field:SerializedName("address")
    val address: String? = null,

    @field:SerializedName("email")
    val email: String? = null,


    @field:SerializedName("district")
    val district: String? = null,


    @field:SerializedName("state")
    val state: String? = null,


    @field:SerializedName("pincode")
    val pincode: String? = null,

    )

data class banners(

    @field:SerializedName("banner_id")
    val banner_id: String? = null,
    @field:SerializedName("banner_image")
    val banner_image: String? = null,

    @field:SerializedName("points_process")
    val point_process: String? = null,


    )
