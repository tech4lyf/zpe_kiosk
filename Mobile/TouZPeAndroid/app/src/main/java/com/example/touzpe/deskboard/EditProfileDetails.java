package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterInstractionss;
import com.example.touzpe.adapter.AdapterInstruction;
import com.example.touzpe.adapter.AdapterWalletInstractions;
import com.example.touzpe.authScreen.LoginScreen;
import com.example.touzpe.authScreen.SplashScreen;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.AddressResponseModel;
import com.example.touzpe.web_service.model.MyData;
import com.example.touzpe.web_service.model.PersnalDetailsReposenModel;
import com.example.touzpe.web_service.model.ProfileDetails;
import com.example.touzpe.web_service.model.UserId_Varify_responseModel;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.AddFundTransactionsResponseModel;
import com.smartpay.web_service.model.KycResponseModel;

import java.util.ArrayList;
import java.util.Calendar;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditProfileDetails extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    public ProgressDialog progressDialog;
    public PrefManager prefManager;
    private EditText etAddress,  etPIN;
    String dob;
    private AppCompatButton btnAddAddress;
    private Spinner spState;
    private Spinner spDirst;
    //for the state list
    private int statePositions = 0;
    private int statesDirstPostions = 0;
    private int tahsilePostions = 0;

    private boolean isSetDefult = false;
    String selectedGender="";
    String[] genderOptions = {"Select Gender", "Male", "Female","Other" };

    //define the back button
    private ImageView ivback;
    private TextView tvTitile;
    private EditText etFirstName,etLastName,etEmailAddres,etAadharNumber,etPanCardNumber,etFathername;
    ArrayList<String> state;
    ArrayList<String> stateId;
    ArrayList<String> tahsile;

    ArrayList<String> tahsileId;
    //for the dirst
    ArrayList<String> dirst;
    ArrayList<String> dirstID;
    private String address,firstName, lastName, fatherName,aadharNumber, panNumber,emailAddress;
    private String pinCode;
    private Spinner spgender;

    //define the tahsile
    private Spinner spTahsile;
    private CheckBox isSetDefultAddress;
    private String selectedStateId, selectedDirstId, selectedTahsile;
    private LinearLayout tv_dob;
    private TextView dateForm;


    private RecyclerView recyclerViewInstractions;
    String gender;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile_details);
        init();
    }

    private void init() {
        prefManager = new PrefManager(this);
        state = new ArrayList<String>();
        spgender= findViewById(R.id.spgender);
        tahsile = new ArrayList<String>();
        tahsileId = new ArrayList<String>();
        stateId = new ArrayList<String>();
        dirst = new ArrayList<String>();
        dirstID = new ArrayList<String>();
        isSetDefultAddress = findViewById(R.id.checkbox);
        recyclerViewInstractions = findViewById(R.id.recyclerviewInstractions);
        ivback = findViewById(R.id.iv_back);
        tvTitile = findViewById(R.id.tv_titile);
        etFirstName=findViewById(R.id.etFirstName);
        etLastName=findViewById(R.id.etLastName);
        etLastName=findViewById(R.id.etLastName);
        etFathername=findViewById(R.id.etFathername);
        etEmailAddres=findViewById(R.id.etEmailAddres);
        etAadharNumber=findViewById(R.id.etAadharNumber);
        etPanCardNumber=findViewById(R.id.etPanCardNumber);

        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        etAddress = findViewById(R.id.etAddress);
        spDirst = findViewById(R.id.spDirst);
        spState = findViewById(R.id.spinner);
        etPIN = findViewById(R.id.etPincode);
        btnAddAddress = findViewById(R.id.btnAddAddress);
        tv_dob = findViewById(R.id.tv_dob);
        dateForm = findViewById(R.id.dateForm);
        spTahsile = findViewById(R.id.spinnterTahsile);
        ivback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        getUserDetails();

        tvTitile.setText("Edit Profile");

        btnAddAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                vlidations();
            }
        });


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, genderOptions);

        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Apply the adapter to the spinner
        spgender.setAdapter(adapter);

        // Set an item selected listener for the spinner
        spgender.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // Display a toast with the selected gender
                 selectedGender = (String) parentView.getItemAtPosition(position);
                if (!selectedGender.equals("Select Gender")) {

                    selectedGender = selectedGender;

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // Do nothing here
            }
        });
        tv_dob.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showDatePickerDialog();
                    }
                }
        );

        getStateList();


    }


    private void vlidations() {

        Utitlity.hideKeyboard(this);

        address = etAddress.getText().toString();
        pinCode = etPIN.getText().toString();
        firstName=etFirstName.getText().toString();
        lastName = etLastName.getText().toString();
        fatherName =etFathername.getText().toString();
        emailAddress = etEmailAddres.getText().toString();
        aadharNumber = etAadharNumber.getText().toString();
        panNumber =etPanCardNumber.getText().toString();






        if (firstName.length()<=0){
            Utitlity.getInstance().showSnackBar("Please Enter First Name", this);
        }else if(lastName.length()<=0){
            Utitlity.getInstance().showSnackBar("Please Enter Last Name", this);

        }else if(emailAddress.length()<=0){
            Utitlity.getInstance().showSnackBar("Please Enter Email Address", this);

        }else if(aadharNumber.length()<=0){
            Utitlity.getInstance().showSnackBar("Please Enter Aadhar Nuumber", this);

        }else if(panNumber.length()<=0){
            Utitlity.getInstance().showSnackBar("Please Enter Pan Number", this);

        } else if(aadharNumber.length()<=11){
            Utitlity.getInstance().showSnackBar("Please Enter Valid Aadhar Number", this);

        }else if(panNumber.length()<=9){
            Utitlity.getInstance().showSnackBar("Please Enter Valid Pan Number", this);

        }else if (statePositions == 0) {
            Utitlity.getInstance().showSnackBar("Please Select State", this);

        } else if (statesDirstPostions == 0) {
            Utitlity.getInstance().showSnackBar("Please Select District.", this);

        }  else if (address.length() <= 1) {
            Utitlity.getInstance().showSnackBar("Please Enter Valid Address", this);

        } else if (pinCode.length() <= 4) {
            Utitlity.getInstance().showSnackBar("Please Enter Valid Pincode", this);
        }  else if (dob==null) {
            Utitlity.getInstance().showSnackBar("Please Select DOB", this);
        }else if (selectedGender=="Select Gender"){
            Utitlity.getInstance().showSnackBar("Please Select Gender", this);
        } else {
           // Utitlity.getInstance().showSnackBar("the Selected gender"+selectedGender,this);
            editProfile();
        }

    }

    private void set_state_list() {
        // having the list of courses

        spState.setOnItemSelectedListener(this);
        ArrayAdapter aa = new ArrayAdapter(this, R.layout.spinner_list, state);
        aa.setDropDownViewResource(R.layout.spinner_list);
        spState.setAdapter(aa);
    }

    private void setDirstList() {
        spDirst.setOnItemSelectedListener(this);
        ArrayAdapter aa = new ArrayAdapter(this, R.layout.spinner_list, dirst);
        aa.setDropDownViewResource(R.layout.spinner_list);
        spDirst.setAdapter(aa);
    }

    private void setTahsile() {
        spTahsile.setOnItemSelectedListener(this);
        ArrayAdapter aa = new ArrayAdapter(this, R.layout.spinner_list, tahsile);
        aa.setDropDownViewResource(R.layout.spinner_list);
        spTahsile.setAdapter(aa);
    }



    public void getDistrtList(String stateId) {
        try {
            Utitlity.hideKeyboard(this);
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("state_id", stateId);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).getDistrictList(jsonObject).enqueue(new Callback<AddressResponseModel>() {
                public void onResponse(Call<AddressResponseModel> call, Response<AddressResponseModel> response) {
                    progressDialog.dismiss();


                    dirstID.clear();
                    dirst.clear();
                    tahsile.clear();
                    dirst.add("Select District");
                    if (response.body().isStatus() == true) {
                        for (int i = 0; i < response.body().getDistrict_list().size(); i++) {
                            dirst.add(response.body().getDistrict_list().get(i).getState_name());
                            dirstID.add(response.body().getDistrict_list().get(i).getDistrict_id());
                        }
                        setDirstList();
                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), EditProfileDetails.this);
                    }
                }

                public void onFailure(Call<AddressResponseModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            this.progressDialog.dismiss();
            return;
        }
    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long l) {

        if (parent.getId() == R.id.spinner) {


            if (position == 0) {
                statePositions = 0;

            } else {
                statePositions = 5;
                selectedStateId = stateId.get(position - 1);
                getDistrtList(stateId.get(position - 1));
                spTahsile.setVisibility(View.VISIBLE);
                spDirst.setVisibility(View.VISIBLE);

            }


        } else if (parent.getId() == R.id.spDirst) {
            if (position == 0) {
                statesDirstPostions = 0;

            } else {
                statesDirstPostions = 5;
//                gettahsile(dirstID.get(position - 1));
                selectedDirstId = dirstID.get(position - 1);

            }

        } else if (parent.getId() == R.id.spinnterTahsile) {


            if (position == 0) {
                tahsilePostions = 0;

            } else {
                tahsilePostions = 5;
                selectedTahsile = tahsileId.get(position - 1);

            }
        }
//
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void getStateList() {
        try {

            Utitlity.hideKeyboard(this);
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).getStateList(jsonObject).enqueue(new Callback<AddressResponseModel>() {
                public void onResponse(Call<AddressResponseModel> call, Response<AddressResponseModel> response) {
                    progressDialog.dismiss();

                    if (response.body().isStatus() == true) {
                        state.clear();
                        dirst.clear();
                        tahsile.clear();
                        state.add("Select State");
                        dirst.add("Select District");
                        tahsile.add("Select Tehsil");
                        for (int i = 0; i < response.body().getState().size(); i++) {
                            state.add(response.body().getState().get(i).getState_name());
                            stateId.add(response.body().getState().get(i).getState_id());
                        }
                        set_state_list();
                        setDirstList();
                        setTahsile();


                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), EditProfileDetails.this);
                    }
                }

                public void onFailure(Call<AddressResponseModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            this.progressDialog.dismiss();
            return;
        }
    }


    public void getUserDetails() {
        try {

            Utitlity.hideKeyboard(this);
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).profileDetails(jsonObject).enqueue(new Callback<PersnalDetailsReposenModel>() {
                public void onResponse(Call<PersnalDetailsReposenModel> call, Response<PersnalDetailsReposenModel> response) {
                    progressDialog.dismiss();

                    if (response.body().getStatus() == true) {

                        recyclerViewInstractions.setLayoutManager(new LinearLayoutManager(EditProfileDetails.this));
                        AdapterInstractionss adapterInstruction = new AdapterInstractionss(EditProfileDetails.this, response.body().getInstruction_list());
                        recyclerViewInstractions.setAdapter(adapterInstruction);

//                        MyData.user_details userDetails = response.body().getInstruction_list();
//
//                        Utitlity.getInstance().showSnackBar("the aojfdjasf"+response.body().getUser_details().getFirst_name(), EditProfileDetails.this);
//                        if (response.body().getUser_details().get(0).getFirst_name())

                        if (response.body().getUser_details().getFirst_name().length() >=1){

                            etFirstName.setText(""+response.body().getUser_details().getFirst_name());
                            etFirstName.setFocusable(false);
                        }
                        if (response.body().getUser_details().getLast_name().length() >=1){

                            etLastName.setText(""+response.body().getUser_details().getLast_name());
                            etLastName.setFocusable(false);
                        }
                        if (response.body().getUser_details().getFather_name().length() <=0 || response.body().getUser_details().getFather_name() ==null){


//
                        }else {
                            etFathername.setText(""+response.body().getUser_details().getFather_name());
                            etFathername.setFocusable(false);
                        }
                        if (response.body().getUser_details().getAadhaar_no().length() >=1){

                            etAadharNumber.setText(""+response.body().getUser_details().getAadhaar_no());
                            etAadharNumber.setFocusable(false);
                        }
                        if (response.body().getUser_details().getAddress().length() >=1){

                            etAddress.setText(""+response.body().getUser_details().getAddress());
                            etAddress.setFocusable(false);
                        }

                        if (response.body().getUser_details().getEmail_id().length() >=1){

                            etEmailAddres.setText(""+response.body().getUser_details().getEmail_id());
                            etEmailAddres.setFocusable(false);
                        }
                        if (response.body().getUser_details().getPan_no().length() >=1){

                            etPanCardNumber.setText(""+response.body().getUser_details().getPan_no());
                            etPanCardNumber.setFocusable(false);
                        }
   if (response.body().getUser_details().getPin_code().length() >=1){

                            etPIN.setText(""+response.body().getUser_details().getPin_code());
                            etPIN.setFocusable(false);
                        }




                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), EditProfileDetails.this);
                    }
                }

                public void onFailure(Call<PersnalDetailsReposenModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            this.progressDialog.dismiss();
            return;
        }
    }

    private void showDatePickerDialog() {
        // Get current date
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Create a DatePickerDialog and set the listener
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                       // Utitlity.getInstance().showSnackBar("the is the data idat adat "+dayOfMonth+"-" + (month + 1) +"-"+year , EditProfileDetails.this);

                        dateForm.setText(""+dayOfMonth+"-" + (month + 1) +"-"+year);
                        dob= dayOfMonth+"-" + (month + 1) +"-"+year;
                    }


                },
                year, month, day);

        datePickerDialog.show();
    }


    public void editProfile() {
        Utitlity.hideKeyboard(this);

        try {
            Utitlity.hideKeyboard(this);
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());

            jsonObject.addProperty("dob", dob);
            if (selectedGender=="Male"){
                jsonObject.addProperty("gender", "M");

            }else if (selectedGender=="Female"){
                jsonObject.addProperty("gender", "F");
            }else {
                jsonObject.addProperty("gender", "O");

            }
            jsonObject.addProperty("pin_code", pinCode);
            jsonObject.addProperty("first_name", firstName);
            jsonObject.addProperty("last_name", lastName);
            jsonObject.addProperty("father_name", fatherName);
            jsonObject.addProperty("email_id", emailAddress);
            jsonObject.addProperty("aadhaar_no", aadharNumber);
            jsonObject.addProperty("pan_no", panNumber);
            jsonObject.addProperty("state", selectedStateId);
            jsonObject.addProperty("district",selectedDirstId);
            jsonObject.addProperty("address", etAddress.getText().toString());

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).editDetails(jsonObject).enqueue(new Callback<MyData>() {
                public void onResponse(Call<MyData> call, Response<MyData> response) {
                    progressDialog.dismiss();

                    if (response.body().isStatus() == true) {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(),EditProfileDetails.this);

                        showMessage(response.body().getStatusDesc());


                    } else {
                      Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(),EditProfileDetails.this);
                    }
                }

                public void onFailure(Call<MyData> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            this.progressDialog.dismiss();
            return;
        }
    }
    private void showMessage(String message){
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.row_rigisterdilogpopup);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.WRAP_CONTENT
            );
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setGravity(Gravity.CENTER);
        }
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView tvMessage = dialog.findViewById(R.id.tvContant);
        TextView tvGotoHome = dialog.findViewById(R.id.btnRegister);
        tvMessage.setText("" + message);

        tvGotoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                // finish();
              onBackPressed();
            }
        });
    }
}
