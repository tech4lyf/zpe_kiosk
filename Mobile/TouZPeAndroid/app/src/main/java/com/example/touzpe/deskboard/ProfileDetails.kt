package com.example.touzpe.deskboard

import android.Manifest
import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.view.Gravity
import android.view.MenuItem
import android.view.View
import android.view.WindowManager
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.AppCompatButton
import com.example.touzpe.R
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.example.touzpe.web_service.model.MyData
import com.example.touzpe.web_service.model.ProfileDetails
import com.google.gson.JsonObject
import com.mayuronline.web_service.model.MyProfileResponse
import com.msrpay.utils.AppPreference
import com.squareup.picasso.Picasso
import com.theartofdev.edmodo.cropper.CropImage
import com.theartofdev.edmodo.cropper.CropImageView
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.File
import java.io.IOException
import java.util.Calendar
import java.util.Date

class ProfileDetails : AppCompatActivity() {
    private lateinit var ivProfile: ImageView
    var progressDialog: ProgressDialog? = null
    var prefManager: PrefManager? = null
    private lateinit var etFirstName: EditText
    private lateinit var etuniteId: EditText
    private lateinit var etMobileNumber: EditText
    private lateinit var etGender: EditText
    private lateinit var etEmail: EditText
    private lateinit var etDob: EditText
    private lateinit var etAccountStatus: EditText
    private lateinit var etFatherName: EditText
    private lateinit var btnUpdateProfile: AppCompatButton
    private lateinit var btnChangeProfile: ImageView
    private lateinit var ivBack: ImageView
    private lateinit var ivAdd: ImageView
    private lateinit var etPanNumber:EditText
    private lateinit var etFullAddress:EditText
    private lateinit var etDistrict:EditText
    private lateinit var etState:EditText
    private lateinit var etAadharNumber:EditText
    private lateinit var etStatus:EditText
    private lateinit var etUserRole:EditText
    private lateinit var etPinCode:EditText
    private lateinit var tv_uniqe_id:TextView
    var dobof = "";


    var image_uri = ""
    private var filePath: String = ""


    private var expensepic: File? = null
    private var imageUri: Uri? = null

    private lateinit var tvUpdateProfileDetails: TextView
    var get_gender: String? = null
    var ndob = "";
    var fromDate = ""
    var date: DatePickerDialog.OnDateSetListener? = null
    val myCalendar = Calendar.getInstance()
    var gender = arrayOf("Select Gender", "Male", "Female", "Other")
    var documentURL = ""
    private lateinit var etivProfile: ImageView
    var CAMERA_PICTURE_REQUEST_CODE = 101
    private val cameraPermissionCode = 100
    private val galleryPermissionCode = 200

    //define the toolbar
    private lateinit var tvTitile: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_details)
        init()
    }

    private fun init() {
        prefManager = PrefManager(this)
        ivAdd = findViewById(R.id.ivAdd)
        tvTitile = findViewById(R.id.tv_titile)
        etPinCode = findViewById(R.id.etPinCode)
        etDob = findViewById(R.id.etDob)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)
        etivProfile = findViewById(R.id.iv_profile)
        tvUpdateProfileDetails = findViewById(R.id.tvUpdateProfile)
        etFullAddress = findViewById(R.id.etFullAddress)
        etPanNumber = findViewById(R.id.etPanNumber)
        etStatus = findViewById(R.id.etStatus)
        etAadharNumber = findViewById(R.id.etAadharNumber)
        btnUpdateProfile = findViewById(R.id.btnUpdate)
        etFirstName = findViewById(R.id.etName);
        etUserRole = findViewById(R.id.etUserRole);
        etuniteId = findViewById(R.id.etUniqId);
        etDistrict = findViewById(R.id.etDistrict);
        etState = findViewById(R.id.etState);
        etMobileNumber = findViewById(R.id.etMobileNumber);
        etGender = findViewById(R.id.etGender);
        etAccountStatus = findViewById(R.id.etKycStatus)
        etEmail = findViewById(R.id.etUserEmail)
        etFatherName = findViewById(R.id.etFatherName)
        tv_uniqe_id = findViewById(R.id.tv_uniqe_id)
        ivProfile = findViewById(R.id.iv_change_profile)
        ivBack = findViewById(R.id.iv_back);

        ivAdd.setOnClickListener {
            //   startActivity(Intent(this, AddAddressActivity::class.java))
        }
        tvTitile.setText("My Profile")

//


        getUserProfileDetils()
        btnUpdateProfile.setOnClickListener {
            //  editDetails();
            uploadProfileimage()
            //getAddressList()
        }

        ivProfile.setOnClickListener {
//            imagePicker = FileImagePicker(this@ProfileDetails, etivProfile)
//            imagePicker!!.selectImage()
            CropImage.activity(imageUri)
                .start(this);
        }
        ivBack.setOnClickListener {
            onBackPressed()
        }
        tvUpdateProfileDetails.setOnClickListener {
            startActivity(Intent(this,EditProfileDetails::class.java))
           // uploadProfile(dobof);

        }

    }

    private fun uploadProfile(dob: String) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.updateinformations)
        dialog.window!!.setLayout(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT
        )
        dialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window!!.setGravity(Gravity.CENTER)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        dialog.show()
        // having the list of courses


        val retryTv = dialog.findViewById<TextView>(R.id.retryTv)
        val spGender = dialog.findViewById<Spinner>(R.id.spgender)
        val cancelTv = dialog.findViewById<TextView>(R.id.cancelTv)
        val tvDob = dialog.findViewById<TextView>(R.id.tv_dob_nominee)

        tvDob.setText("" + dob)
        tvDob.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this, date,
                myCalendar[1], myCalendar[2], myCalendar[5]
            )
            datePickerDialog.datePicker.maxDate = Date().time
            val c = Calendar.getInstance()
            c[1920, 0] = 1 //Year,Mounth -1,Day

            datePickerDialog.datePicker.minDate = c.timeInMillis
            datePickerDialog.show()
        }
        selectDate(tvDob)
        val aa: ArrayAdapter<*> = ArrayAdapter<Any?>(this, R.layout.spinner_list, gender)
        aa.setDropDownViewResource(R.layout.spinner_list)

        spGender.setAdapter(aa)

        retryTv.setOnClickListener {
            //    editDetails();
            val text: String = spGender.getSelectedItem().toString()

            selecte_gender(text)
            dialog.dismiss()
            editDetails(tvDob);
            //uploadProfileimage()//checkConnection()
            //  finish()
        }

        cancelTv.setOnClickListener {
            dialog.dismiss()
            //finish()
        }
    }


    fun getUserProfileDetils() {

        try {
            Utitlity.hideKeyboard(this)
            this.progressDialog!!.show()
            val jsonObject = JsonObject()

            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).myProfileDetails(jsonObject)
                .enqueue(object : Callback<MyData> {
                    override fun onResponse(
                        call: Call<MyData>,
                        response: Response<MyData>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.isStatus == true) {

                            etFirstName.setText("" + response.body()!!.user!!.name)
                            etDob.setText("" + response.body()!!.user!!.dob)
                            //chaand baaliyan
                            etuniteId.setText("" + response.body()!!.user!!.unique_id)
                            etMobileNumber.setText("" + response.body()!!.user!!.mobile)
                            etAccountStatus.setText("" + response.body()!!.user!!.kyc_status)
                            etEmail.setText("" + response.body()!!.user!!.email_id)
                            etGender.setText("" + response.body()!!.user!!.gender)
                            etFatherName.setText("" + response.body()!!.user!!.fathername)
                            etAadharNumber.setText("" + response.body()!!.user!!.aadhaar_no)
                            etPanNumber.setText("" + response.body()!!.user!!.pan_no)
                            etDistrict.setText("" + response.body()!!.user!!.district)
                            etFullAddress.setText("" + response.body()!!.user!!.address)
                            etState.setText("" + response.body()!!.user!!.state)
                            etUserRole.setText("" + response.body()!!.user!!.user_role)
                            etStatus.setText("" + response.body()!!.user!!.pin_code)
                            etPinCode.setText("" + response.body()!!.user!!.pin_code)
                            dobof = response!!.body()!!.user!!.dob
                            tv_uniqe_id.setText(""+response!!.body()!!.user!!.unique_id)
                            if(response.body()!!.isEdit_allow== true){
                                tvUpdateProfileDetails.visibility= View.VISIBLE;

                            }else{
                                tvUpdateProfileDetails.visibility= View.GONE;

                            }


                        } else {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@ProfileDetails
                            )
                        }
                    }

                    override fun onFailure(call: Call<MyData>, t: Throwable) {
                        progressDialog!!.dismiss()
                    }
                })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            this.progressDialog!!.dismiss()
            return
        }
    }


    fun editDetails(tvDob: TextView) {
        try {
            Utitlity.hideKeyboard(this)
            this.progressDialog!!.show()
            val jsonObject = JsonObject()
            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            jsonObject.addProperty("gender", get_gender)
            jsonObject.addProperty("dob", tvDob.getText().toString().trim { it <= ' ' })
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress())
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).editDetails(jsonObject)
                .enqueue(object : Callback<MyData> {
                    override fun onResponse(
                        call: Call<MyData>,
                        response: Response<MyData>
                    ) {
                        progressDialog!!.dismiss()
                        if (response.body()!!.isStatus == true) {
                            Utitlity.getInstance()
                                .showSnackBar(response!!.body()!!.statusDesc, this@ProfileDetails)
                            getUserProfileDetils();


                        } else {
                            Utitlity.getInstance().showSnackBar(
                                response.body()!!.statusDesc,
                                this@ProfileDetails
                            )
                        }
                    }

                    override fun onFailure(call: Call<MyData>, t: Throwable) {
                        progressDialog!!.dismiss()
                    }
                })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            this.progressDialog!!.dismiss()
            return
        }
    }


    override fun onOptionsItemSelected(menuItem: MenuItem): Boolean {
        if (menuItem.itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem)
        }

        return true
    }


    @RequiresApi(Build.VERSION_CODES.M)
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == CropImage.PICK_IMAGE_CHOOSER_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            val imageUri = CropImage.getPickImageResultUri(this, data)
            if (CropImage.isReadExternalStoragePermissionsRequired(this, imageUri)) {
                // mCropImageUri = imageUri
                requestPermissions(
                    listOf(Manifest.permission.READ_EXTERNAL_STORAGE).toTypedArray(),
                    0
                )
            } else {
                startCropActivity(imageUri)
            }
        }

        if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE) {
            val result = CropImage.getActivityResult(data)
            if (resultCode == Activity.RESULT_OK) {
                val bitmap: Bitmap?
                imageUri = result.originalUri
                val resultUri = result.uri
                try {
                    if (Build.VERSION.SDK_INT < 28) {
                        bitmap = MediaStore.Images.Media.getBitmap(
                            contentResolver,
                            resultUri
                        )
                        // val value = TransformationUtils.rotateImage(bitmap, 90)
                        etivProfile.setImageBitmap(bitmap)
                        //   bottom_sheet_upload_profile()
                    } else {
                        val source = ImageDecoder.createSource(contentResolver, resultUri)
                        bitmap = ImageDecoder.decodeBitmap(source)
                        bitmap
                        etivProfile.setImageBitmap(bitmap)
                        //bottom_sheet_upload_profile()
                    }
                    filePath = AppPreference.saveImage(this, bitmap!!)
                    expensepic = File(filePath)

                } catch (e: IOException) {
                    e.printStackTrace()
                }
            }
        }
    }

    private fun startCropActivity(imageUri: Uri) {
        CropImage.activity(imageUri).setGuidelines(CropImageView.Guidelines.ON)
            .setMultiTouchEnabled(true)
            .setAspectRatio(10, 10)
            .start(this)
    }

    private fun uploadProfileimage() {
        try {
            this.progressDialog!!.show()

            var images: MultipartBody.Part
            var requestFileWall1: RequestBody

            val session_token = RequestBody.create(
                "text/plain".toMediaTypeOrNull(),
                prefManager!!.getString(Constants.userID)
            )
            val ip_address =
                RequestBody.create("text/plain".toMediaTypeOrNull(), Utitlity.getLocalIpAddress())


            val loginResponseCall: Call<MyProfileResponse>

//            requestFileWall1 =
//                RequestBody.create("multipart/form-data".toMediaTypeOrNull(), File(documentURL))
//            images = MultipartBody.Part.createFormData(
//                "document",
//                File(documentURL).getName(),
//                requestFileWall1
//            )

            val docs_photo = MultipartBody.Part.createFormData(
                "images",
                File(filePath).name,
                RequestBody.create(
                    "multipart/form-data".toMediaTypeOrNull(),
                    File(filePath)
                )
            )


            loginResponseCall = (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).updateProfile(
                session_token,
                ip_address,
                docs_photo
            )



            loginResponseCall.enqueue(object : Callback<MyProfileResponse?> {
                override fun onResponse(
                    call: Call<MyProfileResponse?>,
                    response: Response<MyProfileResponse?>
                ) {
                    progressDialog!!.dismiss()
                    if (!(response.body() as MyProfileResponse?)!!.status!!) {
                        Utitlity.getInstance().showSnackBar(
                            (response.body() as MyProfileResponse?)!!.statusDesc,
                            this@ProfileDetails
                        )
                        //  finish();
                        getUserProfileDetils()

                    } else {
                        Utitlity.getInstance().showSnackBar(
                            (response.body() as MyProfileResponse?)!!.statusDesc,
                            this@ProfileDetails
                        )

                        prefManager!!.set_notifications(
                            response.body()!!.photo_url,

                            )


                        // finish()
                    }
                }

                override fun onFailure(call: Call<MyProfileResponse?>, t: Throwable) {
                    progressDialog!!.dismiss()
                }
            })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            return
        }
    }

    private fun selectDate(tvDob: TextView) {
        date = DatePickerDialog.OnDateSetListener { view, year, monthOfYear, dayOfMonth ->
            myCalendar[1] = year
            myCalendar[2] = monthOfYear
            myCalendar[5] = dayOfMonth
            val instance = Utitlity.getInstance()
            val sb = StringBuilder()
            sb.append(dayOfMonth.toString())
            sb.append("-")
            sb.append((monthOfYear + 1).toString())
            sb.append("-")
            sb.append(year)
            val fromDate = instance.updateLabel(sb.toString())
            ndob = fromDate
            tvDob.setText("" + fromDate)
        }
    }

    //    String[] gender = {"Select Gender", "Male", "Female", "Other"};
    private fun selecte_gender(Gender: String) {
        when (Gender) {
            "Male" -> get_gender = "M"
            "Female" -> get_gender = "F"
            "Other" -> get_gender = "O"
            else -> Utitlity.getInstance().showSnackBar(
                "Please Selcted the gender",
                this
            )
        }
    }
}