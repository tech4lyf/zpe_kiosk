package com.example.touzpe.wallet;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.TransactionsfDetailsReponseModel;
import com.squareup.picasso.Picasso;

import retrofit2.Call;
import retrofit2.Response;

public class NewWalletDetails extends AppCompatActivity {
    private TextView tvTitile;
    private ImageView ivBack,iv_Servicetype;

    LottieAnimationView animationView;
    String transationID;
    private TextView tvAmount,tvDate,tvTransactionsIds,tvTranctionsAmount, tvOrderIds, tvBankIds, tvOperatorIds,tvAccountNumer,tvCharges,tvRemark,tvAmountInWords,tvVerifyDate;
    private TextView tvServiceAccount1,tvTransctiontype, tvServiceAccount2,tvServiceAccount3,tvServiceAccount4,tvServiceAccount5,tvCustmerName,tvBillNumber,tvBillDate,tvBillDueDate,tvCommissionType,tvCommissionAmount,tvCuponeCode,tvAmountCashBack;

    private LinearLayout layoutOperaterId,layoutRemark,layoutTrasnactiontye;
    PrefManager prefManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_wallet_details);
        try {

            transationID = getIntent().getStringExtra("transId");

            bindview();
            // setTitleBar("Transaction Details");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void bindview(){
        animationView=findViewById(R.id.animationView);
        prefManager = new PrefManager(this);
        tvTitile = findViewById(R.id.tv_titile);
        ivBack = findViewById(R.id.iv_back);
        tvTitile.setText("Withdraw Fund Details");
        tvTransactionsIds= findViewById(R.id.tvTransactionsIds);
        tvTransctiontype= findViewById(R.id.tvTransctiontype);
        tvTranctionsAmount= findViewById(R.id.tvTranctionsAmount);
        layoutOperaterId= findViewById(R.id.layoutOperaterId);
        tvOrderIds= findViewById(R.id.tvOrderIds);
        tvBankIds= findViewById(R.id.tvBankIds);
        tvOperatorIds= findViewById(R.id.tvOperatorIds);
        tvAccountNumer= findViewById(R.id.tvAccountNumer);
        tvCharges= findViewById(R.id.tvCharges);
        tvRemark= findViewById(R.id.tvRemark);
        tvAmount= findViewById(R.id.tvAmount);
        tvAmountInWords= findViewById(R.id.tvAmountInWords);
        tvVerifyDate= findViewById(R.id.tvVerifyDate);
        tvServiceAccount1= findViewById(R.id.tvServiceAccount1);
        tvServiceAccount2= findViewById(R.id.tvServiceAccount2);
        tvServiceAccount3= findViewById(R.id.tvServiceAccount3);
        tvServiceAccount4= findViewById(R.id.tvServiceAccount4);
        tvServiceAccount5= findViewById(R.id.tvServiceAccount5);
        tvCustmerName= findViewById(R.id.tvCustmerName);
        tvBillNumber= findViewById(R.id.tvBillNumber);
        tvBillDate= findViewById(R.id.tvBillDate);
        tvBillDueDate= findViewById(R.id.tvBillDueDate);
        tvCommissionType= findViewById(R.id.tvCommissionType);
        tvCommissionAmount= findViewById(R.id.tvCommissionAmount);
        tvCuponeCode= findViewById(R.id.tvCuponeCode);
        tvAmountCashBack= findViewById(R.id.tvAmountCashBack);
        tvDate = findViewById(R.id.tvDate);
        iv_Servicetype= findViewById(R.id.iv_Servicetype);
        layoutRemark= findViewById(R.id.layoutRemark);
        layoutTrasnactiontye= findViewById(R.id.layoutTrasnactiontye);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        getDetail();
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
            responseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).myWithdrawMoneyDetails(jsonObject);

            responseCall.enqueue(new retrofit2.Callback<TransactionsfDetailsReponseModel>() {
                @SuppressLint("SetTextI18n")
                public void onResponse(Call<TransactionsfDetailsReponseModel> call, Response<TransactionsfDetailsReponseModel> response) {
                    progressDialog.dismiss();
                    TransactionsfDetailsReponseModel reportDetailResponse = ((TransactionsfDetailsReponseModel) response.body());

                    if (reportDetailResponse.getStatus() == true) {
                        tvDate.setText(""+response.body().getOrders_list().getTrans_date());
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


                        if (response.body().getOrders_list().getBank_operator_id() == null || response.body().getOrders_list().getBank_operator_id().isEmpty()   ){
                            layoutOperaterId.setVisibility(View.GONE);
                        }else {
                            layoutOperaterId.setVisibility(View.VISIBLE);

                        }


                        if (response.body().getOrders_list().getTrans_type() == null || response.body().getOrders_list().getTrans_type().isEmpty()   ){
                            layoutTrasnactiontye.setVisibility(View.GONE);
                        }else {
                            layoutTrasnactiontye.setVisibility(View.VISIBLE);

                        }
//                        if (response.body().getOrders_list().getOrder_id() == null || response.body().getOrders_list().getOrder_id().isEmpty()   ){
//                            etOrderId.setVisibility(View.GONE);
//                        }else {
//                            etOrderId.setVisibility(View.VISIBLE);
//
//                        }
//                        if (response.body().getOrders_list().getBank_reference_id() == null || response.body().getOrders_list().getBank_reference_id().isEmpty()   ){
//                            lyaoutBankRefId.setVisibility(View.VISIBLE);
//                        }else {
//                            lyaoutBankRefId.setVisibility(View.VISIBLE);
//
//                        }
//                        if (response.body().getOrders_list().getOperator_id() == null || response.body().getOrders_list().getOperator_id().isEmpty()   ){
//                            lyaoutOperatorid.setVisibility(View.GONE);
//                        }else {
//                            lyaoutOperatorid.setVisibility(View.VISIBLE);
//
//                        }
//                        if (response.body().getOrders_list().getApprove_date() == null || response.body().getOrders_list().getApprove_date().isEmpty()   ){
//                            layoutVerificationsDate.setVisibility(View.GONE);
//                        }else {
//                            layoutVerificationsDate.setVisibility(View.VISIBLE);
//
//                        }
//                        if (response.body().getOrders_list().getAccount_no() == null || response.body().getOrders_list().getAccount_no().isEmpty()   ){
//                            lyaoutAccountNumber.setVisibility(View.GONE);
//                        }else {
//                            lyaoutAccountNumber.setVisibility(View.VISIBLE);
//
//                        }
//                        if (response.body().getOrders_list().getBank_reference_id() == null || response.body().getOrders_list().getBank_reference_id().isEmpty()   ){
//                            lyaoutBankRefId.setVisibility(View.GONE);
//                        }else {
//                            lyaoutBankRefId.setVisibility(View.VISIBLE);
//
//                        }
//                        if (response.body().getOrders_list().getCharges() == null || response.body().getOrders_list().getCharges().isEmpty()   ){
//                            layoutCharges.setVisibility(View.VISIBLE);
//                        }else {
//                            layoutCharges.setVisibility(View.VISIBLE);
//
//                        }
                        if (response.body().getOrders_list().getTrans_remark() == null || response.body().getOrders_list().getTrans_remark().isEmpty()   ){
                            layoutRemark.setVisibility(View.GONE);
                        }else {
                            layoutRemark.setVisibility(View.VISIBLE);

                        }
//                        if (response.body().getOrders_list().getAmount_in_words() == null || response.body().getOrders_list().getAmount_in_words().isEmpty()   ){
//                            lyaoutAmountInWord.setVisibility(View.VISIBLE);
//                        }else {
//                            lyaoutAmountInWord.setVisibility(View.VISIBLE);
//
//                        }
                        tvTransactionsIds.setText(""+response.body().getOrders_list().getTrans_id());
                        tvBankIds.setText(""+response.body().getOrders_list().getBank_reference_id());
                        tvVerifyDate.setText(""+response.body().getOrders_list().getApprove_date());
                        tvAmountInWords.setText(""+response.body().getOrders_list().getAmount_in_words());
                        tvRemark.setText(""+response.body().getOrders_list().getTrans_remark());
                        tvAccountNumer.setText(""+response.body().getOrders_list().getAccount_no());
                        tvOrderIds.setText(""+response.body().getOrders_list().getOrder_id());
                        tvOperatorIds.setText(""+response.body().getOrders_list().getBank_operator_id());
                        tvTranctionsAmount.setText(""+response.body().getOrders_list().getTrans_amount());
                        tvTransctiontype.setText(""+response.body().getOrders_list().getTrans_type());
                       // etStatus.setText(""+response.body().getOrders_list().getTrans_status());
                        tvCharges.setText(""+response.body().getOrders_list().getCharges());
//                        tvCharges.setText(""+response.body().getOrders_list().getCharges());

                        Picasso
                                .get()
                                .load(response.body().getOrders_list().getTrans_logo())
                                .fit().into(iv_Servicetype);
                        //tv.setText(""+response.body().getOrders_list().getTrans_type());
                        tvAmount.setText(""+getResources().getString(R.string.rs)+response.body().getOrders_list().getTrans_amount());
                        //etBankRefId.setText(""+response.body().getOrders_list().getBank_reference_id());

                    }else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(),NewWalletDetails.this);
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