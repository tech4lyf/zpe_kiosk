package com.example.touzpe.deskboard;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.DialogClickListner;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.wallet.MyWalletStatment;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.BillersResponse;
import com.google.gson.JsonObject;
import com.smartpay.web_service.model.MyAddressResponseModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AmountTransafer extends AppCompatActivity {

    EditText etMobileNumber,etUser_mobile, etUserName, etAmount, etMPIN;
    AppCompatButton btnUpdate, btnSendMoney;
    PrefManager prefManager;
    LinearLayout layoutMobileView;
    LinearLayout layoutCharges;
    String mobileNumber="";
    ImageView iv_back;
    TextView tv_titile, txtWalletBalance;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_amount_transafer);
        init();
    }
    private void  init(){
        etMobileNumber = findViewById(R.id.etMobileNumber);
        iv_back = findViewById(R.id.iv_back);
        prefManager = new PrefManager(this);
        btnUpdate = findViewById(R.id.btnUpdate);
        layoutMobileView = findViewById(R.id.layoutMobileView);
        layoutCharges = findViewById(R.id.layoutCharges);
        etUser_mobile = findViewById(R.id.etUser_mobile);
        etUserName = findViewById(R.id.etUserName);
        etAmount = findViewById(R.id.etAmount);
        btnSendMoney = findViewById(R.id.btnSendMoney);
        txtWalletBalance = findViewById(R.id.tvWalletBalance);
        etMPIN = findViewById(R.id.etMPIN);
        tv_titile = findViewById(R.id.tv_titile);




        etMobileNumber.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                int DRAWABLE_RIGHT = 2;

                if (event.getAction() == MotionEvent.ACTION_UP) {
                    if (event.getRawX() >= (etMobileNumber.getRight() - etMobileNumber.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                        // Handle the click on the drawable end here
                        onDrawableEndClick();
                        return true;
                    }
                }
                return false;
            }
        });




        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        tv_titile.setText("Wallet to Wallet Transfer");

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mobileNumber=etMobileNumber.getText().toString();
                if (mobileNumber==""){
                    Utitlity.getInstance().showSnackBar("Please Enter Mobile Number", AmountTransafer.this);
                }else if (mobileNumber.length() <= 9){
                    Utitlity.getInstance().showSnackBar("Please Enter Valid Number", AmountTransafer.this);

                }else {
                    getUserDetails();

                }

            }
        });
        btnSendMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mpin = etMPIN.getText().toString();
                String amount = etAmount.getText().toString();

                 if (amount.length()<=1){
                    Utitlity.getInstance().showSnackBar("Please Enter Amount", AmountTransafer.this);


                }else if (mpin== ""){
                    Utitlity.getInstance().showSnackBar("Please Enter Mpin", AmountTransafer.this);
                }else if(mpin.length() <=5){
                    Utitlity.getInstance().showSnackBar("Please Enter Valid Mpin", AmountTransafer.this);
                }else {
                    Utitlity.hideKeyboard(AmountTransafer.this);
                    sendMoney();

                }


            }
        });

    }
    private void onDrawableEndClick() {
        try {
            if (ActivityCompat.checkSelfPermission(this, "android.permission.READ_CONTACTS") != 0) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_CONTACTS"}, 0);
            } else {
                callIntentContactBook();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private void callIntentContactBook() {
        try {
            startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), 12);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @SuppressLint("Range")
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        String contacut;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 0) {
            if (requestCode == 12 && resultCode == -1) {
                try {
                    Cursor c = this.managedQuery(data.getData(), null, null, null, null);
                    if (c.moveToFirst()) {
                        String id = c.getString(c.getColumnIndexOrThrow("_id"));
                        if (c.getString(c.getColumnIndex("has_phone_number")).equalsIgnoreCase("1")) {
                            ContentResolver contentResolver = this.getContentResolver();
                            Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
                            StringBuilder sb = new StringBuilder();
                            sb.append("contact_id = ");
                            sb.append(id);
                            Cursor phones = contentResolver.query(uri, null, sb.toString(), null, null);
                            phones.moveToFirst();
                            String str = "";
                            this.mobileNumber = phones.getString(phones.getColumnIndex("data1"));
                            if (this.mobileNumber.startsWith("0")) {
                                contacut = this.mobileNumber.substring(1).replaceAll(" ", "");
                            } else if (this.mobileNumber.startsWith("+")) {
                                contacut = this.mobileNumber.substring(3);
                            } else {
                                contacut = this.mobileNumber;
                            }
                            contacut = contacut.replace(" ", "");
                            contacut = contacut.replace("-", "");
                            this.etMobileNumber.setText(contacut);
                        }
                        c.getString(c.getColumnIndex("display_name"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (-1 == resultCode) {
            new Bundle();
            Bundle bundle = data.getExtras();
            if (bundle != null && bundle.containsKey("rechAmt")) {
//                this.edtAmt.setText(bundle.getString("rechAmt"));
               // Utitlity.getInstance().showSnackBar("the contract number isisisisi",this);
            }
        }
    }

    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 0) {
            return;
        }
        if (grantResults.length == 1 && grantResults[0] == 0) {
            callIntentContactBook();
        } else {
            Utitlity.getInstance().ShowDialogNoCancable(this, "Alert..!", "Ok", "Please allow permission after choose contact. \n Thank Your...!", new DialogClickListner() {
                public void onDialogClick(boolean isClick) {
                }
            });
        }
    }




    private void getUserDetails(){
        try {
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("transfer_user_mobile", mobileNumber);

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).amountTranfercheck(jsonObject).enqueue(new Callback<BillersResponse>() {
                public void onResponse(Call<BillersResponse> call, Response<BillersResponse> response) {
                    progressDialog.dismiss();

                    if (response.body().isStatus() == true) {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), AmountTransafer.this);
                        layoutMobileView.setVisibility(View.GONE);

                        layoutCharges.setVisibility(View.VISIBLE);
                        etUser_mobile.setText(""+response.body().getTransfer_user_details().getUser_mobile());
                        etUserName.setText(""+response.body().getTransfer_user_details().getUser_name());
                        txtWalletBalance.setText("Main Wallet Balance "+getResources().getString(R.string.rs)+" "+response.body().getUser_balance().getBalance_main());


                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), AmountTransafer.this);
                        layoutMobileView.setVisibility(View.VISIBLE);
                        layoutCharges.setVisibility(View.GONE);
                    }

                    // adapterPinsList.notifyDataSetChanged();
                }

                public void onFailure(Call<BillersResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();

        }
    }





    private void sendMoney(){
        try {
            Utitlity.hideKeyboard(this);
            final ProgressDialog progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
            progressDialog.show();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("session_token", prefManager.getString(Constants.userID));
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("transfer_user_mobile", mobileNumber);
            jsonObject.addProperty("transfer_amount", etAmount.getText().toString());
            jsonObject.addProperty("transfer_amount", etAmount.getText().toString());
            jsonObject.addProperty("user_mpin", etMPIN.getText().toString());

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).sendMoney(jsonObject).enqueue(new Callback<BillersResponse>() {
                public void onResponse(Call<BillersResponse> call, Response<BillersResponse> response) {
                    progressDialog.dismiss();

                    if (response.body().isStatus() == true) {
//                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), AmountTransafer.this);
//                        onBackPressed();
                        showSuccessAlert(response.body().getStatusDesc());
//                        finish();



                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), AmountTransafer.this);
                    }

                }

                public void onFailure(Call<BillersResponse> call, Throwable t) {
                    progressDialog.dismiss();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
    private void showSuccessAlert(String message) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.row_rigisterdilogpopup);
        dialog.getWindow().setLayout(
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.WRAP_CONTENT
        );
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView tvMessage = dialog.findViewById(R.id.tvContant);
        TextView tvGotoHome = dialog.findViewById(R.id.btnRegister);
        tvMessage.setText("" + message);

        tvGotoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                Intent intent = new Intent(AmountTransafer.this, MyWalletStatment.class);
                startActivity(intent);

            }
        });
    }

}