package com.example.touzpe.recharges;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.My_Recharge_Adapter;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.DialogClickListner;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.BillersResponse;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.mayuronline.web_service.model.PlansResponse;
import com.mayuronline.web_service.model.RechargeResponse;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MobileRechanges extends AppCompatActivity {

    static final int PICK_CONTACT = 12;
    public int ServiceTypeId = 0;
    TextView textview;


    private ArrayList<String> bank_name = null;
    private ArrayList<String> circle_code = null;



    ArrayList<String> arrayList;

    Dialog dialog;
    private TextView tvCoupanCode;
    My_Recharge_Adapter adapterPinsList;
    public String mpin = "";
    private EditText etMPIn;

    private String cNumber;
    public String circleID = "";
    private String circleName = "";
    public EditText edtAmt;
    public EditText     etmEditTextCoupoe;
    public String cuponeCode = "";
    public TextView resetbutton;

    LinearLayoutManager mLayoutManager;
    //defien the array list for the store the model
    public List<BillersResponse.Old_recharge> pinsList = new ArrayList();
    public String operaterList = String.valueOf(new ArrayList());

    //define the old recharge recyclerview
    private RecyclerView recyclerView_old_recharges;
    private TextInputLayout layoutEditTExtcoupne;

    public boolean recharge_status, recharge_mini_kyc;
    private String recharge_message;
    private Spinner spinerBank;

    //define the recharge histery
    private RecyclerView mobile_recharge_recyclerview;

    public EditText edtMobile, etCouponeCode;
    public EditText edt_coupon;
    private TextView fb_submit;
    public ImageView img_bbps;
    public TextInputLayout input_number;
    private String mParam1;
    private String mParam2;
    public String opType = "";
    public String operatorID = "";
    public String operatorName = "";
    private RelativeLayout layoutDropDown;
    private String selectedSircleCode;

    private Boolean get_mini_kyc, get_status;
    //hold the size of list
    int size_of;

    private String message;


    public ProgressDialog progressDialog;
    PrefManager prefManager;
    private RadioGroup rb_recharge;
    public Spinner spinOperator;
    public Spinner sp_Circle;
    private TextView txtBrowsePlan;
    public TextView txtFillFetch;
    public TextView couponRemoveTv;
    public TextView couponTv;
    int fragmentType = 0;

    TextView txtCouponeCodeApplyed;
    public EditText mobileEt;
    public AppCompatEditText mpinEt;

    private ImageView iv_contect;

    //define the toolbar
    private TextView tv_titile;
    private ImageView iv_back;

    //define the no data found
    private RelativeLayout layout_no_data_found;

    //define the all the view
    private LinearLayout layoutCouponeCode;

    private TextView tv_show_data;
    private TextView tvRemoveCouponeCode, txtApplyButton, txtWalletBalance;

    boolean isValidCouponeCodee = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mobile_rechanges);
        bindview();
    }


    private void bindview() {
        arrayList = new ArrayList<>();
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        prefManager = new PrefManager(this);
        spinerBank = findViewById(R.id.spinnerStatus);
        resetbutton = findViewById(R.id.resetbutton);
        txtCouponeCodeApplyed = findViewById(R.id.txtCouponeCodeApplyed);
        layoutCouponeCode=findViewById(R.id.layoutCouponecode);
        layoutDropDown=findViewById(R.id.layoutDropDown);
        tvRemoveCouponeCode = findViewById(R.id.txtremove);
        etmEditTextCoupoe = findViewById(R.id.etmEditTextCoupoe);
        tv_show_data = findViewById(R.id.show_data);
        spinOperator = (Spinner) findViewById(R.id.sp_operator);
        sp_Circle = (Spinner) findViewById(R.id.sp_Circle);
        txtApplyButton = findViewById(R.id.txtApplyButton);
        layoutEditTExtcoupne = findViewById(R.id.layoutEditTExtcoupne);

        // ServiceTypeId = getArguments().getInt(Constants.Frag_Type);
        edtAmt = (EditText) findViewById(R.id.edt_amt);
        tv_titile = (TextView) findViewById(R.id.tv_titile);
        recyclerView_old_recharges = (RecyclerView) findViewById(R.id.recyclerview_old_recharges);
        iv_back = (ImageView) findViewById(R.id.iv_back);
        edtMobile = (EditText) findViewById(R.id.ed_number);
        etMPIn = findViewById(R.id.editMPIN);
        fb_submit = (TextView) findViewById(R.id.fb_submit);
        tvCoupanCode = findViewById(R.id.tvCoupanCode);
        txtBrowsePlan = (TextView) findViewById(R.id.txtBrosePlan);
        iv_contect = (ImageView) findViewById(R.id.iv_contectes);
        input_number = (TextInputLayout) findViewById(R.id.input_number);
//        img_bbps = (ImageView) findViewById(R.id.img_bbps);


        layout_no_data_found = findViewById(R.id.layout_no_data_found);

        mobileEt = findViewById(R.id.mobileEt);
        txtWalletBalance = findViewById(R.id.tvWalletBalance);
        mpinEt = findViewById(R.id.mpinEt);
        bank_name = new ArrayList<>();
        circle_code = new ArrayList<>();

//        bank_name!!.add("Select Bank")



        resetbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utitlity.hideKeyboard(MobileRechanges.this);
//                edt_coupon.setText("");
                etmEditTextCoupoe.setText("");
                isValidCouponeCodee=false;
                etMPIn.setText("");
                edtAmt.setText("");
                mobileEt.setText("");
                edtMobile.setText("");
                layoutCouponeCode.setVisibility(View.GONE);
                txtApplyButton.setVisibility(View.VISIBLE);
                cuponeCode="";
                etmEditTextCoupoe.setEnabled(true);
            }
        });

        txtApplyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //cuponeCode = edt_coupon.getText().toString();
                if (operatorID.length() <= 0 || operatorID.equalsIgnoreCase("0")) {
                    Utitlity.getInstance().showSnackBar("Select Operator", MobileRechanges.this);

                }else if (edtMobile.getText().toString().length() <= 0) {
                    Utitlity.getInstance().showSnackBar("Please Enter Mobile number", MobileRechanges.this);
                } else if (edtAmt.getText().toString().length() <= 1) {
                    Utitlity.getInstance().showSnackBar("Please Enter Amount ", MobileRechanges.this);

                } else if (etmEditTextCoupoe.getText().toString().length()<=1){
                    Utitlity.getInstance().showSnackBar("Please Enter Coupone Code ", MobileRechanges.this);

                }else {
                    checkCouponescode(edtAmt.getText().toString(), etmEditTextCoupoe.getText().toString());

                }

            }
        });

        checkConnection();
        tvRemoveCouponeCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                layoutCouponeCode.setVisibility(View.GONE);
                cuponeCode="";
                layoutEditTExtcoupne.setVisibility(View.VISIBLE);
                txtApplyButton.setVisibility(View.VISIBLE);
                etmEditTextCoupoe.setText("");
                isValidCouponeCodee = false;
                etmEditTextCoupoe.setEnabled(true);
            }
        });

        tvCoupanCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


            }
        });

        tv_titile.setText("Mobile Prepaid");
        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        this.fb_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utitlity.hideKeyboard(MobileRechanges.this);
                if (!Utitlity.getInstance().checkMobile(edtMobile, fragmentType)) {
                    if (fragmentType == 3) {
                        Utitlity.getInstance().showSnackBar("Enter Valid DTH Number", MobileRechanges.this);
                    } else {
                        Utitlity.getInstance().showSnackBar("Enter Valid Mobile Number", MobileRechanges.this);
                    }
                    return;
                }
                if (operatorID.length() <= 0 || operatorID.equalsIgnoreCase("0")) {
                    Utitlity.getInstance().showSnackBar("Select Operator", MobileRechanges.this);
                    return;
                }

                if (!Utitlity.getInstance().checkEmpty(edtAmt)) {
                    Utitlity.getInstance().showSnackBar("Enter Amount", MobileRechanges.this);
                    return;
                }
//


                mpin = etMPIn.getText().toString();
                if (mpin.length() <= 1) {
                    Utitlity.getInstance().showSnackBar("Enter MPIN", MobileRechanges.this);

                } else if (mpin.length() <= 5) {
                    Utitlity.getInstance().showSnackBar("Enter Valid MPIN", MobileRechanges.this);

                } else if (mpin.length() <= 5) {
                    Utitlity.getInstance().showSnackBar("Enter Valid MPIN", MobileRechanges.this);

                } else {
                    RechargeRequest();
                }


            }
        });

        this.txtBrowsePlan.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Utitlity.hideKeyboard(MobileRechanges.this);
                if (operatorID.equalsIgnoreCase("") || operatorID.length() <= 0 || operatorID.equalsIgnoreCase("0")) {
                    Utitlity.getInstance().showSnackBar("Select Operator", MobileRechanges.this);
                } else if (!Utitlity.getInstance().checkMobile(edtMobile, fragmentType)) {
                    if (fragmentType == 3) {
                        Utitlity.getInstance().showSnackBar("Enter Valid DTH Number", MobileRechanges.this);
                    } else {
                        Utitlity.getInstance().showSnackBar("Enter Valid Mobile Number", MobileRechanges.this);
                    }

                }
                else {
                    getBrowsePLanAPI();
                    //  RechargeRequest();
                }
            }
        });

        getBillersAPI();

        iv_contect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MobileRechanges.this.drawableClickListner();

            }
        });
        //MobileRechanges.this.drawableClickListner();

        tv_show_data.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                show_no_data_found(size_of);
            }
        });

    }

    private void set_serarch_able(List<BillersResponse.billers_list> result, ArrayList arrayList) {
        textview = findViewById(R.id.tk);
        textview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Initialize dialog
                dialog = new Dialog(MobileRechanges.this);

                // set custom dialog
                dialog.setContentView(R.layout.dialog_searchable_spinner);

                // set custom height and width
                dialog.getWindow().setLayout(1000, 1000);
                //dialog.getWindow().setwith


                // set transparent background
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // show dialog
                dialog.show();

                // Initialize and assign variable
                EditText editText = dialog.findViewById(R.id.edit_text);
                ListView listView = dialog.findViewById(R.id.list_view);

                // Initialize array adapter
                ArrayAdapter<String> adapter = new ArrayAdapter<>(MobileRechanges.this, android.R.layout.simple_list_item_1, arrayList);

                // set adapter
                listView.setAdapter(adapter);
                editText.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        adapter.getFilter().filter(s);
                    }

                    @Override
                    public void afterTextChanged(Editable s) {

                    }
                });

                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                        int i = 0;
                        int b = 0;
                        textview.setText(adapter.getItem(position));

                        for (i = 0; i < result.size(); i++) {
                            if (adapter.getItem(position).contentEquals(result.get(i).getBiller_name())) {
                                b = i;
                            }
                        }
                        // Utitlity.getInstance().showSnackBar("the biller code ididi "+result.get(b).getBiller_code(),WaterBill.this);
                        //   getBillersParamsAPI(result.get(b).getBiller_code());
                        operatorID = result.get(b).getBiller_code();
                        etmEditTextCoupoe.setText("");
                        isValidCouponeCodee=false;
                        etMPIn.setText("");
                        edtAmt.setText("");
                        mobileEt.setText("");
                        edtMobile.setText("");
                        layoutCouponeCode.setVisibility(View.GONE);
                        txtApplyButton.setVisibility(View.VISIBLE);
                        cuponeCode="";
                        etmEditTextCoupoe.setEnabled(true);

                        dialog.dismiss();
                    }
                });
            }
        });


    }

    public void getBillersAPI() {
        try {
            Utitlity.hideKeyboard(this);
            progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("billers_type", "MOBILE");
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty(
                    "latitude",
                    prefManager.getLatitude()
            );
            jsonObject.addProperty(
                    "longitude",
                    prefManager.getLongitude()
            );
            jsonObject.addProperty("mac_address", prefManager.getMacAddress());
            Call<BillersResponse> loginResponseCall;
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).mobilePrepaidgetBiller(jsonObject);
            loginResponseCall.enqueue(new Callback<BillersResponse>() {
                public void onResponse(Call<BillersResponse> call, Response<BillersResponse> response) {
                    progressDialog.dismiss();
                    //pinsList.clear();
                    if (!((BillersResponse) response.body()).isStatus()) {
                        Utitlity.getInstance().showSnackBar(((BillersResponse) response.body()).getStatusDesc(), MobileRechanges.this);
                    } else {
                        setOperator(((BillersResponse) response.body()));
                        txtWalletBalance.setText("Main Wallet Balance "+getResources().getString(R.string.rs)+" "+response.body().getWallet_balance());
                        txtWalletBalance.setVisibility(View.VISIBLE);
                        bank_name.clear();
                        circle_code.clear();

                        if (response.body().isIs_circle() == true){
                            bank_name.add("Select Circle");
                            circle_code.add("0");
                            for (int i = 0 ; i<response.body().getCircle_list().size();i++){
                                bank_name.add(response.body().getCircle_list().get(i).getCircle_name());
                                circle_code.add(response.body().getCircle_list().get(i).getCircle_code());
                            }
                            getSpinnerValue();
                            layoutDropDown.setVisibility(View.VISIBLE);

                        }else {
                            layoutDropDown.setVisibility(View.GONE);

                        }



                        if (response.body().getOld_recharge() != null) {
                            pinsList.addAll(response.body().getOld_recharge());
                            //Toast.makeText(MobileRechanges.this, "the size of list is " + response.body().getOld_recharge().size(), Toast.LENGTH_SHORT).show();

                            //   size_of = response.body().getOld_recharge().size();
                            setRecyclerView();

                            arrayList.clear();
                            for (int j = 0; j < response.body().getBillers_list().size(); j++) {
                                arrayList.add(response.body().getBillers_list().get(j).getBiller_name());
                            }

                            set_serarch_able(response.body().getBillers_list(), arrayList);

                        }
                    }
                }

                public void onFailure(Call<BillersResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
    }


    public void checkCouponescode(String amount,String cuponesCode) {

        try {
            Utitlity.hideKeyboard(this);
            progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("coupon_code", cuponesCode);
            jsonObject.addProperty("param1", edtMobile.getText().toString().trim());
            jsonObject.addProperty("trans_amount", amount);
            jsonObject.addProperty("billers_type", "MOBILE");
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("biller_code", operatorID);
            jsonObject.addProperty(
                    "latitude",
                    prefManager.getLatitude()
            );
            jsonObject.addProperty(
                    "longitude",
                    prefManager.getLongitude()
            );
            jsonObject.addProperty("mac_address", prefManager.getMacAddress());
            Call<BillersResponse> loginResponseCall;
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).checkPrepidCuponecode(jsonObject);
            loginResponseCall.enqueue(new Callback<BillersResponse>() {
                public void onResponse(Call<BillersResponse> call, Response<BillersResponse> response) {
                    progressDialog.dismiss();
                    if (response.body().isStatus() == true) {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), MobileRechanges.this);
                        txtCouponeCodeApplyed.setText("" + response.body().getStatusDesc());
                        txtCouponeCodeApplyed.setVisibility(View.VISIBLE);
                        layoutCouponeCode.setVisibility(View.VISIBLE);
                        tvRemoveCouponeCode.setVisibility(View.VISIBLE);
                        cuponeCode=cuponesCode;

                        isValidCouponeCodee = true;
                        layoutEditTExtcoupne.setVisibility(View.VISIBLE);
                        txtApplyButton.setVisibility(View.GONE);
                        isValidCouponeCodee=true;

                        etmEditTextCoupoe.setEnabled(false);
                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), MobileRechanges.this);
                        txtCouponeCodeApplyed.setVisibility(View.GONE);
                        tvRemoveCouponeCode.setVisibility(View.GONE);
                        layoutCouponeCode.setVisibility(View.GONE);
                        isValidCouponeCodee = false;
                        layoutEditTExtcoupne.setVisibility(View.VISIBLE);
                        txtApplyButton.setVisibility(View.VISIBLE);
                        isValidCouponeCodee=false;
                        cuponeCode="";
                        etmEditTextCoupoe.setEnabled(true);


                    }

                }

                public void onFailure(Call<BillersResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
    }

    private void  getSpinnerValue(){


        // Create an ArrayAdapter using the string array and a default spinner layout
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, bank_name);

        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Apply the adapter to the spinner
        spinerBank.setAdapter(adapter);

        // Set the item selection listener for the spinner
        spinerBank.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // Display the selected item in the TextView
                if (position == 0){

                    selectedSircleCode="0";
                }else {
                    selectedSircleCode= circle_code.get(position);

                }


                //selectedItem.setText("Selected Item: " + items.get(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // Do nothing here
            }
        });
    }

    public void setOperator(BillersResponse result) {
        try {
            // Create a list to hold operator names
            ArrayList<String> operatorNames = new ArrayList<>();

            // Add the "Select Value" option with biller_code '0'
            operatorNames.add("Select Service Provider");

            // Extract operator names from the result and add them to the list
            for (BillersResponse.billers_list operator : result.getBillers_list()) {
                operatorNames.add(operator.getBiller_name());
            }

            // Create an ArrayAdapter for the Spinner
            ArrayAdapter<String> operatorAdapter = new ArrayAdapter<>(MobileRechanges.this, android.R.layout.simple_spinner_item, operatorNames);

            // Set the adapter for the Spinner
            spinOperator.setAdapter(operatorAdapter);

            // Set the initial selection to "Select Value"
            spinOperator.setSelection(0);

            // Add an OnItemSelectedListener to handle item selection
            spinOperator.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
                    // Handle item selection here
                    if (position > 0) {
                        MobileRechanges mobileFragment = MobileRechanges.this;
                        mobileFragment.operatorID = result.getBillers_list().get(position - 1).getBiller_code();
                        mobileFragment.operatorName = result.getBillers_list().get(position - 1).getBiller_name();
                    } else {
                        // Handle the case when "Select Value" is selected (biller_code '0')
                        MobileRechanges mobileFragment = MobileRechanges.this;
                        mobileFragment.operatorID = "0";
                        mobileFragment.operatorName = "Select Value";
                    }
                }

                public void onNothingSelected(AdapterView<?> adapterView) {
                    // Handle case where nothing is selected
                }
            });

            // Rest of your code...
            // ...

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private int get_default_operator(BillersResponse result) {
        int position = 0;
        for (int j = 0; j < result.getBillers_list().size(); j++) {
            if (result.getBillers_list().get(j).getBiller_code().equals(result.getDefault_biller_code())) {
                position = j;
                return j;
            }

        }
        // Toast.makeText(this, "the position is " + position, Toast.LENGTH_SHORT).show();
        return 0;
    }

    private void getBrowsePLanAPI() {
        try {
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("billers_type", "MOBILE");
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            if (selectedSircleCode.compareToIgnoreCase("0")==0){
                jsonObject.addProperty("circle_code", " ");

            }else {
                jsonObject.addProperty("circle_code", selectedSircleCode);

            }

            jsonObject.addProperty(
                    "latitude",
                    prefManager.getLatitude()
            );
            jsonObject.addProperty(
                    "longitude",
                    prefManager.getLongitude()
            );
            jsonObject.addProperty("mac_address", prefManager.getMacAddress());
            jsonObject.addProperty("biller_code", operatorID);
            jsonObject.addProperty("account_no", edtMobile.getText().toString());
            Call<PlansResponse> loginResponseCall;
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).prepaidgetplan(jsonObject);
            loginResponseCall.enqueue(new Callback<PlansResponse>() {
                public void onResponse(Call<PlansResponse> call, Response<PlansResponse> response) {
                    progressDialog.dismiss();
                    if (!((PlansResponse) response.body()).getStatus()) {
                        //put all the validations here

                        //check mini kyc status

                        Utitlity.getInstance().showSnackBar(((PlansResponse) response.body()).getStatusDesc(), MobileRechanges.this);

                    } else {
                        try {

                            startActivityForResult(new Intent(MobileRechanges.this, BrowsePlanActivity.class).putExtra("data", (PlansResponse) response.body()), 0);
                            // startActivity(new Intent(MobileRechanges.this, My_Plan.class));
                        } catch (Exception e) {
                            e.printStackTrace();

                        }
                        //plan browse open the new browseplan activity ||  call only when all validations true
                        //  startActivityForResult(new Intent(MobileRechanges.this, BrowsePlanActivity.class).putExtra("data", response.body().getPlanData()), 0);
                    }
                }

                public void onFailure(Call<PlansResponse> call, Throwable t) {
                    progressDialog.dismiss();

                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
    }

//    private void getCouponCodeAPI(String couponCode) {
//        try {
//            this.progressDialog.show();
//            JsonObject jsonObject = new JsonObject();
//            jsonObject.addProperty("apptoken", "63R99549163B54B2T422D16209A36A72");
//            jsonObject.addProperty("appid", "");
//            jsonObject.addProperty("user_id", prefManager.getString(Constants.MobileNo));
//            jsonObject.addProperty("billers_type", getBillerType());
//            jsonObject.addProperty("biller_code", operatorID);
//            jsonObject.addProperty("circle_code", circleID);
//            jsonObject.addProperty("amount", edtAmt.getText().toString());
//            jsonObject.addProperty("coupon_code", couponCode);
//            jsonObject.addProperty("ipaddress", Utitlity.getLocalIpAddress());
//            Call<LoginResponse> loginResponseCall;
//            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).prepaidcheckcoupon(jsonObject);
//            loginResponseCall.enqueue(new Callback<LoginResponse>() {
//                public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
//                    progressDialog.dismiss();
//                    if (!((LoginResponse) response.body()).isStatus()) {
//                        Utitlity.getInstance().showSnackBar(((LoginResponse) response.body()).getStatusDesc(), getActivity());
//                    } else {
//                        couponTv.setText(((LoginResponse) response.body()).getStatusDesc());
//                        couponRemoveTv.setText("Remove");
//                    }
//                }
//
//                public void onFailure(Call<LoginResponse> call, Throwable t) {
//                    progressDialog.dismiss();
//                }
//            });
//            return;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return;
//        }
//    }*/

    /* access modifiers changed from: private */
    public void drawableClickListner() {
        try {
            if (ActivityCompat.checkSelfPermission(this, "android.permission.READ_CONTACTS") != 0) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_CONTACTS"}, 0);
            } else {
                callIntentContactBook();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callIntentContactBook() {
        try {
            startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), 12);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint("Range")
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        String contacut;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 0) {
            if (requestCode == 12 && resultCode == -1) {
                try {
                    Cursor c = this.managedQuery(data.getData(), null, null, null, null);
                    if (c.moveToFirst()) {
                        String id = c.getString(c.getColumnIndexOrThrow("_id"));
                        if (c.getString(c.getColumnIndex("has_phone_number")).equalsIgnoreCase("1")) {
                            ContentResolver contentResolver = this.getContentResolver();
                            Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
                            StringBuilder sb = new StringBuilder();
                            sb.append("contact_id = ");
                            sb.append(id);
                            Cursor phones = contentResolver.query(uri, null, sb.toString(), null, null);
                            phones.moveToFirst();
                            String str = "";
                            this.cNumber = phones.getString(phones.getColumnIndex("data1"));
                            if (this.cNumber.startsWith("0")) {
                                contacut = this.cNumber.substring(1).replaceAll(" ", "");
                            } else if (this.cNumber.startsWith("+")) {
                                contacut = this.cNumber.substring(3);
                            } else {
                                contacut = this.cNumber;
                            }
                            contacut = contacut.replace(" ", "");
                            contacut = contacut.replace("-", "");
                            this.edtMobile.setText(contacut);
                        }
                        c.getString(c.getColumnIndex("display_name"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (-1 == resultCode) {
            new Bundle();
            Bundle bundle = data.getExtras();
            if (bundle != null && bundle.containsKey("rechAmt")) {
                this.edtAmt.setText(bundle.getString("rechAmt"));
            }
        }
    }

    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 0) {
            return;
        }
        if (grantResults.length == 1 && grantResults[0] == 0) {
            callIntentContactBook();
        } else {
            Utitlity.getInstance().ShowDialogNoCancable(this, "Alert..!", "Ok", "Please allow permission after choose contact. \n Thank Your...!", new DialogClickListner() {
                public void onDialogClick(boolean isClick) {
                }
            });
        }
    }


    private void RechargeRequest() {
        try {


            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();


            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("mac_address", prefManager.getMacAddress());
            if (selectedSircleCode.compareToIgnoreCase("0")==0){
                jsonObject.addProperty("circle_code", " ");

            }else {
                jsonObject.addProperty("circle_code", selectedSircleCode);

            }
            jsonObject.addProperty(
                    "latitude",
                    prefManager.getLatitude()
            );
            jsonObject.addProperty(
                    "longitude",
                    prefManager.getLongitude()
            );
            jsonObject.addProperty("billers_type", "MOBILE");
            jsonObject.addProperty("account_no", edtMobile.getText().toString().trim());
            jsonObject.addProperty("biller_code", operatorID);
            jsonObject.addProperty("trans_amount", edtAmt.getText().toString());
//            jsonObject.addProperty("cust_mobile", mobileEt.getText().toString());

            if (isValidCouponeCodee == true) {
                jsonObject.addProperty("coupon_code", cuponeCode);

            } else {
                jsonObject.addProperty("coupon_code", "");
            }
            jsonObject.addProperty("mpin", mpin);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).payRechange(jsonObject).enqueue(new Callback<RechargeResponse>() {
                public void onResponse(Call<RechargeResponse> call, Response<RechargeResponse> response) {
                    progressDialog.dismiss();
                    if (!((RechargeResponse) response.body()).getStatus()) {

                        //recharge_status, recharge_mini_kyc;


                        recharge_status = response.body().getStatus();


                        recharge_message = response.body().getStatusDesc();


                        Utitlity.getInstance().showSnackBar(((RechargeResponse) response.body()).getStatusDesc(), MobileRechanges.this);


                    } else {
                        final Dialog dialog = new Dialog(MobileRechanges.this);
                        dialog.setContentView(R.layout.registration_success_dialog);
                        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
                        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                        dialog.getWindow().setGravity(Gravity.CENTER);
                        dialog.setCanceledOnTouchOutside(false);
                        dialog.setCancelable(false);
                        dialog.show();
                        TextView successMessageTv = dialog.findViewById(R.id.successMessageTv);
                        TextView balanceTv = dialog.findViewById(R.id.balanceTv);
                        TextView nextTv = dialog.findViewById(R.id.nextTv);
                        ImageView imageV = dialog.findViewById(R.id.imageV);

                        balanceTv.setVisibility(View.VISIBLE);
                        balanceTv.setText("Transaction ID: " + ((RechargeResponse) response.body()).getTrans_id());

                        successMessageTv.setText(((RechargeResponse) response.body()).getStatusDesc());
                        nextTv.setText("Done");
                        if (((RechargeResponse) response.body()).getResponseStatus().compareToIgnoreCase("SUCCESS") == 0) {
                            imageV.setImageResource(R.drawable.ic_success_24dp);

                        } else if (((RechargeResponse) response.body()).getResponseStatus().compareToIgnoreCase("PENDING") == 0) {
                            imageV.setImageResource(R.drawable.ic_pending_24dp);

                        } else {
                            imageV.setImageResource(R.drawable.ic_cancel);
                        }


                        nextTv.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialog.dismiss();
                                startActivity(new Intent(MobileRechanges.this, MyTransactonsReport.class).putExtra("transId", response.body().getTrans_id()).putExtra("type", "trans"));
                                edtMobile.getText().clear();
                                edtAmt.getText().clear();
                                finish();
                            }
                        });
                    }
                }

                public void onFailure(Call<RechargeResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private int getDefaultCircle(BillersResponse result) {

        for (int i = 0; i < result.getBillers_list().size(); i++) {
            if (result.getBillers_list().get(i).getBiller_code().compareToIgnoreCase(result.getDefault_circle_code()) == 0) {
                return i;
            }
        }
        return 0;
    }

//    private int get_default_operator(BillersResponse result) {
//        int position = 0;
//        for (int j = 0; j < result.getResult().size(); j++) {
//            if (result.getResult().get(j).getBillerCode().equals(result.getDefault_biller_code())) {
//                position = j;
//                return j;
//            }
//
//        }
//        // Toast.makeText(this, "the position is " + position, Toast.LENGTH_SHORT).show();
//        return 0;
//    }
//
//    private void show_pop_up(String message) {
//
//        final Dialog dialog = new Dialog(this);
//        dialog.setContentView(R.layout.mini_kyc_dialog);
//        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
//        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
//        dialog.getWindow().setGravity(Gravity.CENTER);
//        dialog.setCanceledOnTouchOutside(false);
//        dialog.setCancelable(false);
//        dialog.show();
//
//        TextView tv_titile = dialog.findViewById(R.id.tv_titile);
//        TextView tv_message = dialog.findViewById(R.id.tv_message);
//        TextView tv_okay = dialog.findViewById(R.id.tv_okay);
//        TextView tv_cancel = dialog.findViewById(R.id.tv_cancel);
//
//        tv_titile.setText("Alert");
//        tv_message.setText("" + message);
//        tv_okay.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                startActivity(new Intent(MobileRechanges.this, Registractions_Fees.class));
//            }
//        });
//        tv_cancel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                dialog.dismiss();
//            }
//        });
//    }


    //for the show the data to reyclerview
    public void setRecyclerView() {
        mLayoutManager = new LinearLayoutManager(this);
        recyclerView_old_recharges.setLayoutManager(mLayoutManager);
        this.adapterPinsList = new My_Recharge_Adapter(this, pinsList);
        this.recyclerView_old_recharges.setAdapter(this.adapterPinsList);
        //this.adapterPinsList.setListner(requireContext());
    }

    private void show_no_data_found(int size) {

        if (size <= 0) {

            layout_no_data_found.setVisibility(View.GONE);
            recyclerView_old_recharges.setVisibility(View.VISIBLE);

        } else {


            layout_no_data_found.setVisibility(View.GONE);
            recyclerView_old_recharges.setVisibility(View.VISIBLE);

        }

    }


    private void checkConnection() {
        if (Utitlity.CheckNetworkConnection(this)) {
            // check_login();
            //Call_CompanyDetails();
        } else {
            final Dialog dialog = new Dialog(this);
            dialog.setContentView(R.layout.network_not_found);
            dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            dialog.getWindow().setGravity(Gravity.CENTER);
            dialog.setCanceledOnTouchOutside(false);
            dialog.setCancelable(false);
            dialog.show();

            TextView retryTv = dialog.findViewById(R.id.retryTv);
            TextView cancelTv = dialog.findViewById(R.id.cancelTv);

            retryTv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    checkConnection();
                }
            });

            cancelTv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    finish();
                }
            });
        }
    }

    private void checkCouponeCode() {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.rowcheckcoupone);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();


        TextView retryTv = dialog.findViewById(R.id.fb_submit);
        EditText etCouponeCode = dialog.findViewById(R.id.edt_amt);
        TextView tvCancel = dialog.findViewById(R.id.tvCancel);


        tvCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        retryTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cuponeCode = etCouponeCode.getText().toString();
                if (cuponeCode.length() <= 1) {
                    Utitlity.getInstance().showSnackBar("Please Enter Coupone Code ", MobileRechanges.this);
                } else {
                    checkCouponescode(edtAmt.getText().toString(), "");
                    dialog.dismiss();
                }


                // checkConnection();
            }
        });
//
//        cancelTv.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dialog.dismiss();
//                finish();
//            }
//        });
//    }
    }
}