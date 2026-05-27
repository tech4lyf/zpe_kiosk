package com.example.touzpe.recharges;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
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
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.TransactionsfDetailsReponseModel;
import com.squareup.picasso.Picasso;

import retrofit2.Call;
import retrofit2.Response;

public class MyTransactonsReport extends AppCompatActivity {
    PrefManager prefManager;
    String type = "";
    String transationID;
    String where= "";
    private TextView tvTitile;
    private ImageView ivBack,iv_Servicetype;

    LottieAnimationView animationView;
//    String transationID;
    private TextView tvAmount,tvDate,tvTransactionsIds,tvTranctionsAmount, tvOrderIds, tvBankIds, tvOperatorIds,tvAccountNumer,tvCharges,tvRemark,tvAmountInWords,tvVerifyDate;
    private TextView  tvServiceProvier,tvServicetype, tvCuponeAmount, tvCupone, tvChargesAmount,tvChargesType,tvCommissionAmount,tvCommissionType,tvBillDueDate,tvBillDate,tvBillNumber,tvCustmerName,tvParms5,tvParms4, tvParms3, tvreferanceId,tvParms2,  tvParms1,tvOperatorId, tvOrderId,tvServiceAccount1,tvTransctiontype;

    private LinearLayout layoutCupone,layoutCuponeAmount, layoutChargesType,layoutChargesAmount,layoutCharges,layoutBillDueDate,layoutBillNo,layoutCustmerName,layoutBillDate,layoutCommissionDetails, layoutBillDetails,layoutParms5,layoutParms4, layoutPrams3, layoutParms2,layoutParms1,layoutOperaterId,layoutRemark,layoutTrasnactiontye,layoutBankTransactionsIds,layoutbankOrderId,operaterIdLayout,layoutRefracneId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_transactons_report);
        try {

            transationID = getIntent().getStringExtra("transId");
            type = getIntent().getStringExtra("type");
            where = getIntent().getStringExtra("Where");
            bindview();
            // setTitleBar("Transaction Details");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void bindview(){
        prefManager = new PrefManager(this);
        ivBack=findViewById(R.id.iv_back);
        animationView=findViewById(R.id.animationView);
        prefManager = new PrefManager(this);
        tvTitile = findViewById(R.id.tv_titile);
        ivBack = findViewById(R.id.iv_back);
        tvTitile.setText("Withdraw Fund Details");
        tvTransactionsIds= findViewById(R.id.tvTransactionsIds);
        layoutbankOrderId= findViewById(R.id.layoutbankOrderId);
        tvOrderId= findViewById(R.id.tvOrderId);
        tvTransctiontype= findViewById(R.id.tvTransctiontype);
        tvTranctionsAmount= findViewById(R.id.tvTranctionsAmount);
        layoutOperaterId= findViewById(R.id.layoutOperaterId);
        tvCuponeAmount= findViewById(R.id.tvCuponeAmount);
        tvOrderIds= findViewById(R.id.tvOrderIds);
        tvBankIds= findViewById(R.id.tvBankIds);
        layoutBillDetails= findViewById(R.id.layoutBillDetails);
        tvOperatorIds= findViewById(R.id.tvOperatorIds);
        tvAccountNumer= findViewById(R.id.tvAccountNumer);
        tvCharges= findViewById(R.id.tvCharges);
        tvChargesAmount= findViewById(R.id.tvChargesAmount);
        tvServicetype= findViewById(R.id.tvServicetype);
        tvServiceProvier= findViewById(R.id.tvServiceProvier);
        layoutCommissionDetails= findViewById(R.id.layoutCommissionDetails);
        layoutBillDate= findViewById(R.id.layoutBillDate);
        tvRemark= findViewById(R.id.tvRemark);
        layoutParms1= findViewById(R.id.layoutParms1);
        tvAmount= findViewById(R.id.tvAmount);
        layoutRefracneId= findViewById(R.id.layoutRefracneId);
        tvAmountInWords= findViewById(R.id.tvAmountInWords);
        tvParms5= findViewById(R.id.tvParms5);
        tvVerifyDate= findViewById(R.id.tvVerifyDate);
        tvCustmerName= findViewById(R.id.tvCustmerName);
        tvBillNumber= findViewById(R.id.tvBillNumber);
        tvBillDate= findViewById(R.id.tvBillDate);
        layoutCuponeAmount= findViewById(R.id.layoutCuponeAmount);
        operaterIdLayout= findViewById(R.id.operaterIdLayout);
        tvBillDueDate= findViewById(R.id.tvBillDueDate);
        tvDate = findViewById(R.id.tvDate);
        iv_Servicetype= findViewById(R.id.iv_Servicetype);
        tvOperatorId= findViewById(R.id.tvOperatorId);
        layoutRemark= findViewById(R.id.layoutRemark);
        tvreferanceId= findViewById(R.id.tvreferanceId);
        layoutTrasnactiontye= findViewById(R.id.layoutTrasnactiontye);
        layoutBankTransactionsIds= findViewById(R.id.layoutBankTransactionsIds);
        tvParms1= findViewById(R.id.tvParms1);
        layoutBillDueDate= findViewById(R.id.layoutBillDueDate);
        layoutCharges= findViewById(R.id.layoutCharges);
        layoutParms5= findViewById(R.id.layoutParms5);
        tvParms3= findViewById(R.id.tvParms3);
        layoutParms2= findViewById(R.id.layoutParms2);
        layoutCustmerName= findViewById(R.id.layoutCustmerName);
        layoutBillNo= findViewById(R.id.layoutBillNo);
        tvParms2= findViewById(R.id.tvParms2);
        layoutPrams3= findViewById(R.id.layoutPrams3);
        layoutParms4= findViewById(R.id.layoutParms4);
        tvParms4= findViewById(R.id.tvParms4);
        tvCustmerName= findViewById(R.id.tvCustmerName);
        tvBillNumber= findViewById(R.id.tvBillNumber);
        tvBillDate= findViewById(R.id.tvBillDate);
        tvBillDueDate= findViewById(R.id.tvBillDueDate);
        tvCommissionType= findViewById(R.id.tvCommissionType);
        layoutChargesType= findViewById(R.id.layoutChargesType);
        layoutChargesAmount= findViewById(R.id.layoutChargesAmount);
        tvCommissionAmount= findViewById(R.id.tvCommissionAmount);
        tvChargesType= findViewById(R.id.tvChargesType);
        layoutCupone= findViewById(R.id.layoutCupone);
        tvCupone= findViewById(R.id.tvCupone);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        tvTitile.setText("Transaction Details");
        getDetail();
    }


    private void getDetail() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("trans_id", transationID);
            jsonObject.addProperty("trans_type", where);

            Call<TransactionsfDetailsReponseModel> responseCall;

            responseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).wallettransrepdetstatus(jsonObject);

            responseCall.enqueue(new retrofit2.Callback<TransactionsfDetailsReponseModel>() {
                @SuppressLint("SetTextI18n")
                public void onResponse(Call<TransactionsfDetailsReponseModel> call, Response<TransactionsfDetailsReponseModel> response) {
                    progressDialog.dismiss();
                    TransactionsfDetailsReponseModel reportDetailResponse = ((TransactionsfDetailsReponseModel) response.body());

                    if (reportDetailResponse.getStatus() == true) {

                        tvDate.setText("" + response.body().getOrders_list().getTrans_date());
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


                        if (response.body().getOrders_list().getBank_operator_id() == null || response.body().getOrders_list().getBank_operator_id().isEmpty()) {
                            layoutOperaterId.setVisibility(View.GONE);
                        } else {
                            layoutOperaterId.setVisibility(View.VISIBLE);

                        }


                        if (response.body().getOrders_list().getService_type() == null || response.body().getOrders_list().getService_type().isEmpty()) {
                            layoutTrasnactiontye.setVisibility(View.GONE);
                        } else {
                            layoutTrasnactiontye.setVisibility(View.GONE);

                        }
                        if (response.body().getBank_trans_ids().getOrder_id() == null || response.body().getBank_trans_ids().getOrder_id().isEmpty()) {
                            layoutbankOrderId.setVisibility(View.GONE);
                        } else {
                            layoutbankOrderId.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getBank_trans_ids().getOperator_id() == null || response.body().getBank_trans_ids().getOperator_id().isEmpty()) {
                            operaterIdLayout.setVisibility(View.GONE);
                        } else {
                            operaterIdLayout.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getBank_trans_ids().getReference_id() == null || response.body().getBank_trans_ids().getReference_id().isEmpty()) {
                            layoutRefracneId.setVisibility(View.GONE);
                        } else {
                            layoutRefracneId.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getIsbank_trans_ids()== true) {
                            layoutBankTransactionsIds.setVisibility(View.VISIBLE);
                        } else {
                            layoutBankTransactionsIds.setVisibility(View.GONE);

                        }
                        if (response.body().getIscommission()== true) {
                            layoutCommissionDetails.setVisibility(View.VISIBLE);
                        } else {
                            layoutCommissionDetails.setVisibility(View.GONE);

                        }
//

                        if (response.body().getOrders_list().getTrans_remark() == null || response.body().getOrders_list().getTrans_remark().isEmpty()) {
                            layoutRemark.setVisibility(View.GONE);
                        } else {
                            layoutRemark.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getParam_details().getParam1() == null || response.body().getParam_details().getParam1().isEmpty()) {
                            layoutParms1.setVisibility(View.GONE);
                        } else {
                            layoutParms1.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getParam_details().getParam2() == null || response.body().getParam_details().getParam2().isEmpty()) {
                            layoutParms2.setVisibility(View.GONE);
                        } else {
                            layoutParms2.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getParam_details().getParam3() == null || response.body().getParam_details().getParam3().isEmpty()) {
                            layoutPrams3.setVisibility(View.GONE);
                        } else {
                            layoutPrams3.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getParam_details().getParam5() == null || response.body().getParam_details().getParam5().isEmpty()) {
                            layoutParms5.setVisibility(View.GONE);
                        } else {
                            layoutParms5.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getParam_details().getParam4() == null || response.body().getParam_details().getParam4().isEmpty()) {
                            layoutParms4.setVisibility(View.GONE);
                        } else {
                            layoutParms4.setVisibility(View.VISIBLE);

                        }
//
                        if (response.body().getBill_details().getBill_duedate() == null || response.body().getBill_details().getBill_duedate().isEmpty()) {
                            layoutBillDueDate.setVisibility(View.GONE);
                        } else {
                            layoutBillDueDate.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getBill_details().getBill_no() == null || response.body().getBill_details().getBill_no().isEmpty()) {
                            layoutBillNo.setVisibility(View.GONE);
                        } else {
                            layoutBillNo.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getBill_details().getCustomer_name() == null || response.body().getBill_details().getCustomer_name().isEmpty()) {
                            layoutCustmerName.setVisibility(View.GONE);
                        } else {
                            layoutCustmerName.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getBill_details().getBill_date() == null || response.body().getBill_details().getBill_date().isEmpty()) {
                            layoutBillDate.setVisibility(View.GONE);
                        } else {
                            layoutBillDate.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getCharges_details().getCharges_amount() == null || response.body().getCharges_details().getCharges_amount().isEmpty()) {
                            layoutChargesAmount.setVisibility(View.GONE);
                        } else {
                            layoutChargesAmount.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getCharges_details().getCharges_type() == null || response.body().getCharges_details().getCharges_type().isEmpty()) {
                            layoutChargesType.setVisibility(View.GONE);
                        } else {
                            layoutChargesType.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getCoupon_details().getCoupon_amount() == null || response.body().getCoupon_details().getCoupon_amount().isEmpty()) {
                            layoutCuponeAmount.setVisibility(View.GONE);
                        } else {
                            layoutCuponeAmount.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getCoupon_details().getCoupon_code() == null || response.body().getCoupon_details().getCoupon_code().isEmpty()) {
                            layoutCupone.setVisibility(View.GONE);
                        } else {
                            layoutCupone.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getIsbill_details()== false) {
                            layoutBillDetails.setVisibility(View.GONE);
                        } else {
                            layoutBillDetails.setVisibility(View.VISIBLE);

                        }
                        if (response.body().getIscharges()== false) {
                            layoutCharges.setVisibility(View.GONE);
                        } else {
                            layoutCharges.setVisibility(View.VISIBLE);

                        }
//
                        tvServiceProvier.setText("" + response.body().getOrders_list().getService_provider());
                        tvTransactionsIds.setText("" + response.body().getOrders_list().getTrans_id());
                        tvServicetype.setText("" + response.body().getOrders_list().getService_type());
                        tvBankIds.setText("" + response.body().getOrders_list().getBank_reference_id());
                        tvVerifyDate.setText("" + response.body().getOrders_list().getApprove_date());
                        tvAmountInWords.setText("" + response.body().getOrders_list().getAmount_in_words());
                        tvRemark.setText("" + response.body().getOrders_list().getTrans_remark());
                        tvAccountNumer.setText("" + response.body().getOrders_list().getAccount_no());
                        tvOrderIds.setText("" + response.body().getOrders_list().getTrans_amount());
                        tvOperatorIds.setText("" + response.body().getOrders_list().getBank_operator_id());
                        tvTranctionsAmount.setText("" + response.body().getOrders_list().getTrans_status());
                        tvTransctiontype.setText("" + response.body().getOrders_list().getService_type());
                        tvOrderId.setText("" + response.body().getBank_trans_ids().getOrder_id());
                        tvOperatorId.setText("" + response.body().getBank_trans_ids().getOperator_id());
                        tvreferanceId.setText("" + response.body().getBank_trans_ids().getReference_id());
                        tvCharges.setText("" + response.body().getOrders_list().getCharges());
                        tvParms1.setText("" + response.body().getParam_details().getParam1());
                        tvParms2.setText("" + response.body().getParam_details().getParam2());
                        tvParms3.setText("" + response.body().getParam_details().getParam3());
                        tvParms4.setText("" + response.body().getParam_details().getParam4());
                        tvParms5.setText("" + response.body().getParam_details().getParam5());

                        //bill details
                        tvCustmerName.setText("" + response.body().getBill_details().getCustomer_name());
                        tvBillNumber.setText("" + response.body().getBill_details().getBill_no());
                        tvBillDate.setText("" + response.body().getBill_details().getBill_date());
                        tvBillDueDate.setText("" + response.body().getBill_details().getBill_duedate());

                        //commission
                        tvCommissionType.setText(""+response.body().getCommission_details().getCommission_type());
                        tvCommissionAmount.setText(""+response.body().getCommission_details().getCommission_amount());

                        //charges type
                        tvChargesType.setText(""+response.body().getCharges_details().getCharges_type());
                        tvChargesAmount.setText(""+response.body().getCharges_details().getCharges_amount());

                        //cupone code
                        tvCupone.setText(""+response.body().getCoupon_details().getCoupon_code());
                        tvCuponeAmount.setText(""+response.body().getCoupon_details().getCoupon_amount());

                        Picasso
                                .get()
                                .load(response.body().getOrders_list().getTrans_logo())
                                .fit().into(iv_Servicetype);
                        tvAmount.setText("" + getResources().getString(R.string.rs) + response.body().getOrders_list().getTrans_amount());

                    }else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(),MyTransactonsReport.this);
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