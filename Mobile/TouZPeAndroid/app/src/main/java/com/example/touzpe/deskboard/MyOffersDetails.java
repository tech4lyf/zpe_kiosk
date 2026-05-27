package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.GetNotificationListResponseBean;
import com.google.gson.JsonObject;
import com.squareup.picasso.Picasso;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyOffersDetails extends AppCompatActivity {
    PrefManager prefManager;
    String offersId;
    private ImageView offerImageView;
    private TextView offerTitleTextView;
    private TextView offerDescriptionTextView;
    private TextView offerTermsTextView;
    private TextView termsTextView, tvTitle;
    private ImageView ivBack;
    private  TextView offerCodeTextView;
    private TextView validToTextView;


    private ImageView imageIv;
    private TextView txtValid;
    private TextView txtPFName;
    private TextView txtCode;
    private TextView txtCommission;
    private TextView termsTv;
    private CardView codeCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_offers_details);
        bindview();
    }
    private void bindview(){
        prefManager = new PrefManager(this);
        imageIv = findViewById(R.id.imageIv);
        ivBack=findViewById(R.id.iv_back);
        tvTitle=findViewById(R.id.tv_titile);
        txtValid = findViewById(R.id.txtValid);
        txtPFName = findViewById(R.id.txtPFName);
        txtCode = findViewById(R.id.txtCode);
        txtCommission = findViewById(R.id.txtCommission);
        termsTv = findViewById(R.id.termsTv);
        codeCard = findViewById(R.id.codeCard);

        codeCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String textToCopy = txtCode.getText().toString();
                copyToClipboard(textToCopy);
            }
        });




        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        tvTitle.setText("Offer Details ");



        Intent intent = getIntent();
        if (intent != null) {
            offersId = intent.getStringExtra("ID");
        }

        getMyOffersDetails();
    }
    private void copyToClipboard(String text) {
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService(this.CLIPBOARD_SERVICE);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied Text", text));
            Toast.makeText(this, "Text copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }


    private void getMyOffersDetails() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(MyOffersDetails.this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("offer_id", offersId);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).myOffersDetails(jsonObject).enqueue(new Callback<GetNotificationListResponseBean>() {
                public void onResponse(Call<GetNotificationListResponseBean> call, Response<GetNotificationListResponseBean> response) {
                    progressDialog.dismiss();
                    if (response.body().getStatus() == true) {
                        String offerImageURL = "https://your_offer_image_url.com";
                        String offerTitle = response.body().getOffer_title();
                        String offerDescription =response.body().getCommission();
                        String offerTerms = response.body().getOffer_tnc();
                        String offerCode = response.body().getOffer_code();
                        String offerValidAt = response.body().getValid_to();

                        // valid_to
                        txtValid.setText(""+response.body().getValid_to());
                        if (response.body().getValid_to().length() <=0){
                            txtValid.setVisibility(View.GONE);
                        }else {
                            txtValid.setVisibility(View.VISIBLE);
                        }

                        txtCode.setText(offerCode);
                        termsTv.setText(Html.fromHtml(offerTerms));
                        txtPFName.setText(offerTitle);

                        txtCommission.setText(response.body().getCommission());

                        if (response.body().getOffer_image() !=""){
                            Picasso
                                    .get()
                                    .load(response.body().getOffer_image())
                                    .fit().into(imageIv);

                        }else {


                        }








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
}