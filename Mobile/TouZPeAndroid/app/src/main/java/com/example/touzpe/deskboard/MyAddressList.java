package com.example.touzpe.deskboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterMyAddress;
import com.example.touzpe.authScreen.LoginScreen;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.MyAddressResponseModel;
import com.smartpay.web_service.model.address_list;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyAddressList extends AppCompatActivity {
    //define the toolbar
    private TextView tvtitle;
    private ImageView ivBack, ivAdd;
    //define the recyclerview for
    private RecyclerView myAddressView;
    AdapterMyAddress adapterMyAddress;
    PrefManager prefManager;
    public boolean flag = true;
    LinearLayoutManager mLayoutManager;
    public List<address_list> pinsList = new ArrayList();
    public ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_address_list);
        init();
    }
    private void init() {
        prefManager = new PrefManager(this);
        ivAdd = findViewById(R.id.ivAdd);
        ivBack = findViewById(R.id.iv_back);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
        tvtitle = findViewById(R.id.tv_titile);
        myAddressView = findViewById(R.id.recyclerviewAddress);
        ivAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MyAddressList.this, LoginScreen.class));
            }
        });

        ivAdd.setVisibility(View.VISIBLE);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        tvtitle.setText("My Address");


    }

    private void myAddressList() {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).addressList(jsonObject).enqueue(new Callback<MyAddressResponseModel>() {
                public void onResponse(Call<MyAddressResponseModel> call, Response<MyAddressResponseModel> response) {
                    progressDialog.dismiss();
                    pinsList.clear();
                    if (response.body().getStatus() == true) {

                        pinsList.clear();

                        if (!((MyAddressResponseModel) response.body()).getStatus()) {
                            Utitlity.getInstance().showSnackBar(((MyAddressResponseModel) response.body()).getStatusDesc(), MyAddressList.this);
                        } else if (((MyAddressResponseModel) response.body()).getResult() != null) {
                            pinsList.addAll(((MyAddressResponseModel) response.body()).getResult());

                            setRecyclerView();
                        }
                    }

                    // adapterPinsList.notifyDataSetChanged();
                }

                public void onFailure(Call<MyAddressResponseModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    @Override
    protected void onStart() {
        myAddressList();
        super.onStart();
    }

    /* access modifiers changed from: private */
    public void setRecyclerView() {
        mLayoutManager = new LinearLayoutManager(this);
        myAddressView.setLayoutManager(mLayoutManager);
        adapterMyAddress = new AdapterMyAddress(MyAddressList.this, pinsList);
        this.myAddressView.setAdapter(this.adapterMyAddress);
    }

    public void onPressVerifyButton(String addressId) {
        deleteAlert(addressId);
    }

    public void onPressSetDefuaultAddress(String addressId) {
        setDefultAddress(addressId);
    }

    private void deleteAlert(String addressId) {

        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.rowdeletealert);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView retryTv = dialog.findViewById(R.id.retryTv);
        TextView cancelTv = dialog.findViewById(R.id.cancelTv);
        TextView messageTV = dialog.findViewById(R.id.tv_message);
        messageTV.setText("Are You Sure? You Want to Delete this Address?");

        retryTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();

                deleteAddress(addressId);
                //  checkConnection();
            }
        });

        cancelTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();

            }
        });
    }


    private void setDefultAddress(String addressId) {

        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.rowdeletealert);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView retryTv = dialog.findViewById(R.id.retryTv);
        ImageView ivDefaultMessage = dialog.findViewById(R.id.iv_check);
        TextView cancelTv = dialog.findViewById(R.id.cancelTv);
        TextView messageTV = dialog.findViewById(R.id.tv_message);
        messageTV.setText("Are You Sure? You Want to Set this Address as Default?");

        ivDefaultMessage.setImageResource(R.drawable.iv_green_check);
        retryTv.setText("Set Default");

        retryTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();

                setDefultAddressAPI(addressId);
            }
        });

        cancelTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();

            }
        });
    }

    private void deleteAddress(String addressId) {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("address_id", addressId);
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).deleteAddress(jsonObject).enqueue(new Callback<MyAddressResponseModel>() {
                public void onResponse(Call<MyAddressResponseModel> call, Response<MyAddressResponseModel> response) {
                    progressDialog.dismiss();

                    if (response.body().getStatus() == true) {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), MyAddressList.this);
                        myAddressList();


                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), MyAddressList.this);
                    }

                    // adapterPinsList.notifyDataSetChanged();
                }

                public void onFailure(Call<MyAddressResponseModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();

        }
    }


    private void setDefultAddressAPI(String addressId) {
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("address_id", addressId);
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("isdefault", true);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).setDefaultAddress(jsonObject).enqueue(new Callback<MyAddressResponseModel>() {
                public void onResponse(Call<MyAddressResponseModel> call, Response<MyAddressResponseModel> response) {
                    progressDialog.dismiss();

                    if (response.body().getStatus() == true) {

                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), MyAddressList.this);

                        myAddressList();

//                        if (!((MyAddressResponseModel) response.body()).getStatus()) {
//                            Utitlity.getInstance().showSnackBar(((MyAddressResponseModel) response.body()).getStatusDesc(), MyAddressList.this);
//                        } else if (((MyAddressResponseModel) response.body()).getResult() != null) {
//                            pinsList.addAll(((MyAddressResponseModel) response.body()).getResult());
//
//                            setRecyclerView();
//                        }
                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), MyAddressList.this);
                    }

                    // adapterPinsList.notifyDataSetChanged();
                }

                public void onFailure(Call<MyAddressResponseModel> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
}