package com.example.touzpe.deskboard

import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatCheckBox
import androidx.appcompat.widget.ListPopupWindow
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.touzpe.R
import com.example.touzpe.utils.Constants
import com.example.touzpe.utils.DownloadTask
import com.example.touzpe.utils.PrefManager
import com.example.touzpe.utils.Utitlity
import com.example.touzpe.web_service.APIService
import com.example.touzpe.web_service.RetrofitBuilder
import com.google.gson.JsonObject
import com.msrpay.utils.AppPreference
import com.smartpay.web_service.model.KycResponseModel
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

class AddBank :AppCompatActivity(), View.OnClickListener {
    var prefManager: PrefManager? = null
    var progressDialog: ProgressDialog? = null

    //defien the toolbar
    private lateinit var iv_back: ImageView
    private lateinit var tv_titile: TextView
    private lateinit var bank_nameET: EditText
    var listPopupWindow: ListPopupWindow? = null
    private lateinit var layout_data_enter: LinearLayout
    private lateinit var submitTv: AppCompatButton
    private var expensepic: File? = null
    private lateinit var bb: TextView
    private lateinit var tv_setbankname: TextView
    var dialog: Dialog? = null
    private lateinit var tv_message: TextView
    private lateinit var checkbox: AppCompatCheckBox
    private lateinit var et_ifsc_code: EditText

    //store the bank name
    private var bankName: String? = ""
    private lateinit var tv_spinner_value: TextView
    private var imageUri: Uri? = null
    var documentURL = ""
    private var filePath: String = ""
    var docurl: String? = null
    private lateinit var sendTv: TextView
    private var select_bank_IFSCCode: ArrayList<String>? = null
    private lateinit var iv_my_documentes: ImageView
    lateinit var selected_bank_ifsc: String
    var load_app_status: Int = 0
    lateinit var load_transactions_stauts: String

    private lateinit var tv_bank_name: TextView
    private lateinit var tv_ifsc_code: TextView
    private lateinit var tv_account_number: TextView

    lateinit var get_bank_name: String
    var bankProofFilePath: String = ""
    var selectType = 0
    lateinit var pan_number: String
    lateinit var pan_doc: String


    var get_app_status: Int = 0;
    lateinit var get_transactions_status: String

    var CAMERA_PICTURE_REQUEST_CODE = 101
    private val cameraPermissionCode = 100
    private val galleryPermissionCode = 200
    var aadharfrontFilePath: String = ""
    var aadharBackFilePath: String = ""
    private lateinit var layout_data: LinearLayout
    var panCardFilePath: String = ""
    lateinit var ifsc_code: String
    lateinit var account_number: String
    lateinit var confirm_account_number: String
    private lateinit var sp_ParentBank: Spinner
    private var bank_name: ArrayList<String>? = null
    private var bankIfcCode: ArrayList<String>? = null
    private var bank_ifsc_code: ArrayList<String>? = null
    private lateinit var accountET: EditText
    var app_status: Int = 0
    private lateinit var confirm_accountET: EditText
    private lateinit var iv_bank_passbook: ImageView
    private lateinit var tv_banktitle: TextView
    private lateinit var layout_get_data: LinearLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_bank)
        bindview()
    }

    override fun onClick(v: View?) {
        if (v == iv_bank_passbook) {


            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ) == PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                CropImage.activity(imageUri)
                    .start(this);

//                imagePicker = FileImagePicker(this, iv_bank_passbook)
//                imagePicker!!.selectImage()
            } else {
                showSettingsDialog()
            }
        }
        if (v == submitTv) {

            Utitlity.hideKeyboard(this)

            get_validations()
        }
        if (v == sendTv) {
            DownloadTask(
                this,
                docurl,
                this,
                "Download Successfully"
            )

        }
        if (v == bb) {

            // Toast.makeText(this, "the size of bank list is "+bank_name!!.size, Toast.LENGTH_LONG).show()
            selectbank_popup()
        }
        if (v == iv_back) {
            finish()
        }

    }

    private fun showSettingsDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Need Permissions")
        builder.setMessage("This app needs permission to use this feature. You can grant them in app settings.")
        builder.setPositiveButton(
            "GOTO SETTINGS"
        ) { dialog, which ->
            dialog.cancel()
            openSettings()
        }
        builder.setNegativeButton(
            "Cancel"
        ) { dialog, which -> dialog.cancel() }
        builder.show()
    }

    private fun openSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
        val uri = Uri.fromParts("package", packageName, null)
        intent.data = uri
        startActivityForResult(intent, 101)
    }


    private fun selectbank_popup() {
        // Initialize dialog
        dialog = Dialog(this)
        dialog!!.setContentView(R.layout.dialog_searchable_spinner)
        dialog!!.getWindow()!!.setLayout(750, 800)
        dialog!!.getWindow()!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog!!.show()
        val editText: EditText = dialog!!.findViewById<EditText>(R.id.edit_text)
        val listView: ListView = dialog!!.findViewById<ListView>(R.id.list_view)
        var arrayAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            bank_name!!
        )

        listView.adapter = arrayAdapter
        editText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                arrayAdapter.filter.filter(s)
            }

            override fun afterTextChanged(s: Editable) {}
        })

        listView.onItemClickListener =
            AdapterView.OnItemClickListener { parent, view, position, id ->

                bb.setText(arrayAdapter.getItem(position))




                bankName = arrayAdapter.getItem(position).toString()

                et_ifsc_code.setText("" + bankIfcCode?.get(position))
                // getBankIfScode(arrayAdapter.getItem(position).toString())
                dialog!!.dismiss()
            }
    }


    private fun bindview() {
        prefManager = PrefManager(this)
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs)
        //define the all the widgetes
        iv_back = findViewById(R.id.iv_back)
        tv_titile = findViewById(R.id.tv_titile)

        bank_name = java.util.ArrayList()
        bankIfcCode = java.util.ArrayList()
        sp_ParentBank = findViewById(R.id.sp_ParentBank)
        et_ifsc_code = findViewById(R.id.ifsc_code)
        prefManager = PrefManager(this)
        tv_banktitle = findViewById(R.id.tv_banktitle)

        iv_my_documentes = findViewById(R.id.iv_my_documentes)
        accountET = findViewById(R.id.accountET)
        confirm_accountET = findViewById(R.id.confirm_accountET)
        iv_bank_passbook = findViewById(R.id.aadharfrontIv)
        submitTv = findViewById(R.id.submitTv)

        tv_bank_name = findViewById(R.id.tv_setbanke_name)
        layout_get_data = findViewById(R.id.layout_get_data)
        layout_data_enter = findViewById(R.id.layout_data_enter)
        tv_message = findViewById(R.id.tv_message)

        bb = findViewById(R.id.bb)

        checkbox = findViewById(R.id.checkbox)

        tv_bank_name = findViewById(R.id.tv_bank_name)
        tv_ifsc_code = findViewById(R.id.tv_ifsc_code)

        sendTv = findViewById(R.id.sendTv)
        tv_account_number = findViewById(R.id.tv_account_number)


        tv_titile.setText("Upload Bank KYC")
        iv_back.setOnClickListener(this)

        sendTv.setOnClickListener(this)
        bb.setOnClickListener(this)
        tv_bank_name.setOnClickListener(this)
        tv_bank_name.setOnClickListener(this)
        iv_bank_passbook.setOnClickListener(this)
        submitTv.setOnClickListener(this)
        tv_banktitle.setOnClickListener(this)

        ActivityCompat.requestPermissions(
            this,
            arrayOf("android.permission.WRITE_EXTERNAL_STORAGE"),
            1
        )
        ActivityCompat.requestPermissions(
            this,
            arrayOf("android.permission.READ_EXTERNAL_STORAGE"),
            1
        )


        sp_ParentBank.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    //get_bank_name = bank_name!![position]

                }

                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

            }

        getBanksList();

    }

    private fun getBankIfScode(bankName: String) {
        Utitlity.getInstance()
            .showSnackBar("functions is calling  ", this)


        var i = 0
        var b = 0



        i = 0
        while (i < bank_name!!.size) {
            if (bankName == bank_name!![i]) {
                Utitlity.getInstance()
                    .showSnackBar("the bank is found on this locations " + i, this)
            }
        }


        dialog!!.dismiss()
    }

    fun getBanksList() {
        try {
            Utitlity.hideKeyboard(this)
            this.progressDialog!!.show()
            val jsonObject = JsonObject()

            jsonObject.addProperty("session_token", prefManager!!.getString(Constants.userID))
            (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).userBankList(jsonObject)
                .enqueue(object : Callback<KycResponseModel> {
                    override fun onResponse(
                        call: Call<KycResponseModel>,
                        response: Response<KycResponseModel>
                    ) {
                        progressDialog!!.dismiss()

                        if (response.body()!!.status == true) {
                            for (i in 0 until response!!.body()!!.bank_list?.size!!) {
                                bank_name!!.add(response!!.body()!!.bank_list?.get(i)?.bank_name.toString())
                                bankIfcCode!!.add(response!!.body()!!.bank_list?.get(i)?.bank_ifsc.toString())

                            }



                        } else {
                            Utitlity.getInstance()
                                .showSnackBar(response.body()!!.statusDesc, this@AddBank)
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

    private fun get_validations() {
        ifsc_code = et_ifsc_code.text.toString()
        account_number = accountET.text.toString()
        confirm_account_number = confirm_accountET.text.toString()

        if (bankName.isNullOrBlank()) {
            Utitlity.hideKeyboard(this)
            Utitlity.getInstance().showSnackBar("Select the Bank ", this)

        } else if (ifsc_code.isNullOrBlank()) {
            Utitlity.hideKeyboard(this)
            Utitlity.getInstance().showSnackBar("Enter IFSC Code", this)
        } else if (account_number.isNullOrBlank()) {

            Utitlity.hideKeyboard(this)
            Utitlity.getInstance().showSnackBar("Enter Account number ", this)

        } else if (confirm_account_number.isNullOrBlank()) {
            Utitlity.hideKeyboard(this)
            Utitlity.getInstance().showSnackBar("Enter User Name", this)
        } else if (filePath.isNullOrBlank()) {
            Utitlity.hideKeyboard(this)
            Utitlity.getInstance().showSnackBar("Please Select Document Proof ", this)
        } else if (!checkbox.isChecked) {
            Utitlity.getInstance().showSnackBar("Please Agree to Upload Document", this)
        } else {

            //Toast.makeText(this, "The bank Name is " + bankName, Toast.LENGTH_LONG).show()
            //bank_update()
            addBankAccount();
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


    private fun addBankAccount() {
        try {
            this.progressDialog!!.show()

            //   var image: MultipartBody.Part
            var requestFileWall1: RequestBody

            val session_token = RequestBody.create(
                "text/plain".toMediaTypeOrNull(),
                prefManager!!.getString(Constants.userID)
            )
            val ip_address =
                RequestBody.create("text/plain".toMediaTypeOrNull(), Utitlity.getLocalIpAddress())

            val bank_name =
                RequestBody.create("text/plain".toMediaTypeOrNull(), bankName!!)
            val ifsc_code =
                RequestBody.create("text/plain".toMediaTypeOrNull(), ifsc_code)
            val user_name =
                RequestBody.create("text/plain".toMediaTypeOrNull(), confirm_account_number)
            val account_no =
                RequestBody.create("text/plain".toMediaTypeOrNull(), account_number)


            val loginResponseCall: Call<KycResponseModel>

            val image = MultipartBody.Part.createFormData(
                "document",
                File(filePath).name,
                RequestBody.create(
                    "multipart/form-data".toMediaTypeOrNull(),
                    File(filePath)
                )
            )

//            requestFileWall1 =
//                RequestBody.create("multipart/form-data".toMediaTypeOrNull(), File(documentURL))
//            image = MultipartBody.Part.createFormData(
//                "document",
//                File(documentURL).getName(),
//                requestFileWall1
//            )


            loginResponseCall = (RetrofitBuilder.getRetrofitInstance()
                .create(APIService::class.java) as APIService).addBankAccount(
                session_token,
                ip_address,
                bank_name,
                ifsc_code,
                user_name, account_no,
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
                            this@AddBank
                        )

                    } else {
                        Utitlity.getInstance().showSnackBar(
                            (response.body() as KycResponseModel?)!!.statusDesc,
                            this@AddBank
                        )


                        finish()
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
}