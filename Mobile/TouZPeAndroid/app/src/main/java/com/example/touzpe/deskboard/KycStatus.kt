package com.example.touzpe.deskboard

import android.Manifest
import android.app.Activity
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.AppCompatCheckBox
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.touzpe.R
import com.example.touzpe.adapter.AdapterInstruction
import com.example.touzpe.adapter.AdapterMiniKyc
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.google.android.gms.common.util.CollectionUtils
import com.google.gson.JsonObject
import com.msrpay.utils.AppPreference
import com.smartpay.web_service.model.KycResponseModel
import com.smartpay.web_service.model.kyc_list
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

class KycStatus : AppCompatActivity() {
    var prefManager: PrefManager? = null


    private var expensepic: File? = null

    private var imageUri: Uri? = null

    private var filePath: String = ""
    var adaterMINIKyc: AdapterMiniKyc? = null
    var progressDialog: ProgressDialog? = null
    var state: java.util.ArrayList<String>? = null
    private lateinit var tvTitle: TextView
    private lateinit var ivBack: ImageView
    lateinit var imgFile: File

    private val galleryPermissionCode = 200
    var flag = true
    private lateinit var layoutSubmitDoc: RelativeLayout
    private var bank_name: ArrayList<String>? = null
    private var documentId: ArrayList<String>? = null
    var documentURL = ""
    private lateinit var etDocuemtNumber: EditText
    var docNumber = "";
    var adapterKycInStractions: AdapterInstruction? = null

    private lateinit var recyclerView: RecyclerView
    private var spState: Spinner? = null
    var mLayoutManager: LinearLayoutManager? = null
    var recyclerTransactionHistyr: RecyclerView? = null
    private lateinit var iv_Attechment: ImageView
    private lateinit var btnUploadKYC: Button
    private lateinit var miniKycListrecyclerview: RecyclerView

    private lateinit var checkbox: AppCompatCheckBox

    //define the instractions
    private lateinit var recyclerviewINstractions: RelativeLayout


    var pinsList: ArrayList<kyc_list?> = ArrayList<kyc_list?>()
    private lateinit var relativeviewlayout: RelativeLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kyc_status)
        init()
    }


    private fun init() {
        checkbox = findViewById(R.id.checkbox)
        bank_name = java.util.ArrayList()
        documentId = java.util.ArrayList()
        ivBack = findViewById(R.id.iv_back)
        layoutSubmitDoc = findViewById(R.id.layoutSubmitDoc);

        tvTitle = findViewById(R.id.tv_titile)
        state = java.util.ArrayList()
        spState = findViewById<Spinner>(R.id.spinner)
        recyclerviewINstractions = findViewById(R.id.recyclerviewInstractions)
        iv_Attechment = findViewById(R.id.aadharfrontIv);
        btnUploadKYC = findViewById(R.id.btnChangePassword);
        etDocuemtNumber = findViewById(R.id.etDocumentNumber)
        miniKycListrecyclerview = findViewById(R.id.recyclerviewhistroy)
        prefManager = PrefManager(this)
        recyclerTransactionHistyr = findViewById(R.id.rcycler_transaHist)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)
        tvTitle.setText("Account KYC")
        ivBack.setOnClickListener {
            onBackPressed()
        }

        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.CAMERA
            ),
            galleryPermissionCode
        )




        iv_Attechment.setOnClickListener {
            CropImage.activity(imageUri)
                .start(this);
        }
        getMINIKycStatus()
        btnUploadKYC.setOnClickListener {

            docNumber = etDocuemtNumber.text.toString()
            val selectedValue = spState!!.selectedItemPosition


            if (selectedValue == 0) {
                Utitlity.getInstance().showSnackBar(
                    "Please Select Document type", this
                )
            } else if (docNumber == "") {
                Utitlity.getInstance().showSnackBar("Please Enter Document number ", this)
            } else if (etDocuemtNumber.length() <= 3) {
                Utitlity.getInstance().showSnackBar("Please Enter Valid Document number ", this)
            } else if (false) {
                Utitlity.hideKeyboard(this)
                Utitlity.getInstance().showSnackBar("Please Select Document Proof ", this)
            } else if (!checkbox.isChecked) {
                Utitlity.getInstance().showSnackBar("Please Agree to Upload Document", this)
            } else {
                //Utitlity.getInstance().showSnackBar("the selected value is  "+selectedValue, this)
                uploadProfileimage(documentId!![selectedValue]);

            }
        }
    }


    fun getMINIKycStatus() {
        try {
            Utitlity.hideKeyboard(this)
            this.progressDialog!!.show()
            val jsonObject = JsonObject()

            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).miniKyc(jsonObject)
                .enqueue(object : Callback<KycResponseModel> {
                    override fun onResponse(
                        call: Call<KycResponseModel>,
                        response: Response<KycResponseModel>
                    ) {
                        progressDialog!!.dismiss()

                        if (response.body()!!.status == true) {
                            state?.add("Select State");
                            bank_name!!.clear();
                            documentId!!.clear();
                            pinsList.clear()

                            //setRecyclerView();
                            recyclerTransactionHistyr!!.setLayoutManager(LinearLayoutManager(this@KycStatus))
                            val adapterInstruction = AdapterInstruction(
                                this@KycStatus,
                                response.body()!!.instructions_list
                            )
                            recyclerTransactionHistyr!!.setAdapter(adapterInstruction)

                            //  pinsList.clear();
                            if (response.body()!!.status == true) {


                                response.body()!!.kyc_list?.let { pinsList.addAll(it) }


                                setRecyclerView()

                                //setRecyclerView()
//


                            } else if (response.body()!!.mybank_list != null) {
//                                pinsList.addAll(response.body()!!.mybank_list)
//                                setRecyclerView()
                                // setRecyclerView()
                            }




                            bank_name!!.add("Select Document")
                            if (response!!.body()!!.document_list?.size!! <= 0) {
                                layoutSubmitDoc.visibility = View.GONE

                            } else {

                                layoutSubmitDoc.visibility = View.VISIBLE
                                documentId!!.add("k")
                                for (i in 0 until response!!.body()!!.document_list?.size!!) {
                                    response!!.body()!!.document_list?.get(i)?.document_value?.let {
                                        bank_name!!.add(
                                            it
                                        )
                                    }
                                    response!!.body()!!.document_list?.get(i)?.document_id?.let {
                                        documentId!!.add(
                                            it
                                        )
                                    }


                                }

                            }

                            // extract the `document_type` values and store them in a new array


//                            if (documentTypes.size<1){
//                                    relativeviewlayout.visibility=View.VISIBLE
//                                    recyclerviewINstractions.visibility=View.GONE
//                                }else{
//                                    relativeviewlayout.visibility=View.GONE
//                                    recyclerviewINstractions.visibility=View.VISIBLE
//
//                                }


                            val adapter = ArrayAdapter(
                                this@KycStatus,
                                android.R.layout.simple_spinner_item,
                                bank_name!!
                            )
                            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                            spState!!.adapter = adapter

                        } else {
                            Utitlity.getInstance()
                                .showSnackBar(response.body()!!.statusDesc, this@KycStatus)
                        }

                    }

                    override fun onFailure(call: Call<KycResponseModel>, t: Throwable) {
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


    @RequiresApi(Build.VERSION_CODES.M)
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == CropImage.PICK_IMAGE_CHOOSER_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            val imageUri = CropImage.getPickImageResultUri(this, data)
            if (CropImage.isReadExternalStoragePermissionsRequired(this, imageUri)) {
                // mCropImageUri = imageUri
                requestPermissions(
                    CollectionUtils.listOf(Manifest.permission.READ_EXTERNAL_STORAGE).toTypedArray(),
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
                        iv_Attechment.setImageBitmap(bitmap)
                        //   bottom_sheet_upload_profile()
                    } else {
                        val source = ImageDecoder.createSource(contentResolver, resultUri)
                        bitmap = ImageDecoder.decodeBitmap(source)
                        bitmap
                        iv_Attechment.setImageBitmap(bitmap)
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

    private fun uploadKycDoc(selectedDocumentId: String) {
        try {
            this.progressDialog!!.show()

            var image: MultipartBody.Part
            var requestFileWall1: RequestBody

            val session_token = RequestBody.create(
                "text/plain".toMediaTypeOrNull(),
                prefManager!!.getString(Constants.userID)
            )
            val document_number = RequestBody.create(
                "text/plain".toMediaTypeOrNull(),
                docNumber


            )
            val ip_address =
                RequestBody.create("text/plain".toMediaTypeOrNull(), Utitlity.getLocalIpAddress())
            val document_id =
                RequestBody.create("text/plain".toMediaTypeOrNull(), selectedDocumentId)


            val loginResponseCall: Call<KycResponseModel>

            requestFileWall1 =
                RequestBody.create("multipart/form-data".toMediaTypeOrNull(), File(documentURL))
//            image = MultipartBody.Part.createFormData(
//                "document",
//                File(documentURL).getName(),
//                requestFileWall1
//            )
            image = MultipartBody.Part.createFormData(
                "images",
                File(filePath).name,
                RequestBody.create(
                    "multipart/form-data".toMediaTypeOrNull(),
                    File(filePath)
                )
            )
            loginResponseCall = (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).uploadMINIKYc(
                session_token,
                ip_address,
                document_id,
                document_number,
                image
            )



            loginResponseCall.enqueue(object : Callback<KycResponseModel?> {
                override fun onResponse(
                    call: Call<KycResponseModel?>,
                    response: Response<KycResponseModel?>
                ) {
                    progressDialog!!.dismiss()
                    if (!(response.body() as KycResponseModel?)!!.status!!) {
                        Utitlity.getInstance().showSnackBar(
                            (response.body() as KycResponseModel?)!!.statusDesc,
                            this@KycStatus
                        )

                    } else {
                        Utitlity.getInstance().showSnackBar(
                            (response.body() as KycResponseModel?)!!.statusDesc,
                            this@KycStatus
                        )
                        getMINIKycStatus()
                        resetData()
                    }
                }

                override fun onFailure(call: Call<KycResponseModel?>, t: Throwable) {
                    progressDialog!!.dismiss()
                }
            })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            return
        }
    }



    private fun uploadProfileimage(selectedDocumentId: String) {
        try {
            this.progressDialog!!.show()

            var image: MultipartBody.Part
            var requestFileWall1: RequestBody

            val session_token = RequestBody.create(
                "text/plain".toMediaTypeOrNull(),
                prefManager!!.getString(Constants.userID)
            )
            val document_number = RequestBody.create(
                "text/plain".toMediaTypeOrNull(),
                docNumber


            )
            val ip_address =
                RequestBody.create("text/plain".toMediaTypeOrNull(), Utitlity.getLocalIpAddress())
            val document_id =
                RequestBody.create("text/plain".toMediaTypeOrNull(), selectedDocumentId)


            val loginResponseCall: Call<KycResponseModel>

            requestFileWall1 =
                RequestBody.create("multipart/form-data".toMediaTypeOrNull(), File(documentURL))
//            image = MultipartBody.Part.createFormData(
//                "document",
//                File(documentURL).getName(),
//                requestFileWall1
//            )
            image = MultipartBody.Part.createFormData(
                "images",
                File(filePath).name,
                RequestBody.create(
                    "multipart/form-data".toMediaTypeOrNull(),
                    File(filePath)
                )
            )
            loginResponseCall = (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).uploadMINIKYc(
                session_token,
                ip_address,
                document_id,
                document_number,
                image
            )

            loginResponseCall.enqueue(object : Callback<KycResponseModel?> {
                override fun onResponse(
                    call: Call<KycResponseModel?>,
                    response: Response<KycResponseModel?>
                ) {
                    progressDialog!!.dismiss()
                    if (!(response.body() as KycResponseModel?)!!.status!!) {
                        Utitlity.getInstance().showSnackBar(
                            (response.body() as KycResponseModel?)!!.statusDesc,
                            this@KycStatus
                        )

                    } else {
                        Utitlity.getInstance().showSnackBar(
                            (response.body() as KycResponseModel?)!!.statusDesc,
                            this@KycStatus
                        )
                        getMINIKycStatus()
                        resetData()
                    }
                }

                override fun onFailure(call: Call<KycResponseModel?>, t: Throwable) {
                    progressDialog!!.dismiss()
                }
            })
            return
        } catch (e: Exception) {
            e.printStackTrace()
            return
        }
    }
    fun setRecyclerView() {

        mLayoutManager = LinearLayoutManager(this)
        miniKycListrecyclerview!!.layoutManager = mLayoutManager
        adaterMINIKyc = AdapterMiniKyc(this, pinsList as MutableList<kyc_list>?,this)
        miniKycListrecyclerview!!.adapter = adaterMINIKyc


    }

    fun resetData() {
        etDocuemtNumber.setText("")
        documentURL = ""
        // imgFile= File(imageUri!!.imagePath)


    }
//    fun setRecyclerView() {
//        mLayoutManager = LinearLayoutManager(this)
//        recyclerviewINstractions!!.layoutManager = mLayoutManager
//        adapterPinsList = AdapterMyBankList(this, pinsList)
//        recyclerviewINstractions!!.adapter = adapterPinsList
//    }
}