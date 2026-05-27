package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.ChangePasswordResponseModel;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangeMPIN extends AppCompatActivity {
    //define the all the editText
    private EditText etOldMPIN, etNewMPIN, etConfirmPIN;
    //hold the user data
    private String strnewMPIN, strOldMPIN, strConfirmMPIN;
    private Button btnChangeMPIN;
    public ProgressDialog progressDialog;
    public PrefManager prefManager;
    private TextView tvTitile;
    private ImageView ivBack;
    //define the forget mpin
    private TextView tvForgetMPIN;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_mpin);
        init();
    }

    private void init() {
        prefManager = new PrefManager(this);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        etOldMPIN = findViewById(R.id.etOldMPIN);
        ivBack = findViewById(R.id.iv_back);
        tvForgetMPIN = findViewById(R.id.tvForgetMPI);
        tvTitile = findViewById(R.id.tv_titile);
        etNewMPIN = findViewById(R.id.etNewMPIN);
        etConfirmPIN = findViewById(R.id.etConfirmPassword);
        btnChangeMPIN = findViewById(R.id.btnChangeMPIN);
        btnChangeMPIN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                valdiations();

            }
        });
        tvTitile.setText("Change MPIN");
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        tvForgetMPIN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // startActivity(new Intent(this, AlForgetMPIN));
                startActivity(new Intent(ChangeMPIN.this, ForgetMPINDEC.class));
            }
        });
    }

    private void valdiations() {
        strOldMPIN = etOldMPIN.getText().toString();
        strnewMPIN = etNewMPIN.getText().toString();
        strConfirmMPIN = etConfirmPIN.getText().toString();
        if (strOldMPIN.length() <= 5) {
            Utitlity.getInstance().showSnackBar("Please Enter Valid Old MPIN", this);

        } else if (strnewMPIN.length() <= 5) {
            Utitlity.getInstance().showSnackBar("Please Enter Valid New MPIN", this);

        } else if (strConfirmMPIN.length() <= 5) {
            Utitlity.getInstance().showSnackBar("Please Enter Valid Confirm MPIN", this);
        } else {
            changeMPIN();

        }
    }

    public void changeMPIN() {
        try {
            Utitlity.hideKeyboard(this);
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("mpin_old", strOldMPIN);
            jsonObject.addProperty("mpin_new", strnewMPIN);
            jsonObject.addProperty("mpin_confirm", strConfirmMPIN);
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).changeMPIN(jsonObject).enqueue(new Callback<ChangePasswordResponseModel>() {
                public void onResponse(Call<ChangePasswordResponseModel> call, Response<ChangePasswordResponseModel> response) {
                    progressDialog.dismiss();

                    if (response.body().isStatus() == true) {
                        showSuccessAlert(response.body().getStatusDesc());
                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), ChangeMPIN.this);
                    }
                }

                public void onFailure(Call<ChangePasswordResponseModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
            return;
        } catch (Exception e) {
            e.printStackTrace();
            this.progressDialog.dismiss();
            return;
        }
    }

    private void showSuccessAlert(String message) {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.success_dialog);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView successMessageTv = dialog.findViewById(R.id.tv_message);
        successMessageTv.setText("" + message);
        TextView tvOKay = dialog.findViewById(R.id.tv_okay);
        tvOKay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
                onBackPressed();
            }
        });


    }
}