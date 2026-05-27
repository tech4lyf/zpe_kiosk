package com.example.touzpe.recharges;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterTransactions_Histery;
import com.example.touzpe.controller.AppController;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.TransactionReportResponse;
import com.google.gson.JsonObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PayOutHistory extends AppCompatActivity implements
        AdapterView.OnItemSelectedListener  {

    String servicetype = "Your data here";


    String[] country = {"ALL", "SUCCESS", "PENDING", "FAILED"};
    //define the toolbar
    private TextView tv_titile;
    private ImageView iv_back;
    private int level = 0;
    private CardView cardViewMYWalletStatment;

    private Spinner level_spinner;

    AdapterTransactions_Histery adapterPinsList;
    public Context context;
    DatePickerDialog.OnDateSetListener date = null;
    DatePickerDialog.OnDateSetListener dateEnd = null;
    PrefManager prefManager;
    public String endDAte = "";
    public boolean flag = true;
    public String fromDate = "";

    private ImageView imgSearch;
    LinearLayoutManager mLayoutManager;
    final Calendar myCalendar = Calendar.getInstance();
    final Calendar myCalendarEnd = Calendar.getInstance();
    int pageCount = 1;
    public int pageNo = 0;
    int pastVisiblesItems;
    public ProgressBar progressBar;
    RecyclerView recyclerTransactionHistyr;
    int totalItemCount;
    public List<TransactionReportResponse.ResultItem> pinsList = new ArrayList();
    public EditText txtEndTate;
    public EditText txtFromDAte;
    public TextView txtAvailBalace;
    public TextView txtLockedBalance;
    public TextView txtPendingBalance;
    int statusType = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pay_out_history);
        Intent intent = getIntent();
        servicetype = intent.getStringExtra("type");
        checkConnection();
        bindView();
        setfromCaln();
        setToCaln();
        selectTodayDAte();
        getPinRequestList("ALL");
        set_spinner_value();
    }


    private void set_spinner_value() {
        // having the list of courses

        level_spinner.setOnItemSelectedListener(this);
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, country);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //Setting the ArrayAdapter data on the Spinner
        level_spinner.setAdapter(aa);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        level = position;
        statusType = position;
        // check_validations(level);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }


    private void selectTodayDAte() {
        String date2 = new SimpleDateFormat("dd-MM-yyyy", Locale.US).format(Calendar.getInstance().getTime());
        this.fromDate = date2;
        this.endDAte = date2;
        this.txtFromDAte.setText(this.fromDate);
        this.txtEndTate.setText(this.endDAte);
    }

    private void bindView() {
        prefManager = new PrefManager(this);
        TextView txtBalanceTitle = (TextView) findViewById(R.id.txtBalanceTitle);
        txtBalanceTitle.setText("Total Success");

        level_spinner = findViewById(R.id.spinnerStatus);
        tv_titile = findViewById(R.id.tv_titile);
        iv_back = findViewById(R.id.iv_back);

        ((TextView) findViewById(R.id.txtLockedBalanceTitle)).setText("Total Failed");
        ((TextView) findViewById(R.id.txtPendingTitle)).setText("Total Pending");


        if (servicetype.compareToIgnoreCase("PAYOUT")==0){
            tv_titile.setText("Payout History");
        }else {
            tv_titile.setText("UPI History");
        }



        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        this.recyclerTransactionHistyr = (RecyclerView) findViewById(R.id.rcycler_transaHist);
        this.txtEndTate = (EditText) findViewById(R.id.txtEndDate);
        this.txtFromDAte = (EditText) findViewById(R.id.txtFromDate);
        this.imgSearch = (ImageView) findViewById(R.id.imgSearch);
        this.txtAvailBalace = findViewById(R.id.txtAvailBalace);
        this.txtLockedBalance = findViewById(R.id.txtLockedBalance);
        this.txtPendingBalance = findViewById(R.id.txtPendingBalance);
        StringBuilder sb = new StringBuilder();
        sb.append(this.getResources().getString(R.string.rs));
        sb.append(AppController.balance);
        this.recyclerTransactionHistyr.setHasFixedSize(true);
        setRecyclerView();
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        this.txtFromDAte.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(PayOutHistory.this, date, myCalendar.get(1), myCalendar.get(2), myCalendar.get(5));
                datePickerDialog.show();
            }
        });
        this.txtEndTate.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(PayOutHistory.this, dateEnd, myCalendarEnd.get(1), myCalendarEnd.get(2), myCalendarEnd.get(5));
                datePickerDialog.show();
            }
        });

        this.imgSearch.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (fromDate == null || fromDate.equalsIgnoreCase("")) {
                    Utitlity.getInstance().showSnackBar("Select From Date", PayOutHistory.this);
                } else if (endDAte == null || endDAte.equalsIgnoreCase("")) {
                    Utitlity.getInstance().showSnackBar("Select End Date", PayOutHistory.this);
                } else {
                    if (statusType == 0) {
                        getPinRequestList("ALL");

                    } else if (statusType == 1) {
                        getPinRequestList("SUCCESS");

                    } else if (statusType == 2) {
                        getPinRequestList("PENDING");

                    } else {
                        getPinRequestList("FAILED");

                    }

                }
            }
        });
    }

    private void getPinRequestList(String status) {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(PayOutHistory.this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("date_from", this.fromDate);
            jsonObject.addProperty("date_to", this.endDAte);
            jsonObject.addProperty("status", status);
            jsonObject.addProperty("trans_type", servicetype);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).myTransactionsHistroy(jsonObject).enqueue(new Callback<TransactionReportResponse>() {
                public void onResponse(Call<TransactionReportResponse> call, Response<TransactionReportResponse> response) {
                    progressDialog.dismiss();
                    pinsList.clear();
                    if (!((TransactionReportResponse) response.body()).isStatus()) {
                        Utitlity.getInstance().ShowMessageDialog(((TransactionReportResponse) response.body()).getStatusDesc(), PayOutHistory.this);
                    } else if (((TransactionReportResponse) response.body()).getResultList() != null) {
                        pinsList.addAll(((TransactionReportResponse) response.body()).getResultList());
                    }

                    StringBuilder sb = new StringBuilder();
                    sb.append(getResources().getString(R.string.rs));
                    sb.append(((TransactionReportResponse) response.body()).getSuccess());
                    txtAvailBalace.setText(sb);

                    StringBuilder sb1 = new StringBuilder();
                    sb1.append(getResources().getString(R.string.rs));
                    sb1.append(((TransactionReportResponse) response.body()).getFailed());
                    txtLockedBalance.setText(sb1);

                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(getResources().getString(R.string.rs));
                    sb2.append(((TransactionReportResponse) response.body()).getPending());
                    txtPendingBalance.setText(sb2);

                    adapterPinsList.notifyDataSetChanged();
                }

                public void onFailure(Call<TransactionReportResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /* access modifiers changed from: private */
    public void setRecyclerView() {
        mLayoutManager = new LinearLayoutManager(PayOutHistory.this);
        recyclerTransactionHistyr.setLayoutManager(mLayoutManager);
        this.adapterPinsList = new AdapterTransactions_Histery(this, pinsList,servicetype);
        this.recyclerTransactionHistyr.setAdapter(this.adapterPinsList);
    }

    private void setfromCaln() {
        this.date = new DatePickerDialog.OnDateSetListener() {
            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                myCalendar.set(1, year);
                myCalendar.set(2, monthOfYear);
                myCalendar.set(5, dayOfMonth);
                PayOutHistory transactionHistoryFragment = PayOutHistory.this;
                Utitlity instance = Utitlity.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(String.valueOf(dayOfMonth));
                sb.append("-");
                sb.append(String.valueOf(monthOfYear + 1));
                sb.append("-");
                sb.append(year);
                transactionHistoryFragment.fromDate = instance.updateLabel(sb.toString());
                txtFromDAte.setText(fromDate);
            }
        };
    }

    private void setToCaln() {
        this.dateEnd = new DatePickerDialog.OnDateSetListener() {
            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                myCalendarEnd.set(1, year);
                myCalendarEnd.set(2, monthOfYear);
                myCalendarEnd.set(5, dayOfMonth);
                PayOutHistory transactionHistoryFragment = PayOutHistory.this;
                Utitlity instance = Utitlity.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(String.valueOf(dayOfMonth));
                sb.append("-");
                sb.append(String.valueOf(monthOfYear + 1));
                sb.append("-");
                sb.append(year);
                transactionHistoryFragment.endDAte = instance.updateLabel(sb.toString());
                txtEndTate.setText(endDAte);
            }
        };
    }

  /*  @Override
    public void checkstatus(int position) {
        callAPItocheckStatus(pinsList.get(position).getTransactionID(), position);
    }

    @Override
    public void printInvoice(int position) {
        callAPItoInvoice(pinsList.get(position).getTransactionID());
    }*/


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
}