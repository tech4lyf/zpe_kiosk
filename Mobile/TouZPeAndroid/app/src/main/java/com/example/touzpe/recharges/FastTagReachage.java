package com.example.touzpe.recharges;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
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
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterBillersSpinner;
import com.example.touzpe.adapter.AdapterCirclesSpinner;
import com.example.touzpe.adapter.My_Recharge_Adapter;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.BillersResponse;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.mayuronline.web_service.model.BillerParamsResponse;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FastTagReachage extends AppCompatActivity {
    //define the toolbar
    //define the auto scrioll view in java
    boolean allFieldsValid = true;
    String due_date="";
    private Spinner spinerBank;
    private List<EditText> dynamicEditTextList = new ArrayList<>();
    private NestedScrollView nestedScrollView;
    private TextView tv_titile;
    private ImageView iv_back;
    private LinearLayout cuuponeCodeSuccessLayout;

    private String value1 = "";
    private String value2 = "";
    private String value3 = "";

    private String value4 = "";
    private String value5 = "";
    ArrayList<String> arrayList;
    boolean isvalidCouponeCode = false;
    //defien the old recharges adapter
    //private Adapter_Old_Recharges old_recharges;

    public Spinner sp_Circle;
    private TextInputLayout layoutMPIN;
    TextView textview;
    TextView txtCouponeCodeApplyed;

    boolean isValidCouponeCodee = false;
    String retrunTransactionsId;
    String returnFatchId;
    String retrunBillId;

    boolean billFatch = false;
    boolean isbillFatchAble= false;

    LinearLayoutManager mLayoutManager;
    //defien the array list for the store the model
    public List<BillersResponse.Old_recharge> pinsList = new ArrayList();

    public TextInputLayout param1;
    public TextInputLayout param2;
    public TextInputLayout param3;

    public String cuponeCode = "";
    public TextInputLayout param4;

    public TextInputLayout param5;
    public EditText param1Et;
    public String circleID = "";
    private String circleName = "";
    public EditText param2Et;
    public EditText param3Et;
    public EditText param4Et;
    public EditText param5Et;
    public EditText mobileEt;
    public EditText emailEt;
    String dueAmount;
    public RelativeLayout amountRl;
    public CardView billLl;
    public TextView amountTv;
    public TextView dueDateTv;
    public TextView nameTv;
    public ProgressDialog progressDialog;
    public EditText edtAmt;
    private TextView fb_submit;
    private String mpin = "";
    private EditText etMPIN;
    //defien the custmer name
    private TextView tv_custermname;
    private TextView txtBillFetch;
    public String operatorID = "";
    private Spinner spinOperator;
    PrefManager prefManager;

    private ArrayList<String> bank_name = null;
    private ArrayList<String> circle_code = null;
    My_Recharge_Adapter adapterPinsList;
    Dialog dialog;
    private int fragmentType = 0;
    BillerParamsResponse billerParamsResponse;
    String refid_return = "";
    String transid_return = "";
    String returnbillid = "";
    String amount = "0";
    EditText etmEditTextCoupoe;

    String totalAmount="";
    String name = "";
    //defient the due date
    private TextView tv_due_date;
    String biller_name = "";
    String dua_date = "";
    String bill_date = "";
    String refid_id_return = "";
    String fatch_return_id = "";
    String user_name = "";

    String biller_amount = "0";

    //define the all the view
//    private RelativeLayout layoutCouponeCode;
    private RelativeLayout cuponeLayout;

    private TextView tv_show_data;

    private RelativeLayout layoutDropDown;
    private String selectedSircleCode= "";
    private TextView tvRemoveCouponeCode, txtApplyButton;


    public EditText edt_coupon;
    public AppCompatEditText mpinEt;
    public TextView couponRemoveTv;
    public TextView couponTv, txtWalletBalance;
    String bill_fatch_retun = "";

    //defien the old recharges

    private RecyclerView recyclerview_old_recharges;
    private TextView resetbutton;
    private EditText etDueAmount;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fast_tag_reachage);
        bindview();
        bindView();
        getBillersAPI();
        billFetch();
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




    private void bindview() {
        arrayList = new ArrayList<>();
//        layoutCouponeCode=findViewById(R.id.layoutCouponecode);
        cuponeLayout = findViewById(R.id.cuponeLayout);
        tv_titile = findViewById(R.id.tv_titile);
        layoutDropDown=findViewById(R.id.layoutDropDown);
        couponRemoveTv = findViewById(R.id.couponRemoveTv);
        spinerBank = findViewById(R.id.spinnerStatus);
        tvRemoveCouponeCode = findViewById(R.id.txtremove);
        txtWalletBalance=findViewById(R.id.tvWalletBalance);
        etDueAmount=findViewById(R.id.etDueAmount);
        txtApplyButton = findViewById(R.id.txtApplyButton);
        cuuponeCodeSuccessLayout = findViewById(R.id.cuuponeCodeSuccessLayout);
        etmEditTextCoupoe=findViewById(R.id.etmEditTextCoupoe);
        resetbutton = findViewById(R.id.resetbutton);

        bank_name = new ArrayList<>();
        circle_code = new ArrayList<>();
        couponTv = findViewById(R.id.couponTv);
        txtCouponeCodeApplyed = findViewById(R.id.txtCouponeCodeApplyed);
        iv_back = findViewById(R.id.iv_back);
        nestedScrollView = findViewById(R.id.layout_scrillview);
        layoutMPIN = findViewById(R.id.layoutMPIN);
        recyclerview_old_recharges = findViewById(R.id.recyclerview_old_recharges);

//        fb_submit.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Utitlity.getInstance().showSnackBar("the button press ", FastTagReachage.this);
//            }
//        });
        tvRemoveCouponeCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                etmEditTextCoupoe.setEnabled(true);
                isValidCouponeCodee=false;
                txtApplyButton.setVisibility(View.VISIBLE);
                cuponeLayout.setVisibility(View.VISIBLE);
                cuuponeCodeSuccessLayout.setVisibility(View.GONE);
                cuponeCode="";
                etmEditTextCoupoe.setText("");

            }
        });

        tv_titile.setText("Fastag Recharge");
        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        couponTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isValidCouponecode();
            }
        });

        txtApplyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isValidCouponecode();

            }
        });

    }




    private void billFetch() {
        txtBillFetch.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Utitlity.hideKeyboard(FastTagReachage.this);
//
                isBillFatch();

//
            }
        });
    }

    private void bindView() {
        this.spinOperator = (Spinner) findViewById(R.id.sp_operator);
        this.sp_Circle = (Spinner) findViewById(R.id.sp_Circle);
        this.fb_submit = (TextView) findViewById(R.id.fb_submit);
        this.txtBillFetch = (TextView) findViewById(R.id.txtBillFetch);
        this.param1 = (TextInputLayout) findViewById(R.id.param1);
        this.param2 = (TextInputLayout) findViewById(R.id.param2);
        this.param3 = (TextInputLayout) findViewById(R.id.param3);
        this.tv_due_date = (TextView) findViewById(R.id.tv_due_date);
        this.param4 = (TextInputLayout) findViewById(R.id.param4);
        this.param5 = (TextInputLayout) findViewById(R.id.param5);
        this.param1Et = (EditText) findViewById(R.id.param1Et);
        etMPIN = findViewById(R.id.editMPIN);
        this.param2Et = (EditText) findViewById(R.id.param2Et);
        this.tv_custermname = (TextView) findViewById(R.id.custmer_name);
        this.param3Et = (EditText) findViewById(R.id.param3Et);
        this.param4Et = (EditText) findViewById(R.id.param4Et);
        this.param5Et = (EditText) findViewById(R.id.param5Et);
        this.edtAmt = (EditText) findViewById(R.id.edt_amt);
        this.amountRl = findViewById(R.id.amountRl);
        this.billLl = findViewById(R.id.billLl);
        this.amountTv = findViewById(R.id.amountTv);
        this.dueDateTv = findViewById(R.id.dueDateTv);
        this.nameTv = findViewById(R.id.nameTv);
        edt_coupon = findViewById(R.id.edt_coupon);
        couponRemoveTv = findViewById(R.id.couponRemoveTv);
        couponTv = findViewById(R.id.couponTv);
        mobileEt = findViewById(R.id.mobileEt);
        emailEt = findViewById(R.id.emailEt);
        this.mpinEt = findViewById(R.id.mpinEt);

        checkConnection();

//

        prefManager = new PrefManager(FastTagReachage.this);
        progressDialog = new ProgressDialog(FastTagReachage.this);

        couponRemoveTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utitlity.hideKeyboard(FastTagReachage.this);
                if (!TextUtils.isEmpty(couponTv.getText().toString())) {
//                    couponTv.setText("");
                    edt_coupon.setText("");
                    couponRemoveTv.setText("Apply");
                    return;
                }

                if (billerParamsResponse != null && billerParamsResponse.getFetchOption()) {
                    if (TextUtils.isEmpty(amount)) {
                        Utitlity.getInstance().showSnackBar("Please fetch bill for amount", FastTagReachage.this);
                        return;
                    }
                } else {
                    if (TextUtils.isEmpty(edtAmt.getText().toString())) {
                        Utitlity.getInstance().showSnackBar("Enter Amount to apply Coupon code", FastTagReachage.this);
                        return;
                    } else {
                        amount = edtAmt.getText().toString().trim();
                    }
                }


                if (TextUtils.isEmpty(edt_coupon.getText().toString())) {
                    Utitlity.getInstance().showSnackBar("Enter Coupon Code", FastTagReachage.this);
                } else {
                    //   getCouponCodeAPI(edt_coupon.getText().toString());
                }
            }
        });
    }

    public void setOperator(BillersResponse result) {
        try {

//

            this.sp_Circle.setAdapter(new AdapterCirclesSpinner(FastTagReachage.this, R.layout.layout_spinner_dialog, (ArrayList) result.getBillers_list(), this.sp_Circle));
            this.sp_Circle.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
                    FastTagReachage mobileFragment = FastTagReachage.this;
                    mobileFragment.circleID = result.getBillers_list().get(position).getBiller_code();
                    mobileFragment.circleName = result.getBillers_list().get(position).getBiller_name();
                }

                public void onNothingSelected(AdapterView<?> adapterView) {
                }
            });
            sp_Circle.setSelection(getDefaultCircle(result));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setOperators(List<BillersResponse.billers_list> result) {

        this.spinOperator.setAdapter(new AdapterBillersSpinner(FastTagReachage.this, R.layout.layout_spinner_dialog, (ArrayList) result, this.spinOperator));
        this.spinOperator.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
                FastTagReachage elecrictyFragment = FastTagReachage.this;
                elecrictyFragment.operatorID = result.get(position).getBiller_code();
                // getBillersParamsAPI(operatorID);

                refid_return = "";

                returnbillid = "";
                amount = "";
                name = "";
                param1Et.setText("");
                param2Et.setText("");
                param3Et.setText("");
                param4Et.setText("");
                param5Et.setText("");

                billLl.setVisibility(View.GONE);

                amountTv.setText("Due Amount: +:  " + getString(R.string.rs) + amount);
                dueAmount = amount;
                nameTv.setText("Service Provider : " + biller_name);
                tv_custermname.setText("Customer Name : " + name);
                couponTv.setVisibility(View.GONE);

                // dueDateTv.setText("Due Date : " + dua_date);
            }


            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
//
    }




    public void getBillersAPI() {
        try {
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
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
            jsonObject.addProperty("billers_type", "FASTAG");
            Call<BillersResponse> loginResponseCall;
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).getBuyer(jsonObject);
            loginResponseCall.enqueue(new Callback<BillersResponse>() {
                public void onResponse(Call<BillersResponse> call, Response<BillersResponse> response) {
                    progressDialog.dismiss();
                    if (!((BillersResponse) response.body()).isStatus()) {
                        Utitlity.getInstance().showSnackBar(((BillersResponse) response.body()).getStatusDesc(), FastTagReachage.this, fb_submit);
                    } else {
                        setOperators(((BillersResponse) response.body()).getBillers_list());

                        txtWalletBalance.setText("Main Wallet Balance "+getResources().getString(R.string.rs)+" "+response.body().getWallet_balance());
                        txtWalletBalance.setVisibility(View.VISIBLE);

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


                        arrayList.clear();
                        for (int j = 0; j < response.body().getBillers_list().size(); j++) {
                            arrayList.add(response.body().getBillers_list().get(j).getBiller_name());
                        }
                        set_serarch_able(response.body().getBillers_list(), arrayList);
                        setOperator(((BillersResponse) response.body()));

                        pinsList.clear();
                        if (response.body().getOld_recharge() != null) {
                            pinsList.addAll(response.body().getOld_recharge());

                            setRecyclerView();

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

    public void fatchBill() {
        try {
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("mac_address", prefManager.getMacAddress());
            jsonObject.addProperty("billers_type", "FASTAG");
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
            jsonObject.addProperty("param1", value1);
            jsonObject.addProperty("biller_code", operatorID);
            jsonObject.addProperty("param2", value2);
            jsonObject.addProperty("param3", value3);
            jsonObject.addProperty("param4", value4);
            jsonObject.addProperty("param5", value5);


            Call<BillerParamsResponse> loginResponseCall;
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).billfatch(jsonObject);
            loginResponseCall.enqueue(new Callback<BillerParamsResponse>() {
                public void onResponse(Call<BillerParamsResponse> call, Response<BillerParamsResponse> response) {
                    progressDialog.dismiss();
                    if (!((BillerParamsResponse) response.body()).getStatus()) {

                        Utitlity.getInstance().showSnackBar(((BillerParamsResponse) response.body()).getStatusDesc(), FastTagReachage.this, fb_submit);
                        billFatch=false;

                    } else {
                        BillerParamsResponse billerParamsResponse = (BillerParamsResponse) response.body();
                        refid_return = billerParamsResponse.getRefid_return();
                        transid_return = billerParamsResponse.getTransid_return();
                        returnbillid = billerParamsResponse.getReturn_billid();
                        txtBillFetch.setVisibility(View.GONE);
                        billFatch=true;

                        amount = billerParamsResponse.getAmount();
                        name = billerParamsResponse.getName();
                        //Toast.makeText(WaterBill.this, "name is"+billerParamsResponse.getName(), Toast.LENGTH_SHORT).show();
                        tv_custermname.setText("Customer Name : " + name);
                        couponTv.setVisibility(View.GONE);


                        biller_name = billerParamsResponse.getBillerName();
                        dua_date = billerParamsResponse.getDuedate();
                        //  dueDateTv.setText("Due Date jkjdfjkdjf: " + dua_date);
                        tv_due_date.setText("Due Date : " + response.body().getDua_date());
                        dua_date = billerParamsResponse.getDuedate();

                        bill_date = billerParamsResponse.getBilldate();


//
                        retrunTransactionsId = response.body().getReturn_transid();
                        returnFatchId = response.body().getReturn_fetchid();
                        retrunBillId = response.body().getReturn_billid();

                        amount = billerParamsResponse.getAmount();
                        totalAmount = response.body().getAmount();


                        billLl.setVisibility(View.VISIBLE);
                        cuponeLayout.setVisibility(View.VISIBLE);
                        resetbutton.setVisibility(View.VISIBLE);
                        etDueAmount.setText(amount);
                        amountTv.setText("Due Amount :");
                        dueAmount = amount;
                        nameTv.setText("Service Provider : " + biller_name);
                        dueDateTv.setText("Bill Date : " + billerParamsResponse.getBilldate());
                        // mobileEt.setEnabled(false);
                        emailEt.setEnabled(false);
                        etMPIN.setVisibility(View.VISIBLE);
                        fb_submit.setVisibility(View.VISIBLE);

                        if (fragmentType == 5) {
                            amountRl.setVisibility(View.VISIBLE);
                            edtAmt.setText(amount);
                        }


                    }
                }

                public void onFailure(Call<BillerParamsResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
    }

    public void payBill(String totalAmount) {
        try {
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("mac_address", prefManager.getMacAddress());
            jsonObject.addProperty(
                    "latitude",
                    prefManager.getLatitude()
            );
            jsonObject.addProperty(
                    "longitude",
                    prefManager.getLongitude()
            );
            if (selectedSircleCode.compareToIgnoreCase("0")==0){
                jsonObject.addProperty("circle_code", " ");

            }else {
                jsonObject.addProperty("circle_code", selectedSircleCode);

            }
            jsonObject.addProperty("billers_type", "FASTAG");
            jsonObject.addProperty("biller_code", operatorID);
            jsonObject.addProperty("param1", value1);
            if (billFatch == true){
                jsonObject.addProperty("name", name);
                jsonObject.addProperty("due_date", dua_date);
                jsonObject.addProperty("bill_date", bill_date);
            }else {
                jsonObject.addProperty("name", "");
                jsonObject.addProperty("due_date", "");
                jsonObject.addProperty("bill_date", "");

            }
            jsonObject.addProperty("param2", value2);
            jsonObject.addProperty("param3", value3);
            jsonObject.addProperty("param4", value4);
            jsonObject.addProperty("param5", value5);
            if (billFatch== true){
                jsonObject.addProperty("trans_amount",  totalAmount);

            }else {
                jsonObject.addProperty("trans_amount",   amount = edtAmt.getText().toString().trim());
            }

            jsonObject.addProperty("mpin", mpin);
            if (isValidCouponeCodee == true) {
                jsonObject.addProperty("coupon_code", cuponeCode);

            } else {
                jsonObject.addProperty("coupon_code", "");
            }

            jsonObject.addProperty("return_transid", retrunTransactionsId);
            jsonObject.addProperty("return_fetchid", returnFatchId);
            jsonObject.addProperty("return_billid", retrunBillId);


            Call<BillerParamsResponse> loginResponseCall = null;
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).payBill(jsonObject);
            loginResponseCall.enqueue(new Callback<BillerParamsResponse>() {
                public void onResponse(Call<BillerParamsResponse> call, Response<BillerParamsResponse> response) {
                    progressDialog.dismiss();
                    if (!((BillerParamsResponse) response.body()).getStatus()) {

                        Utitlity.getInstance().showSnackBar(((BillerParamsResponse) response.body()).getStatusDesc(), FastTagReachage.this, fb_submit);


                    } else {
                        final Dialog dialog = new Dialog(FastTagReachage.this);
                        dialog.setContentView(R.layout.registration_success_dialog);
                        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
                        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                        dialog.getWindow().setGravity(Gravity.CENTER);
                        dialog.setCanceledOnTouchOutside(false);
                        dialog.setCancelable(false);
                        dialog.show();

                        ImageView iv_status = dialog.findViewById(R.id.imageV);
                        TextView successMessageTv = dialog.findViewById(R.id.successMessageTv);
                        TextView balanceTv = dialog.findViewById(R.id.balanceTv);
                        TextView nextTv = dialog.findViewById(R.id.nextTv);

                        balanceTv.setVisibility(View.VISIBLE);

                        balanceTv.setText("Transaction ID: " + ((BillerParamsResponse) response.body()).getTrans_id());

                        successMessageTv.setText(((BillerParamsResponse) response.body()).getStatusDesc());
                        nextTv.setText("Go To Report");

                        String transactins_status = response.body().getTrans_status();


                        if (transactins_status.equals("PENDING")) {
                            iv_status.setImageResource(R.drawable.ic_pending_24dp);
                        } else if (transactins_status.equals("SUCCESS")) {
                            iv_status.setImageResource(R.drawable.ic_success_24dp);
                        } else if (transactins_status.equals("FAILED")) {
                            iv_status.setImageResource(R.drawable.ic_cancel);
                        }

                        nextTv.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialog.dismiss();
                                startActivity(new Intent(FastTagReachage.this, MyTransactonsReport.class).putExtra("transId", response.body().getTrans_id()).putExtra("type", "trans"));
//
                                FastTagReachage.this.finish();
                            }
                        });
                    }
                }

                public void onFailure(Call<BillerParamsResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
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

    private int getDefaultCircle(BillersResponse result) {

        for (int i = 0; i < result.getBillers_list().size(); i++) {
            if (result.getBillers_list().get(i).getBiller_code().compareToIgnoreCase(result.getDefault_circle_code()) == 0) {
                return i;
            }
        }
        return 0;
    }

    //for the show the data to reyclerview
    public void setRecyclerView() {
        mLayoutManager = new LinearLayoutManager(this);
        recyclerview_old_recharges.setLayoutManager(mLayoutManager);
        this.adapterPinsList = new My_Recharge_Adapter(this, pinsList);
        this.recyclerview_old_recharges.setAdapter(this.adapterPinsList);
        //this.adapterPinsList.setListner(requireContext());
    }

    private void set_serarch_able(List<BillersResponse.billers_list> result, ArrayList arrayList) {
        textview = findViewById(R.id.testView);
        textview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Initialize dialog
                dialog = new Dialog(FastTagReachage.this);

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
                ArrayAdapter<String> adapter = new ArrayAdapter<>(FastTagReachage.this, android.R.layout.simple_list_item_1, arrayList);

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
                        nestedScrollView.smoothScrollTo(0, 0);
                        nestedScrollView.scrollTo(0, 0);
                        Utitlity.hideKeyboard(FastTagReachage.this);
                        // Utitlity.getInstance().showSnackBar("the biller code ididi "+result.get(b).getBiller_code(),WaterBill.this);
                        getBillersParamsAPI(result.get(b).getBiller_code());


                        etMPIN.setText("");
                        billLl.setVisibility(View.GONE);
                        editText.setText("");
                        //  getBillersAPI();
                        etmEditTextCoupoe.setText("");
                        cuuponeCodeSuccessLayout.setVisibility(View.GONE);
                        mpinEt.setText("");
                        edtAmt.setText("");
                        mpinEt.setText("");

                        fb_submit.setVisibility(View.VISIBLE);
                        resetbutton.setVisibility(View.VISIBLE);
                        operatorID = result.get(b).getBiller_code();
                        dialog.dismiss();
                    }
                });
            }
        });


    }

    private void checkCouponeCode(String amount) {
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
//        TextView cancelTv = dialog.findViewById(R.id.cancelTv);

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
                mpin = etMPIN.getText().toString();
                if (cuponeCode.length() <= 1) {
                    Utitlity.getInstance().showSnackBar("Please Enter Coupone Code ", FastTagReachage.this);
                } else if (false) {
                    Utitlity.getInstance().showSnackBar("Please Enter MPIN", FastTagReachage.this);


                } else if (false) {
                    Utitlity.getInstance().showSnackBar("Please Enter Amount", FastTagReachage.this);
                    // checkCouponescode();

                } else if (false) {
                    Utitlity.getInstance().showSnackBar("Please Fill All The Filed", FastTagReachage.this);

                } else {
                    //checkCouponescode(amount);
                    dialog.dismiss();
                }



            }
        });


    }

    public void checkCouponescode(String amount) {
        try {
            Utitlity.hideKeyboard(this);
            progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("coupon_code", cuponeCode);
            jsonObject.addProperty("param1", value1);
            jsonObject.addProperty("trans_amount", amount);
            jsonObject.addProperty("billers_type", "FASTAG");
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
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).checkBBPSCouponecode(jsonObject);
            loginResponseCall.enqueue(new Callback<BillersResponse>() {
                public void onResponse(Call<BillersResponse> call, Response<BillersResponse> response) {
                    progressDialog.dismiss();
                    if (response.body().isStatus() == true) {
                        cuponeLayout.setVisibility(View.VISIBLE);
                        txtApplyButton.setVisibility(View.GONE);
                        etmEditTextCoupoe.setVisibility(View.VISIBLE);
                        etmEditTextCoupoe.setEnabled(false);
                        txtApplyButton.setVisibility(View.GONE);



                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), FastTagReachage.this);
                        txtCouponeCodeApplyed.setText("" + response.body().getStatusDesc());


                        txtCouponeCodeApplyed.setVisibility(View.VISIBLE);
                        tvRemoveCouponeCode.setVisibility(View.VISIBLE);
                        cuuponeCodeSuccessLayout.setVisibility(View.VISIBLE);
                        isValidCouponeCodee = true;
                    } else {

                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), FastTagReachage.this);
                        //  txtCouponeCodeApplyed.setVisibility(View.GONE);
                        tvRemoveCouponeCode.setVisibility(View.GONE);
                        etmEditTextCoupoe.setEnabled(true);
                        cuuponeCodeSuccessLayout.setVisibility(View.VISIBLE);
                        isValidCouponeCodee = false;
                        txtApplyButton.setVisibility(View.VISIBLE);
                        txtApplyButton.setVisibility(View.VISIBLE);
                        cuponeLayout.setVisibility(View.VISIBLE );

                        txtCouponeCodeApplyed.setVisibility(View.GONE);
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


    @Override
    protected void onResume() {
        super.onResume();
//        getBillersAPI();
        billFetch();
    }

//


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

    public void getBillersParamsAPI(String biller_code) {
        try {
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("latitude", prefManager.getLatitude());
            jsonObject.addProperty("longitude", prefManager.getLongitude());
            jsonObject.addProperty("mac_address", prefManager.getMacAddress());
            jsonObject.addProperty("biller_code", biller_code);
            jsonObject.addProperty("billers_type", "FASTAG");

            Call<JsonObject> loginResponseCall;
            loginResponseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).getNewbillerParams(jsonObject);
            loginResponseCall.enqueue(new Callback<JsonObject>() {
                public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                    progressDialog.dismiss();
                    if (response.isSuccessful()) {
                        JsonObject responseObject =null;
                        responseObject=response.body();
                        if (responseObject != null) {
                            boolean status = responseObject.get("status").getAsBoolean();
                            boolean fatchOption = responseObject.get("fetch_option").getAsBoolean();
                            String status_desc = responseObject.get("status_desc").getAsString();


                            if (!status) {
                                Utitlity.getInstance().showSnackBar(status_desc, FastTagReachage.this);
                            } else {


                                if (fatchOption== true) {
                                    isbillFatchAble= true;
                                    etmEditTextCoupoe.setEnabled(true);

                                    txtBillFetch.setVisibility(View.VISIBLE);
                                    amountRl.setVisibility(View.GONE);
                                    etMPIN.setVisibility(View.GONE);
                                    cuponeLayout.setVisibility(View.GONE);
                                    edtAmt.setVisibility(View.GONE);
                                    couponTv.setVisibility(View.GONE);
                                    resetbutton.setVisibility(View.VISIBLE);
                                    txtApplyButton.setVisibility(View.VISIBLE);

                                    fb_submit.setVisibility(View.GONE);
                                    billFatch = billFatch;
                                } else {


                                    isbillFatchAble= false;
                                    etmEditTextCoupoe.setEnabled(true);
                                    txtApplyButton.setVisibility(View.VISIBLE);
                                    txtBillFetch.setVisibility(View.GONE);
                                    amountRl.setVisibility(View.VISIBLE);
                                    cuponeLayout.setVisibility(View.VISIBLE);
                                    etMPIN.setVisibility(View.VISIBLE);
                                    couponTv.setVisibility(View.GONE);
                                    billFatch = billFatch;
                                    resetbutton.setVisibility(View.VISIBLE);
                                    etMPIN.setVisibility(View.VISIBLE);
                                    edtAmt.setVisibility(View.VISIBLE);
                                    billLl.setVisibility(View.GONE);
                                    fb_submit.setVisibility(View.VISIBLE);
                                }
                                // Handle successful response
                                // Access other fields using responseObject.get("fieldName").getAs...
                                String param1Name = responseObject.getAsJsonObject("param1").get("name").getAsString();
                                boolean param1IsNumeric = responseObject.getAsJsonObject("param1").get("is_numeric").getAsBoolean();
                                // ... similar for other fields

                                getDynamicForm(String.valueOf(responseObject));


                                // Do what you need with the response data

                            }
                        }
                    } else {
                        // Handle unsuccessful response
                    }
                }

                public void onFailure(Call<JsonObject> call, Throwable t) {
                    progressDialog.dismiss();
                    Utitlity.getInstance().showSnackBar("The value of the fail", FastTagReachage.this);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void payBill(View view) {
        LinearLayout editTextContainer = findViewById(R.id.editTextContainer);
        int childCount = editTextContainer.getChildCount();

        allFieldsValid = true; // Initialize to true before validation

        for (int i = 0; i < childCount; i++) {
            View child = editTextContainer.getChildAt(i);
            if (child instanceof EditText) {
                EditText editText = (EditText) child;
                String fieldValue = editText.getText().toString();

                if (editText.getTag() != null && editText.getTag().equals("mandatory")) {
                    if (TextUtils.isEmpty(fieldValue)) {
                        editText.setError("This field is mandatory");
                        allFieldsValid = false;
                    } else {
                        editText.setError(null);
                    }
                }

                switch (i) {
                    case 0:
                        value1 = fieldValue;
                        break;
                    case 1:
                        value2 = fieldValue;
                        break;
                    case 2:
                        value3 = fieldValue;
                        break;
                    case 3:
                        value4 = fieldValue;
                        break;
                    case 4:
                        value5 = fieldValue;
                        break;
                    default:
                        break;
                }
            }
        }

        if (allFieldsValid) {

            mpin = etMPIN.getText().toString();
            if (billFatch== true){
                amount= etDueAmount.getText().toString();
            }else {
                amount = edtAmt.getText().toString().trim();

            }


            if (TextUtils.isEmpty(amount)) {
                Utitlity.getInstance().showSnackBar("Please Enter Amount", FastTagReachage.this);
            } else  if (TextUtils.isEmpty(mpin)){

                Utitlity.getInstance().showSnackBar("Please Enter MPIN", FastTagReachage.this);

            }else if (mpin.length()<=1){
                Utitlity.getInstance().showSnackBar("Please Enter MPIN", FastTagReachage.this);

            }else if (mpin.length()<=5){
                Utitlity.getInstance().showSnackBar("Please Enter Valid MPIN", FastTagReachage.this);
            } else  if (amount.length()<=0){

                Utitlity.getInstance().showSnackBar("Please Enter Valid Amount", FastTagReachage.this);

            }else {
                payBill(amount);
            }
        } else {
            Utitlity.getInstance().showSnackBar("Please fill in all mandatory fields", FastTagReachage.this);
        }
    }

    private void clearDynamicEditTextFields() {
        LinearLayout editTextContainer = findViewById(R.id.editTextContainer);
        for (EditText editText : dynamicEditTextList) {
            editTextContainer.removeView(editText);
        }
        dynamicEditTextList.clear();
    }
    private void createDynamicEditText(JSONObject param) {
        EditText editText = new EditText(this);
        String paramName = param.optString("name");
        boolean isNumeric = param.optBoolean("is_numeric");
        int maxLength = param.optInt("max_length");
        boolean isMandatory = param.optBoolean("is_mandatory");

        editText.setHint(paramName);


// Set padding in pixels (left, top, right, bottom)
        int paddingInPixels = getResources().getDimensionPixelSize(R.dimen.edittextpadding); // You can define a dimension resource for the padding value
        editText.setPadding(paddingInPixels, paddingInPixels, 0, paddingInPixels);

        dynamicEditTextList.add(editText);

        if (isNumeric) {
            editText.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        }

        if (maxLength > 0) {
            InputFilter[] filters = new InputFilter[1];
            filters[0] = new InputFilter.LengthFilter(maxLength);
            editText.setFilters(filters);
        }

        if (isMandatory) {
            editText.setTag("mandatory");
        }
        resetbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utitlity.hideKeyboard(FastTagReachage.this);
                nestedScrollView.smoothScrollTo(0, 0);
                etMPIN.setText("");

                // Iterate through the list and reset each EditText
                for (EditText editText : dynamicEditTextList) {
                    editText.setText("");
                }

                // Reset other fields and views
                etmEditTextCoupoe.setText("");
                mpinEt.setText("");
                edtAmt.setText("");
                mpinEt.setText("");

                if (isbillFatchAble) {
                    cuponeLayout.setVisibility(View.GONE);
                    mpinEt.setVisibility(View.GONE);
                    fb_submit.setVisibility(View.GONE);
                    etMPIN.setVisibility(View.GONE);
                    txtBillFetch.setVisibility(View.VISIBLE);
                } else {
                    cuponeLayout.setVisibility(View.VISIBLE);
                    fb_submit.setVisibility(View.VISIBLE);
                    etMPIN.setVisibility(View.VISIBLE);
                    txtBillFetch.setVisibility(View.GONE);
                }

                cuuponeCodeSuccessLayout.setVisibility(View.GONE);
                etmEditTextCoupoe.setEnabled(true);
                isValidCouponeCodee = false;
                txtApplyButton.setVisibility(View.VISIBLE);
                billLl.setVisibility(View.GONE);

                cuuponeCodeSuccessLayout.setVisibility(View.GONE);
                cuponeCode = "";
                etmEditTextCoupoe.setText("");
            }
        });




        LinearLayout editTextContainer = findViewById(R.id.editTextContainer);
        editTextContainer.addView(editText);
    }

    public void reloadActivity() {
        Intent intent = getIntent();
        finish(); // Finish the current activity
        startActivity(intent); // Start a new instance of the same activity
    }
    private void getDynamicForm(String jsonStr) {
        clearDynamicEditTextFields();

        try {
            JSONObject jsonObject = new JSONObject(jsonStr);
            int numParams = 5;

            for (int i = 1; i <= numParams; i++) {
                if (jsonObject.optBoolean("is_param" + i)) {
                    JSONObject param = jsonObject.getJSONObject("param" + i);
                    createDynamicEditText(param);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    public void isValidCouponecode() {
        LinearLayout editTextContainer = findViewById(R.id.editTextContainer);
        int childCount = editTextContainer.getChildCount();

        allFieldsValid = true; // Initialize to true before validation

        for (int i = 0; i < childCount; i++) {
            View child = editTextContainer.getChildAt(i);
            if (child instanceof EditText) {
                EditText editText = (EditText) child;
                String fieldValue = editText.getText().toString();

                if (editText.getTag() != null && editText.getTag().equals("mandatory")) {
                    if (TextUtils.isEmpty(fieldValue)) {
                        editText.setError("This field is mandatory");
                        allFieldsValid = false;
                    } else {
                        editText.setError(null);
                    }
                }

                switch (i) {
                    case 0:
                        value1 = fieldValue;
                        break;
                    case 1:
                        value2 = fieldValue;
                        break;
                    case 2:
                        value3 = fieldValue;
                        break;
                    case 3:
                        value4 = fieldValue;
                        break;
                    case 4:
                        value5 = fieldValue;
                        break;
                    default:
                        break;
                }
            }
        }

        if (allFieldsValid) {
            // All fields are valid, proceed with your action
            cuponeCode =etmEditTextCoupoe.getText().toString();


            mpin = etMPIN.getText().toString();
            if (billFatch== true){
                amount= etDueAmount.getText().toString();
            }else {
                amount = edtAmt.getText().toString().trim();

            }


            if (TextUtils.isEmpty(amount)) {
                Utitlity.getInstance().showSnackBar("Please Enter Amount", FastTagReachage.this);
            } else  if (cuponeCode.length() <= 2){
                Utitlity.getInstance().showSnackBar("Please Enter Cupon Code", FastTagReachage.this);

            }else if (amount.length()<=1){
                Utitlity.getInstance().showSnackBar("Please Enter Valid Amount", FastTagReachage.this);


            }else {
                checkCouponescode(amount);

            }
        } else {
            Utitlity.getInstance().showSnackBar("Please fill in all mandatory fields", FastTagReachage.this);
        }

    }



    public void isBillFatch() {
        LinearLayout editTextContainer = findViewById(R.id.editTextContainer);
        int childCount = editTextContainer.getChildCount();

        allFieldsValid = true; // Initialize to true before validation

        for (int i = 0; i < childCount; i++) {
            View child = editTextContainer.getChildAt(i);
            if (child instanceof EditText) {
                EditText editText = (EditText) child;
                String fieldValue = editText.getText().toString();

                if (editText.getTag() != null && editText.getTag().equals("mandatory")) {
                    if (TextUtils.isEmpty(fieldValue)) {
                        editText.setError("This field is mandatory");
                        allFieldsValid = false;
                    } else {
                        editText.setError(null);
                    }
                }

                switch (i) {
                    case 0:
                        value1 = fieldValue;
                        break;
                    case 1:
                        value2 = fieldValue;
                        break;
                    case 2:
                        value3 = fieldValue;
                        break;
                    case 3:
                        value4 = fieldValue;
                        break;
                    case 4:
                        value5 = fieldValue;
                        break;
                    default:
                        break;
                }
            }
        }

        if (allFieldsValid) {
            // All fields are valid, proceed with your action
            // You can use value1, value2, value3, value4, value5 here


            mpin = etMPIN.getText().toString();
            amount = edtAmt.getText().toString().trim();

            if (false) {
                Utitlity.getInstance().showSnackBar("Please Enter MPIN", FastTagReachage.this);
            } else {
                //   checkCouponeCode(amount);
                fatchBill();
            }
        } else {
            Utitlity.getInstance().showSnackBar("Please fill in all mandatory fields", FastTagReachage.this);
        }

    }
}