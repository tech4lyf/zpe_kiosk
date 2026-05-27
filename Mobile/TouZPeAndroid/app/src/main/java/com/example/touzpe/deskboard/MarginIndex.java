package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterMarginIndex;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.MarginIndexResponseModel;
import com.smartpay.web_service.model.margin_list;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MarginIndex extends AppCompatActivity {


    //define the toolbar
    private TextView tv_titile;
    private ImageView iv_back;

    AdapterMarginIndex adapterPinsList;
    PrefManager prefManager;
    public boolean flag = true;
    LinearLayoutManager mLayoutManager;
    RecyclerView recyclerTransactionHistyr;
    public List<margin_list> pinsList = new ArrayList();
    public ProgressDialog progressDialog;

    private EditText etSearch;
    private TextView tvSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_margin_index);
        init();
    }


    private void init() {
        iv_back = findViewById(R.id.iv_back);
        tv_titile = findViewById(R.id.tv_titile);
        etSearch = findViewById(R.id.etSearch);
        tvSearch = findViewById(R.id.tvSearch);

        prefManager = new PrefManager(this);
        this.recyclerTransactionHistyr = (RecyclerView) findViewById(R.id.rcycler_transaHist);
        this.progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        this.recyclerTransactionHistyr.setHasFixedSize(true);
        setRecyclerView();

        tvSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // filter(etSearch.getText().toString());
            }
        });

        tv_titile.setText("Commission/Charges");
        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        marginINdex();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

                filter(s.toString());
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });

    }


    private void marginINdex() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).marginIndex(jsonObject).enqueue(new Callback<MarginIndexResponseModel>() {
                public void onResponse(Call<MarginIndexResponseModel> call, Response<MarginIndexResponseModel> response) {

                    pinsList.clear();
                    if (response.body().getStatus() == true) {




                        if (!((MarginIndexResponseModel) response.body()).getStatus()) {
                            Utitlity.getInstance().showSnackBar(((MarginIndexResponseModel) response.body()).getStatusDesc(), MarginIndex.this);
                        } else if (((MarginIndexResponseModel) response.body()).getResult() != null) {
                            pinsList.addAll(((MarginIndexResponseModel) response.body()).getResult());
                        }

                    }

                    adapterPinsList.notifyDataSetChanged();
                    progressDialog.dismiss();
                }

                public void onFailure(Call<MarginIndexResponseModel> call, Throwable t) {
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
        this.adapterPinsList = new AdapterMarginIndex(this, pinsList);
        this.recyclerTransactionHistyr.setAdapter(this.adapterPinsList);
    }


    private void filter(String text) {


        List<margin_list> filteredList = new ArrayList<>();

        for (margin_list item : pinsList) {
            if (item.getServiceProvider().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }

        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No Data Found..", Toast.LENGTH_SHORT).show();
        }

        mLayoutManager = new LinearLayoutManager(this);
        recyclerTransactionHistyr.setLayoutManager(mLayoutManager);
        this.adapterPinsList = new AdapterMarginIndex(this, filteredList);
        this.recyclerTransactionHistyr.setAdapter(this.adapterPinsList);
    }
}