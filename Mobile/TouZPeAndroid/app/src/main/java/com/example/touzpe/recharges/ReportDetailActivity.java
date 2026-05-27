package com.example.touzpe.recharges;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.Level_Income_Reports;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.TransactionsfDetailsReponseModel;

import retrofit2.Call;
import retrofit2.Response;

public class ReportDetailActivity extends AppCompatActivity  implements View.OnClickListener {
    //define the toolbar
    private TextView tv_titile;
    private ImageView iv_back;
    String get_titile = "";
    String serviceType = "";

    //defin the all the widgettest
    private TextView tvTranasctionsId, tvSerViceType, tvServiceProvider, tvTransactionsRemark, tvOrderid, tvOperaterId, tvComissionAmount, tvCommissionType, tvCoupoeCodeApply, tvCuponeCode, tvCuponeCodeAmount;

    private TextView tvAmount, tvTitile;
    private LinearLayout layoutCuponeCode;
    private ImageView statusIv;

    PrefManager prefManager;
    String transationID;

    //define the dispute button
    private TextView tv_dispute;

    private String pendgin = "REFUND";

    private TextView checkStatusTv;
    private String refound_date;
    private TextView tvCuponeCodeDtails, tvCommisionTitile;
    private LinearLayout layoutCommissionDetils;

    String type = "";

    private String amount_in_word, terminial_id, service_account, benificial_name, bank_ifc_code, benifical_ac, terminal_id, remark, offer_details;
    private String coupone_code, custmer_details;
    private TextView tvParms1, tvParms2, tvParms3, tvParms4, tvparms5;
    private TextView tvCustomersName, tvCustomersMobileNumber, tvBillNumber, tvbill_duedate;
    private LinearLayout layoutParmsSecond, layoutparmsthree, layoutFour, layoutFive;
    private TextView tvBillDetails;
    private LinearLayout layoutCumterMobileNumber, layoutBillDetails, layoutBillDueDate, layoutBillNumber;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_detail);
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
            checkStatusTv = findViewById(R.id.checkStatusTv);
            tvBillDetails=findViewById(R.id.tvBillDetails);
            layoutBillNumber=findViewById(R.id.layoutBillNumber);

            layoutParmsSecond=findViewById(R.id.layoutParmsSecond);
            layoutparmsthree=findViewById(R.id.layoutparmsthree);
            layoutBillDetails=findViewById(R.id.layoutBillDetails);
            layoutCumterMobileNumber= findViewById(R.id.layoutCumterMobileNumber);
            layoutBillDueDate= findViewById(R.id.layoutBillDueDate);
            layoutFive=findViewById(R.id.layoutFive);
            layoutFour=findViewById(R.id.layoutFour);
            tvAmount = findViewById(R.id.txt_Amount);
            tvTitile = findViewById(R.id.txtTitle);
            tvParms3 = findViewById(R.id.tvParms3);
            tvParms1 = findViewById(R.id.tvParms1);
            tvparms5 = findViewById(R.id.tvparms5);
            tv_titile = findViewById(R.id.tv_titile);
            tvBillNumber = findViewById(R.id.tvBillNumber);
            layoutCuponeCode = findViewById(R.id.layoutCouponecode);
            tvCuponeCodeDtails = findViewById(R.id.tvCuponeCodeDtails);
            tvParms2 = findViewById(R.id.tvParms2);
            tvbill_duedate = findViewById(R.id.tvbill_duedate);
            tvCustomersName = findViewById(R.id.tvCustomersName);
            tvCustomersMobileNumber = findViewById(R.id.tvCustomersMobileNumber);

            iv_back = findViewById(R.id.iv_back);
            tvCommisionTitile = findViewById(R.id.tvCommisionTitile);
            tvTranasctionsId = findViewById(R.id.transactionsId);
            tvSerViceType = findViewById(R.id.serviceType);
            tvServiceProvider = findViewById(R.id.tvServiceProvider);
            tvTransactionsRemark = findViewById(R.id.tvTransactionRemark);
            tvOrderid = findViewById(R.id.tvOrderid);
            tvParms4 = findViewById(R.id.tvParms4);
            statusIv = findViewById(R.id.statusIv);
            tvOperaterId = findViewById(R.id.tvOperatorId);
            tvComissionAmount = findViewById(R.id.tvCommissionAmount);
            tvCommissionType = findViewById(R.id.tvCommissionType);
            tvCoupoeCodeApply = findViewById(R.id.tvIsCuponeCodeApplyed);
            tvCuponeCode = findViewById(R.id.tvCuponecodeTXT);
            tvCuponeCodeAmount = findViewById(R.id.tvCuponeCodeAmount);
            layoutCommissionDetils = findViewById(R.id.layoutCommissionDetils);
            tv_titile = findViewById(R.id.tv_titile);
            iv_back = findViewById(R.id.iv_back);

//

            getDetail();
            checkStatusTv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    callAPItocheckStatus(transationID);

                }
            });
            tv_titile.setText("Report Details");
            iv_back.setOnClickListener(new View.OnClickListener() {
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
            jsonObject.addProperty("trans_type", "BBPS");

            Call<TransactionsfDetailsReponseModel> responseCall;

            responseCall = ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).wallettransrepdetstatus(jsonObject);

            responseCall.enqueue(new retrofit2.Callback<TransactionsfDetailsReponseModel>() {
                @SuppressLint("SetTextI18n")
                public void onResponse(Call<TransactionsfDetailsReponseModel> call, Response<TransactionsfDetailsReponseModel> response) {
                    progressDialog.dismiss();
                    TransactionsfDetailsReponseModel reportDetailResponse = ((TransactionsfDetailsReponseModel) response.body());

                    if (reportDetailResponse.getStatus() == true) {
                        tvTranasctionsId.setText("" + response.body().getOrders_list().getTrans_id());
                        tvServiceProvider.setText("" + response.body().getOrders_list().getService_provider());
                        tvTitile.setText("" + response.body().getOrders_list().getService_type());
                        tvAmount.setText("" + response.body().getOrders_list().getTrans_amount());
                        tvSerViceType.setText("" + response.body().getOrders_list().getService_type());
                        serviceType = response.body().getOrders_list().getService_type();
                        tvTransactionsRemark.setText("" + response.body().getOrders_list().getTrans_remark());
                        tvOrderid.setText("" + response.body().getBank_trans_ids().getOrder_id());
                        tvOperaterId.setText("" + response.body().getBank_trans_ids().getOperator_id());
                        tvCommissionType.setText("" + response.body().getCommission_details().getCommission_type());
                        tvComissionAmount.setText("" + response.body().getCommission_details().getCommission_amount());
                        tvCoupoeCodeApply.setText("" + response.body().getIscoupon());

                        tvParms1.setText("" + response.body().getParam_details().getParam1());

                        if (response.body().getParam_details().getParam2().length() == 0){
                            layoutParmsSecond.setVisibility(View.GONE);
                        }else {
                            layoutParmsSecond.setVisibility(View.VISIBLE);
                        }
                        if (response.body().getParam_details().getParam3().length() ==  0){
                            layoutparmsthree.setVisibility(View.GONE);
                        }else {
                            layoutparmsthree.setVisibility(View.VISIBLE);
                        }
                        if (response.body().getParam_details().getParam4().length() == 0){
                            layoutFour.setVisibility(View.GONE);
                        }else {
                            layoutFour.setVisibility(View.VISIBLE);
                        }
                        if (response.body().getParam_details().getParam5().length() == 0){
                            layoutFive.setVisibility(View.GONE);
                        }else {
                            layoutFive  .setVisibility(View.VISIBLE);
                        }
                        tvParms2.setText("" + response.body().getParam_details().getParam2());
                        tvParms3.setText("" + response.body().getParam_details().getParam3());
                        tvParms4.setText("" + response.body().getParam_details().getParam4());
                        tvparms5.setText("" + response.body().getParam_details().getParam5());


                        //  private TextView tvCustomersName, tvCustomersMobileNumber, tvBillNumber, tvbill_duedate;
                        tvCustomersName.setText(""+response.body().getBill_details().getCustomer_name());
                        tvCustomersMobileNumber.setText(""+response.body().getBill_details().getCustomer_mobile());
                        tvBillNumber.setText(""+response.body().getBill_details().getBill_no());
                        tvbill_duedate.setText(""+response.body().getBill_details().getBill_duedate());

                        if (response.body().getIscharges() ==false){
                            layoutBillDetails.setVisibility(View.GONE);
                            layoutCumterMobileNumber.setVisibility(View.GONE);
                            layoutBillDueDate.setVisibility(View.GONE);
                            layoutBillNumber.setVisibility(View.GONE);
                            tvBillDetails.setVisibility(View.GONE);
                        }else {
                            layoutBillDetails.setVisibility(View.VISIBLE);
                            layoutCumterMobileNumber.setVisibility(View.VISIBLE);
                            layoutBillDueDate.setVisibility(View.VISIBLE);
                            layoutBillNumber.setVisibility(View.VISIBLE);
                            tvBillDetails.setVisibility(View.VISIBLE);

                        }

                        if (response.body().getIscommission() == true) {
                            tvCommisionTitile.setVisibility(View.VISIBLE);
                            layoutCommissionDetils.setVisibility(View.VISIBLE);

                        } else {
                            tvCommisionTitile.setVisibility(View.GONE);
                            layoutCommissionDetils.setVisibility(View.GONE);
                        }
                        if (response.body().getIscoupon() == true) {
                            layoutCuponeCode.setVisibility(View.VISIBLE);
                            tvCuponeCode.setText("" + response.body().getCoupon_details().getCoupon_code());
                            tvCuponeCodeAmount.setText("" + response.body().getCoupon_details().getCoupon_amount());
                            tvCuponeCodeDtails.setVisibility(View.VISIBLE);
                        } else {
                            layoutCuponeCode.setVisibility(View.GONE);
                            tvCuponeCodeDtails.setVisibility(View.GONE);
                        }

                        SpannableString spannable = new SpannableString(reportDetailResponse.getOrders_list().getTrans_status());

                        if (reportDetailResponse.getOrders_list().getTrans_status().compareToIgnoreCase("SUCCESS") == 0) {
                            checkStatusTv.setVisibility(View.GONE);
                            spannable.setSpan(
                                    new ForegroundColorSpan(ContextCompat.getColor(ReportDetailActivity.this, R.color.colorGreen)),
                                    0, spannable.length(),
                                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                            // chargesTv.setVisibility(View.GONE);

                            statusIv.setImageResource(R.drawable.icon_checked);

                        } else if (reportDetailResponse.getOrders_list().getTrans_status().compareToIgnoreCase("PENDING") == 0) {
                            checkStatusTv.setVisibility(View.VISIBLE);
                            spannable.setSpan(
                                    new ForegroundColorSpan(ContextCompat.getColor(ReportDetailActivity.this, R.color.colorOranget)),
                                    0, spannable.length(),
                                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                            statusIv.setImageResource(R.drawable.ic_pending_24dp);
                        } else {
                            checkStatusTv.setVisibility(View.GONE);
                            spannable.setSpan(
                                    new ForegroundColorSpan(ContextCompat.getColor(ReportDetailActivity.this, R.color.colorButtonNormal)),
                                    0, spannable.length(),
                                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                            statusIv.setImageResource(R.drawable.icon_errer);
                            checkStatusTv.setVisibility(View.GONE);
                        }
                        //  statusTv.setText(spannable);


                    } else {
                        show_Error_message_dialog(response.body().getStatusDesc(), ReportDetailActivity.this);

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

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        super.onBackPressed();
        return true;
    }

    @Override
    public void onClick(View v) {

    }

    private void callAPItocheckStatus(String transactionID) {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(ReportDetailActivity.this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("trans_id", transactionID);
            jsonObject.addProperty("trans_type", serviceType);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).checkStatusForMobile(jsonObject).enqueue(new retrofit2.Callback<Level_Income_Reports>() {
                public void onResponse(Call<Level_Income_Reports> call, Response<Level_Income_Reports> response) {

                    progressDialog.dismiss();
                    if (response.body().isStatus() == true) {
                        getDetail();
                        if ((response.body().getTrans_status().compareToIgnoreCase("PENDING") == 0)) {
                            checkStatusTv.setVisibility(View.VISIBLE);


                        } else {
                            checkStatusTv.setVisibility(View.GONE);

                        }
                    }
                    //       getDetail();
                    Utitlity.getInstance().showSnackBar(((Level_Income_Reports) response.body()).getStatusDesc(), ReportDetailActivity.this);

                }

                public void onFailure(Call<Level_Income_Reports> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        getDetail();
    }

    public void show_Error_message_dialog(String message, Context context) {
        final Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.errer_dialog);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView messageTv = dialog.findViewById(R.id.tv_message);
        TextView okTv = dialog.findViewById(R.id.btn_ok);

        messageTv.setText(message);

        okTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }


    private void pop_up_dispute() {
        final Dialog dialog = new Dialog(ReportDetailActivity.this);
        dialog.setContentView(R.layout.row_disptch_dialog);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);

        dialog.show();


        TextView tv_cancel = dialog.findViewById(R.id.tv_no);
        TextView tv_deactive = dialog.findViewById(R.id.tv_yes);


        tv_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        tv_deactive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //    transaction_dispute(transationID);
                dialog.dismiss();

            }
        });

    }



    private void show_message(String message) {
        final Dialog dialog = new Dialog(ReportDetailActivity.this);
        dialog.setContentView(R.layout.row_disptch_dialog);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);

        dialog.show();


        TextView tv_cancel = dialog.findViewById(R.id.tv_no);
        TextView tv_deactive = dialog.findViewById(R.id.tv_yes);
        TextView tv_message = dialog.findViewById(R.id.tv_pop_message);

        tv_deactive.setText("Ok");
        tv_message.setText("" + message);
        tv_cancel.setVisibility(View.VISIBLE);
        tv_deactive.setVisibility(View.GONE);
        tv_cancel.setText("Yes");


        tv_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        tv_deactive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                dialog.dismiss();

            }
        });

    }

}