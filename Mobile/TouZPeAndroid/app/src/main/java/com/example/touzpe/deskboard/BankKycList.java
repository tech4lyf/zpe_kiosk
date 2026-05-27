package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterInstruction;
import com.example.touzpe.adapter.AdapterMyBankList;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.KycResponseModel;
import com.smartpay.web_service.model.mybank_list;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BankKycList extends AppCompatActivity {
    //define the toolbar
    private TextView tv_titile;
    private ImageView iv_back;
    private ImageView ivAdd;

    AdapterInstruction adapterKycInStractions;

    AdapterMyBankList adapterPinsList;
    PrefManager prefManager;
    public boolean flag = true;
    LinearLayoutManager mLayoutManager;
    RecyclerView recyclerTransactionHistyr;
    public List<mybank_list> pinsList = new ArrayList();
    public ProgressDialog progressDialog;

    private RecyclerView recyclerViewInstractions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bank_kyc_list);
        init();
    }

    private void init() {
        prefManager = new PrefManager(this);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        iv_back = findViewById(R.id.iv_back);
        tv_titile = findViewById(R.id.tv_titile);
        ivAdd = findViewById(R.id.ivAdd);
        recyclerViewInstractions = findViewById(R.id.recyclerviewInstractions);


        prefManager = new PrefManager(this);
        recyclerTransactionHistyr = (RecyclerView) findViewById(R.id.rcycler_transaHist);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        recyclerTransactionHistyr.setHasFixedSize(true);
        tv_titile.setText("Bank Account Verification");
        ivAdd.setVisibility(View.VISIBLE);

        ivAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(BankKycList.this, AddBank.class));


            }
        });


        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

    }




    private void marginINdex() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).getBankList(jsonObject).enqueue(new Callback<KycResponseModel>() {
                public void onResponse(Call<KycResponseModel> call, Response<KycResponseModel> response) {
                    progressDialog.dismiss();
                    pinsList.clear();
                    if (response.body().getStatus() == true) {


                        //setRecyclerView();

                        recyclerViewInstractions.setLayoutManager(new LinearLayoutManager(BankKycList.this));
                        AdapterInstruction adapterInstruction = new AdapterInstruction(BankKycList.this, response.body().getInstructions_list());
                        recyclerViewInstractions.setAdapter(adapterInstruction);


                        if (!((KycResponseModel) response.body()).getStatus()) {
                            // Utitlity.getInstance().showSnackBar(((KycResponseModel) response.body()).getStatusDesc(), BankKycList.this);
                        } else if (((KycResponseModel) response.body()).getMybank_list() != null) {
                            pinsList.addAll(((KycResponseModel) response.body()).getMybank_list());
                            setRecyclerView();


                        }
                    }

                    // adapterPinsList.notifyDataSetChanged();
                }

                public void onFailure(Call<KycResponseModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();

        }
    }


    /* access modifiers changed from: private */
    public void setRecyclerView() {
        mLayoutManager = new LinearLayoutManager(this);
        recyclerTransactionHistyr.setLayoutManager(mLayoutManager);
        this.adapterPinsList = new AdapterMyBankList(this, pinsList);
        this.recyclerTransactionHistyr.setAdapter(this.adapterPinsList);
    }

    @Override
    protected void onStart() {
        marginINdex();
        super.onStart();
    }
}