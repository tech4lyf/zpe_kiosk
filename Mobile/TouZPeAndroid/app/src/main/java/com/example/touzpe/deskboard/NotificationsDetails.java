package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.GetNotificationListResponseBean;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NotificationsDetails extends AppCompatActivity {
    public PrefManager prefManager;
    private TextView tvTitle;
    private ImageView ivBack;
    /* access modifiers changed from: private */

    private String news_id;
    private String nofiType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications_details);
        bindView();
    }

    private void bindView() {
        prefManager = new PrefManager(this);
        Intent intent = getIntent();
        if (intent != null) {
            news_id = intent.getStringExtra("ID");
            nofiType= intent.getStringExtra("notiftype");
        }



        tvTitle =findViewById(R.id.tv_titile);
        ivBack = findViewById(R.id.iv_back);

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        tvTitle.setText("Notifications Details");
        get_notifications_details(news_id);
    }

    private void get_notifications_details(String news_id) {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("notify_id", news_id);
            jsonObject.addProperty("notify_type", nofiType);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).notificationsDetails(jsonObject).enqueue(new Callback<GetNotificationListResponseBean>() {
                @SuppressLint("ResourceAsColor")
                public void onResponse(Call<GetNotificationListResponseBean> call, Response<GetNotificationListResponseBean> response) {
                    progressDialog.dismiss();

                    GetNotificationListResponseBean notifications_detials = (GetNotificationListResponseBean) response.body();
//
                    if (response.body().getStatus()== true) {
                        TextView titleTextView = findViewById(R.id.txtPFName);
                        TextView typeTextView = findViewById(R.id.txtCommission);
                        TextView detailsTextView = findViewById(R.id.termsTv);
                        TextView dateTextView = findViewById(R.id.txtValid);

                        titleTextView.setText(response.body().getNotify_title());
                        typeTextView.setText(response.body().getNotify_type());
                        detailsTextView.setText(response.body().getNotify_details());
                        dateTextView.setText(response.body().getNotify_date());




                    }

                }

                public void onFailure(Call<GetNotificationListResponseBean> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
    }
}