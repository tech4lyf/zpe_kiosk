package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterNotificationList;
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

public class MyNotificationsList extends AppCompatActivity {

    public ProgressDialog progressDialog;
    private TextView tvtitle;
    private ImageView iv_back;
    public int pageNo = 1;
    public PrefManager prefManager;
    AdapterNotificationList adapterNotificationList;

    LinearLayoutManager mLayoutManager;
    private RelativeLayout noNotificationLayout;
    private RecyclerView rcyclerNotificationList;

    List<GetNotificationListResponseBean.DataBean> notificationList;
    List<GetNotificationListResponseBean.notify_list> notifications_new_list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_notifications_list);
        bindview();
    }
    private void bindview(){
        this.prefManager = new PrefManager(this);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        notificationList = new ArrayList();
        tvtitle = findViewById(R.id.tv_titile);
        iv_back=findViewById(R.id.iv_back);
        notifications_new_list = new ArrayList();
        noNotificationLayout = findViewById(R.id.noNotificationLayout);
        rcyclerNotificationList = findViewById(R.id.rcycler_notificationList);

        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        tvtitle.setText("Notifications");


        getNotificationList();
    }

    private void getNotificationList() {

        try {

            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            APIService apiService = (APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class);
            apiService.notiifcaitonsPageLoad(jsonObject).enqueue(new Callback<GetNotificationListResponseBean>() {
                public void onResponse(Call<GetNotificationListResponseBean> call, Response<GetNotificationListResponseBean> response) {
                    progressDialog.dismiss();
                    if (response.body() != null) {


                        // notifications_new_list.addAll(((GetNotificationListResponseBean) response.body().getNotifications();

                        if (response.body().getNotify_list().size() > 0) {
                            notifications_new_list.addAll(((GetNotificationListResponseBean) response.body()).getNotify_list());
                            setRecyclerView();
                            setRecyclerScroll();

                        }

                    }

                }

                public void onFailure(Call<GetNotificationListResponseBean> call, Throwable t) {
                    progressDialog.dismiss();

                }
            });
        } catch (Exception e) {
        }
    }
    public void setRecyclerView() {

        adapterNotificationList = new AdapterNotificationList(this, notifications_new_list);
        rcyclerNotificationList.setAdapter(adapterNotificationList);
        //  adapterNotificationList.setListner(this);
        noNotificationLayout.setVisibility(View.GONE);
    }


    /* access modifiers changed from: private */
    public void setRecyclerScroll() {
        this.mLayoutManager = new LinearLayoutManager(this);
        this.rcyclerNotificationList.setLayoutManager(this.mLayoutManager);
        this.rcyclerNotificationList.addOnScrollListener(new EndlessRecyclerScroll(this.mLayoutManager) {
            public void onLoadMore(int current_page) {
                pageNo = current_page;
                //  getNotificationList(pageNo, false);
            }
        });
    }
}