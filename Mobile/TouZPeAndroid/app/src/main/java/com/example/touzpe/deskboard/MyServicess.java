package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterMyService;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.MyServicesResponseModel;
import com.smartpay.web_service.model.services_list;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyServicess extends AppCompatActivity {
    PrefManager prefManager;
    public ProgressDialog progressDialog;
    //define the toolbar
    private TextView tv_titile;
    private ImageView iv_back;
    AdapterMyService adapterPinsList;
    public boolean flag = true;
    LinearLayoutManager mLayoutManager;
    RecyclerView recyclerTransactionHistyr;
    public List<services_list> pinsList = new ArrayList();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_servicess);
        init();
    }

    private void init() {
        iv_back = findViewById(R.id.iv_back);
        tv_titile = findViewById(R.id.tv_titile);

        prefManager = new PrefManager(this);
        recyclerTransactionHistyr = (RecyclerView) findViewById(R.id.rcycler_transaHist);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        recyclerTransactionHistyr.setHasFixedSize(true);


        tv_titile.setText("My Available Services");
        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        getMyServices();
    }

    private void getMyServices() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).myServices(jsonObject).enqueue(new Callback<MyServicesResponseModel>() {
                public void onResponse(Call<MyServicesResponseModel> call, Response<MyServicesResponseModel> response) {
                    progressDialog.dismiss();

                    pinsList.clear();
                    if (response.body().getStatus() == true) {


                        if (!((MyServicesResponseModel) response.body()).getStatus()) {
                            Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), MyServicess.this);
                        } else if (((MyServicesResponseModel) response.body()).getServices_list() != null) {
                            pinsList.addAll(((MyServicesResponseModel) response.body()).getServices_list());
                            // Utitlity.getInstance().showSnackBar("" + response.body().getStatusDesc(), MyServicess.this);
                            setRecyclerView();
                        }


                    }

                }

                public void onFailure(Call<MyServicesResponseModel> call, Throwable t) {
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
        this.adapterPinsList = new AdapterMyService(this, pinsList);
        this.recyclerTransactionHistyr.setAdapter(this.adapterPinsList);
    }
}