package com.example.touzpe.deskboard

import android.Manifest
import android.app.Activity
import android.app.ProgressDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import com.example.touzpe.R
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.mayuronline.web_service.model.MyProfileResponse
import com.msrpay.utils.AppPreference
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

class SupportUsChat : AppCompatActivity() {
    var progressDialog: ProgressDialog? = null
    private lateinit var ivBack: ImageView
    private lateinit var tvTitile: TextView
    var prefManager: PrefManager? = null
    private lateinit var etDec: EditText
    private lateinit var etSubject: EditText
    private var expensepic: File? = null
    private var filePath: String = ""
    var docurl: String? = null
    private val cameraPermissionCode = 100
    private val galleryPermissionCode = 200
    private lateinit var iv_bank_passbook: ImageView
    private var imageUri: Uri? = null
    private lateinit var btnSubmit: AppCompatButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_support_us_chat)
        bindview()
    }

    private fun bindview(){
        prefManager = PrefManager(this)
        ivBack = findViewById(R.id.iv_back);
        tvTitile=findViewById(R.id.tv_titile)
        iv_bank_passbook = findViewById(R.id.aadharfrontIv)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)
        etDec=findViewById(R.id.etDec)
        btnSubmit =findViewById(R.id.submitTv)
        etSubject = findViewById(R.id.etSubject)


        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED
        ) {
//

        } else {
                  }

        tvTitile.setText("Raise New Ticket ")
        ivBack.setOnClickListener {
            onBackPressed()
        }


        btnSubmit.setOnClickListener {
            var subject= etSubject.text.toString();
            var dec =etDec.text.toString()

            if (subject == ""){
                Utitlity.getInstance().showSnackBar("Please Enter Subject", this)
            }else if (dec ==""){
                Utitlity.getInstance().showSnackBar("Please Enter Dec", this)
            }else{

                reaiseTicket(subject, dec)

            }

            // reaseTicket(subject, dec)
        }
        iv_bank_passbook.setOnClickListener {

            CropImage.activity(imageUri)
                .start(this);
        }
    }


    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == cameraPermissionCode) {
            if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //captureImageAndupload()
            } else {
                Toast.makeText(
                    this,
                    "Permission Canceled, Now your application cannot access CAMERA.",
                    Toast.LENGTH_LONG
                ).show()
            }
        } else if (requestCode == galleryPermissionCode) {
            if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                val intent = Intent(
                    Intent.ACTION_PICK,
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI
                )
                startActivityForResult(intent, 2)
            } else {
                Toast.makeText(
                    this,
                    "Permission Canceled, Now your application cannot access GALLERY.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }



    @androidx.annotation.RequiresApi(Build.VERSION_CODES.M)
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
                        iv_bank_passbook.setImageBitmap(bitmap)
                        //   bottom_sheet_upload_profile()
                    } else {
                        val source = ImageDecoder.createSource(contentResolver, resultUri)
                        bitmap = ImageDecoder.decodeBitmap(source)
                        bitmap
                        iv_bank_passbook.setImageBitmap(bitmap)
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

    private fun reaiseTicket(subJect:String, decration:String) {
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
            val subject =
                RequestBody.create("text/plain".toMediaTypeOrNull(), subJect)
            val description =
                RequestBody.create("text/plain".toMediaTypeOrNull(), decration)


            val loginResponseCall: Call<MyProfileResponse>

//

            val imgreceipt = MultipartBody.Part.createFormData(
                "imgreceipt",
                File(filePath).name,
                RequestBody.create(
                    "multipart/form-data".toMediaTypeOrNull(),
                    File(filePath)
                )
            )


            loginResponseCall = (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).ticketReasie(
                session_token,
                ip_address,
                subject,
                description,
                imgreceipt
            )



            loginResponseCall.enqueue(object : Callback<MyProfileResponse?> {
                override fun onResponse(
                    call: Call<MyProfileResponse?>,
                    response: Response<MyProfileResponse?>
                ) {
                    progressDialog!!.dismiss()
                    if (response.body()!!.status== true){
                        Utitlity.getInstance().showSnackBar(response.body()!!.statusDesc, this@SupportUsChat)
                        finish()

                    }else{
                        Utitlity.getInstance().showSnackBar(response.body()!!.statusDesc, this@SupportUsChat)
                    }
//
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
}