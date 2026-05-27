package com.example.touzpe.authScreen;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.touzpe.R;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.PrefManager;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.APIService;
import com.example.touzpe.web_service.RetrofitBuilder;
import com.example.touzpe.web_service.model.UserId_Varify_responseModel;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.gson.JsonObject;

import java.text.DecimalFormat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserRegistractionsActivtity extends AppCompatActivity {
    private Context context;


    int PERMISSION_ID = 44;
    private String userLong;

    FusedLocationProviderClient mFusedLocationClient;

    private String userlat;


    private String userMacAddress;

    private AppCompatButton btnRegistractions;
    public ProgressDialog progressDialog;
    public PrefManager prefManager;
    public EditText etFirstName, etLastName, etFatherName, etMobileNumber, etUserEmail, etAadharNumber, etPinCode,etMPIN;
    private String userFastName, userLastName, userFatherName, userMobileNumber, userEmailAddress, aadharCardNumber, pinCode, mpin;
    private TextView tvSignup;
    private CheckBox checkbox;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_registractions_activtity);
        try {

            mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

            WifiManager wifiMgr = (WifiManager) getApplicationContext().getSystemService(WIFI_SERVICE);
            WifiInfo wifiInfo = wifiMgr.getConnectionInfo();
            final String MAC_ADDRESS = wifiInfo.getMacAddress();
            // Utitlity.getInstance().showSnackBar("the mac Address is issisis"+MAC_ADDRESS, UserLoginScreen.this);

            userMacAddress = MAC_ADDRESS;
        } catch (Exception e) {
            e.printStackTrace();
        }
        init();
    }

    private void init() {
        btnRegistractions = findViewById(R.id.btnRegister);
        etFirstName = findViewById(R.id.etName);
        checkbox = findViewById(R.id.checkbox);
        tvSignup = findViewById(R.id.tvSignup);
        etLastName = findViewById(R.id.etLastName);
        etFatherName = findViewById(R.id.etFatherName);
        etMobileNumber = findViewById(R.id.etMobileNumber);
        etUserEmail = findViewById(R.id.etUserEmail);
        etAadharNumber = findViewById(R.id.etAadharNumber);
        etMPIN = findViewById(R.id.etMPIN);
        etPinCode = findViewById(R.id.etPinCode);
        checkbox = findViewById(R.id.checkbox);
        prefManager = new PrefManager(this);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);
//        tvSignup.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                ();
//            }
//        });

        tvSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        btnRegistractions.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View view) {
                userFastName = etFirstName.getText().toString().trim();
                userLastName = etLastName.getText().toString().trim();
                userMobileNumber = etMobileNumber.getText().toString().trim();
                userFatherName = etFatherName.getText().toString().trim();
                userEmailAddress = etUserEmail.getText().toString().trim();
                aadharCardNumber = etAadharNumber.getText().toString().trim();
                pinCode = etPinCode.getText().toString().trim();
                mpin = etMPIN.getText().toString().trim();

                if (userFastName.length() < 2) {
                    Utitlity.getInstance().showSnackBar("Please Enter First Name", UserRegistractionsActivtity.this);
                } else if (userLastName.length() <= 1) {
                    Utitlity.getInstance().showSnackBar("Please Enter Last Name", UserRegistractionsActivtity.this);
                } else if (false) {
                    Utitlity.getInstance().showSnackBar("Please Enter Father Name", UserRegistractionsActivtity.this);
                } else if (userMobileNumber.length() <= 9) {
                    Utitlity.getInstance().showSnackBar("Please Enter Valid Mobile Number", UserRegistractionsActivtity.this);
                } else if (userEmailAddress.length() <= 4) {
                    Utitlity.getInstance().showSnackBar("Please Enter Valid Email Address", UserRegistractionsActivtity.this);

                } else  if (aadharCardNumber.length()<=11){
                    Utitlity.getInstance().showSnackBar("Please Enter Valid Aadhar Number", UserRegistractionsActivtity.this);


                }else  if (pinCode.length()<=4){
                    Utitlity.getInstance().showSnackBar("Please Enter Valid PIN Code", UserRegistractionsActivtity.this);


                }else  if (mpin.length()<=5){
                    Utitlity.getInstance().showSnackBar("Please Enter Valid MPIN", UserRegistractionsActivtity.this);


                }else if (!checkbox.isChecked()) {
                    Utitlity.getInstance().showSnackBar("Please Accept Terms & Conditions", UserRegistractionsActivtity.this);

                }
                else {


                    LocationManager locationManager = (LocationManager) getSystemService(context.LOCATION_SERVICE);
                    boolean isLocationEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                            locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);

                    if (isLocationEnabled) {
                        user_registractions();

                    } else {
                        Utitlity.getInstance().showSnackBar("Please Trun On Location", UserRegistractionsActivtity.this);
                    }
                    //  user_registractions();

                }


            }
        });

    }

    public void user_registractions() {
        try {

            Utitlity.hideKeyboard(this);
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("user_firstname", userFastName);
            jsonObject.addProperty("user_lastname", userLastName);
            jsonObject.addProperty("user_mobile", userMobileNumber);
            jsonObject.addProperty("user_emailid", userEmailAddress);
            jsonObject.addProperty("mac_address", userMacAddress);
            jsonObject.addProperty("user_aadhaarno", aadharCardNumber);
            jsonObject.addProperty("user_pincode", pinCode);
            jsonObject.addProperty("user_mpin", mpin);
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("latitude", prefManager.getLatitude());
            jsonObject.addProperty("longitude", prefManager.getLongitude());

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).registraction_user(jsonObject).enqueue(new Callback<UserId_Varify_responseModel>() {
                public void onResponse(Call<UserId_Varify_responseModel> call, Response<UserId_Varify_responseModel> response) {
                    progressDialog.dismiss();

                    if (response.body().isStatus() == true) {

                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), UserRegistractionsActivtity.this);

                        startActivity(new Intent(UserRegistractionsActivtity.this, OTPVerificationScreen.class).putExtra("requestId", response.body().getRequestid()).putExtra("validSecond", response.body().getValidseconds())
                                .putExtra("firstName", userFastName).putExtra("lastName", userLastName).putExtra("fatherName", userFatherName).putExtra("mobileNumber", userMobileNumber).putExtra("userEmail", userEmailAddress).putExtra("aadharNumber", aadharCardNumber).putExtra("pinCode", pinCode).putExtra("mpin",mpin));


                        finish();
                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), UserRegistractionsActivtity.this);
                    }
                }

                public void onFailure(Call<UserId_Varify_responseModel> call, Throwable t) {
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

    private void getLastLocation() {
        // check if permissions are given
        if (checkPermissions()) {

            // check if location is enabled
            if (isLocationEnabled()) {

                // getting last
                // location from
                // FusedLocationClient
                // object
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    // TODO: Consider calling
                    //    ActivityCompat#requestPermissions
                    // here to request the missing permissions, and then overriding
                    //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                    //                                          int[] grantResults)
                    // to handle the case where the user grants the permission. See the documentation
                    // for ActivityCompat#requestPermissions for more details.
                    return;
                }
                mFusedLocationClient.getLastLocation().addOnCompleteListener(new OnCompleteListener<Location>() {
                    @Override
                    public void onComplete(@NonNull Task<Location> task) {
                        Location location = task.getResult();
                        if (location == null) {
                            requestNewLocationData();
                        } else {
                            //  Utitlity.getInstance().showSnackBar("The locations isis "+location.getLongitude(), UserLoginScreen.this);


                            try {
                                // Utitlity.getInstance().showSnackBar("the lat or long isisis "+prefManager.getLongitude(), UserRegistractionsActivtity.this);
                                prefManager.setLatitude(new DecimalFormat("#.####").format(location.getLatitude()));
                                prefManager.setLongitude(new DecimalFormat("#.####").format(location.getLongitude()));
                                userlat = String.valueOf(location.getLatitude());
                                userLong = String.valueOf(location.getLongitude());
                            } catch (ArithmeticException e) {
                                // Handle the specific exception (ArithmeticException in this case)
                                Log.e("MainActivity", "Exception caught: " + e.getMessage());
                            } catch (Exception e) {
                                // Handle a more general exception (Exception) if needed
                                Log.e("MainActivity", "General exception caught: " + e.getMessage());
                            } finally {
                                // Code that will be executed whether an exception occurred or not
                                Log.d("MainActivity", "Finally block executed");
                            }


                        }
                    }
                });
            } else {
                Toast.makeText(this, "Please turn on" + " your location...", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                startActivity(intent);
            }
        } else {
            // if permissions aren't available,
            // request for permissions
            requestPermissions();
        }
    }

    private void requestNewLocationData() {

        // Initializing LocationRequest
        // object with appropriate methods
        LocationRequest mLocationRequest = new LocationRequest();
        mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        mLocationRequest.setInterval(5);
        mLocationRequest.setFastestInterval(0);
        mLocationRequest.setNumUpdates(1);

        // setting LocationRequest
        // on FusedLocationClient
        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        mFusedLocationClient.requestLocationUpdates(mLocationRequest, mLocationCallback, Looper.myLooper());
    }

    private LocationCallback mLocationCallback = new LocationCallback() {

        @Override
        public void onLocationResult(LocationResult locationResult) {
            Location mLastLocation = locationResult.getLastLocation();

            prefManager.setLatitude( new DecimalFormat("#.####").format(mLastLocation.getLatitude()));
            prefManager.setLongitude(new DecimalFormat("#.####").format(mLastLocation.getLongitude()));
            userlat= String.valueOf(mLastLocation.getLatitude());
            userLong = String.valueOf(mLastLocation.getLongitude());

        }
    };

    // method to check for permissions
    private boolean checkPermissions() {
        return ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;

        // If we want background location
        // on Android 10.0 and higher,
        // use:
        // ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_BACKGROUND_LOCATION) == PackageManager.PERMISSION_GRANTED
    }

    // method to request for permissions
    private void requestPermissions() {
        ActivityCompat.requestPermissions(this, new String[]{
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION}, PERMISSION_ID);
    }

    // method to check
    // if location is enabled
    private boolean isLocationEnabled() {
        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) || locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    // If everything is alright then
    @Override
    public void
    onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSION_ID) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getLastLocation();
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (checkPermissions()) {
            getLastLocation();
        }
    }
}