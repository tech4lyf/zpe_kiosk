package com.example.touzpe.wallet;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.TransactionsfDetailsReponseModel;
import com.squareup.picasso.Picasso;

import retrofit2.Call;
import retrofit2.Response;

public class AddFundListDetails extends AppCompatActivity {

    PrefManager prefManager;
    ImageView iv_Servicetype;

    ImageView ivBack;
    TextView tvTitile, tvDate;

    LottieAnimationView animationView;
    String transationID;
    String type = "";
    TextView tvServiceProvider, tvAmount    ;
    EditText etTransactionsId, etStatus, etOrderId, etBankRefId, etOperatorId, etAccountNumber, etCharges, etRemark, etAmountInWord, etVerificationDate;
    TextInputLayout lyaoutBankRefId, lyaoutOperatorid, lyaoutAccountNumber, layoutCharges, layoutRemark, lyaoutAmountInWord, layoutVerificationsDate;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_fund_list_details);
        try {

            transationID = getIntent().getStringExtra("transId");
            type = getIntent().getStringExtra("type");
            bindView();
            // setTitleBar("Transaction Details");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void bindView() {
        try {
            prefManager = new PrefManager(this);
            iv_Servicetype= findViewById(R.id.iv_Servicetype);
            tvServiceProvider=findViewById(R.id.tvServiceProvider);
            animationView=findViewById(R.id.animationView3);
            tvAmount= findViewById(R.id.tvAmount);
            etTransactionsId = findViewById(R.id.etTransactionsId);
            etStatus = findViewById(R.id.etStatus);
            etOrderId = findViewById(R.id.etOrderId);
            tvDate = findViewById(R.id.tvDate);
            ivBack=findViewById(R.id.iv_back);
            etBankRefId = findViewById(R.id.etBankRefId);
            lyaoutAmountInWord = findViewById(R.id.lyaoutAmountInWord);
            lyaoutBankRefId = findViewById(R.id.lyaoutBankRefId);
            etOperatorId = findViewById(R.id.etOperatorId);
            layoutRemark = findViewById(R.id.layoutRemark);
            lyaoutOperatorid = findViewById(R.id.lyaoutOperatorid);
            etAmountInWord = findViewById(R.id.etAmountInWord);
            lyaoutAccountNumber = findViewById(R.id.lyaoutAccountNumber);
            etAccountNumber = findViewById(R.id.etAccountNumber);
            layoutCharges = findViewById(R.id.layoutCharges);
            etCharges = findViewById(R.id.etCharges);
            layoutVerificationsDate = findViewById(R.id.layoutVerificationsDate);

            tvTitile=findViewById(R.id.tv_titile);

            etRemark=findViewById(R.id.etRemark);
            etVerificationDate=findViewById(R.id.etVerificationDate);
            getDetail();
            tvTitile.setText("Add Fund Details");
            ivBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onBackPressed();
                }
            });


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getDetail() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("trans_id", transationID);
            jsonObject.addProperty("trans_type", 212d);
            Call<TransactionsfDetailsReponseModel> responseCall;
            responseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).addFundDetails(jsonObject);

            responseCall.enqueue(new retrofit2.Callback<TransactionsfDetailsReponseModel>() {
                @SuppressLint("SetTextI18n")
                public void onResponse(Call<TransactionsfDetailsReponseModel> call, Response<TransactionsfDetailsReponseModel> response) {
                    progressDialog.dismiss();
                    TransactionsfDetailsReponseModel reportDetailResponse = ((TransactionsfDetailsReponseModel) response.body());

                    if (reportDetailResponse.getStatus() == true) {
//                        animationView.setAnimation(R.raw.one);
                        if (response.body().getOrders_list().getTrans_status().compareToIgnoreCase("SUCCESS") == 0) {

                            animationView.setAnimation(R.raw.one);

                            animationView
                                    .addAnimatorUpdateListener(
                                            (animation) -> {
                                                // Do something.
                                            });
                            animationView
                                    .playAnimation();

                            if (animationView.isAnimating()) {
                                // Do something.
                            }
                        } else if (response.body().getOrders_list().getTrans_status().compareToIgnoreCase("PENDING") == 0) {
                            animationView.setAnimation(R.raw.pending);
                            animationView
                                    .addAnimatorUpdateListener(
                                            (animation) -> {
                                                // Do something.
                                            });
                            animationView
                                    .playAnimation();

                            if (animationView.isAnimating()) {
                                // Do something.
                            }
                        } else {
                            animationView.setAnimation(R.raw.two);
                            animationView
                                    .addAnimatorUpdateListener(
                                            (animation) -> {
                                                // Do something.
                                            });
                            animationView
                                    .playAnimation();

                            if (animationView.isAnimating()) {
                                // Do something.
                            }
                        }
                        tvDate.setText(""+response.body().getOrders_list().getTrans_date());
                        if (response.body().getOrders_list().getTrans_id() == null || response.body().getOrders_list().getTrans_id().isEmpty()   ){
                            etTransactionsId.setVisibility(View.GONE);
                        }else {
                            etTransactionsId.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getOrder_id() == null || response.body().getOrders_list().getOrder_id().isEmpty()   ){
                            etOrderId.setVisibility(View.GONE);
                        }else {
                            etOrderId.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getBank_reference_id() == null || response.body().getOrders_list().getBank_reference_id().isEmpty()   ){
                            lyaoutBankRefId.setVisibility(View.VISIBLE);
                        }else {
                            lyaoutBankRefId.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getOperator_id() == null || response.body().getOrders_list().getOperator_id().isEmpty()   ){
                            lyaoutOperatorid.setVisibility(View.GONE);
                        }else {
                            lyaoutOperatorid.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getApprove_date() == null || response.body().getOrders_list().getApprove_date().isEmpty()   ){
                            layoutVerificationsDate.setVisibility(View.GONE);
                        }else {
                            layoutVerificationsDate.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getAccount_no() == null || response.body().getOrders_list().getAccount_no().isEmpty()   ){
                            lyaoutAccountNumber.setVisibility(View.GONE);
                        }else {
                            lyaoutAccountNumber.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getBank_reference_id() == null || response.body().getOrders_list().getBank_reference_id().isEmpty()   ){
                            lyaoutBankRefId.setVisibility(View.GONE);
                        }else {
                            lyaoutBankRefId.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getCharges() == null || response.body().getOrders_list().getCharges().isEmpty()   ){
                            layoutCharges.setVisibility(View.VISIBLE);
                        }else {
                            layoutCharges.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getTrans_remark() == null || response.body().getOrders_list().getTrans_remark().isEmpty()   ){
                            layoutRemark.setVisibility(View.VISIBLE);
                        }else {
                            layoutRemark.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getOrders_list().getAmount_in_words() == null || response.body().getOrders_list().getAmount_in_words().isEmpty()   ){
                            lyaoutAmountInWord.setVisibility(View.VISIBLE);
                        }else {
                            lyaoutAmountInWord.setVisibility(View.VISIBLE);

                        }
                        etTransactionsId.setText(""+response.body().getOrders_list().getTrans_id());
                        etVerificationDate.setText(""+response.body().getOrders_list().getApprove_date());
                        etAmountInWord.setText(""+response.body().getOrders_list().getAmount_in_words());
                        etRemark.setText(""+response.body().getOrders_list().getTrans_remark());
                        etAccountNumber.setText(""+response.body().getOrders_list().getAccount_no());
                        etOrderId.setText(""+response.body().getOrders_list().getOrder_id());
                        etOperatorId.setText(""+response.body().getOrders_list().getOperator_id());
                        etStatus.setText(""+response.body().getOrders_list().getTrans_status());
                        etCharges.setText(""+response.body().getOrders_list().getCharges());

                        Picasso
                                .get()
                                .load(response.body().getOrders_list().getTrans_logo())
                                .fit().into(iv_Servicetype);
                        tvServiceProvider.setText(""+response.body().getOrders_list().getTrans_type());
                        tvAmount.setText(""+getResources().getString(R.string.rs)+response.body().getOrders_list().getTrans_amount());
                        etBankRefId.setText(""+response.body().getOrders_list().getBank_reference_id());

                    }else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(),AddFundListDetails.this);
                    }
                }

                public void onFailure(Call<TransactionsfDetailsReponseModel> call, Throwable t) {
                    progressDialog.dismiss();

                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}