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
import com.example.touzpe.adapter.AdapteroffersList;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.EndlessRecyclerScroll;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.GetNotificationListResponseBean;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyOffers extends AppCompatActivity {
    private RecyclerView myoffers;
    private ImageView ivBack;
    private TextView tvTitle;


    AdapteroffersList adapterNotificationList;

    LinearLayoutManager mLayoutManager;
    PrefManager prefManager;

    List<GetNotificationListResponseBean.offers_list> notifications_new_list;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_offers);
        bindview();
    }
    private void bindview(){
        prefManager = new PrefManager(this);
        ivBack = findViewById(R.id.iv_back);
        tvTitle= findViewById(R.id.tv_titile);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        tvTitle.setText("Offers");
        notifications_new_list = new ArrayList();
        myoffers = findViewById(R.id.recyclerviewMyoffers);
        getMyOffersList();
    }

    private void getMyOffersList() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(MyOffers.this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).myOfferPageLoad(jsonObject).enqueue(new Callback<GetNotificationListResponseBean>() {
                public void onResponse(Call<GetNotificationListResponseBean> call, Response<GetNotificationListResponseBean> response) {
                    progressDialog.dismiss();
                    if (response.body().getStatus() == true) {

                        notifications_new_list.addAll(((GetNotificationListResponseBean) response.body()).getOffersLists());
                        setRecyclerView();
                        setRecyclerScroll();


                    }else {
                       // Utitlity.getInstance().showSnackBar(response.body().(),this);
                    }

                }

                public void onFailure(Call<GetNotificationListResponseBean> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void setRecyclerView() {
        mLayoutManager = new LinearLayoutManager(MyOffers.this);
        myoffers.setLayoutManager(mLayoutManager);
        this.adapterNotificationList = new AdapteroffersList(this, notifications_new_list);
        this.myoffers.setAdapter(this.adapterNotificationList);
    }
    public void setRecyclerScroll() {
        this.mLayoutManager = new LinearLayoutManager(this);
        this.myoffers.setLayoutManager(this.mLayoutManager);
        this.myoffers.addOnScrollListener(new EndlessRecyclerScroll(this.mLayoutManager) {
            public void onLoadMore(int current_page) {
                // pageNo = current_page;
                //  getNotificationList(pageNo, false);
            }
        });
    }
}