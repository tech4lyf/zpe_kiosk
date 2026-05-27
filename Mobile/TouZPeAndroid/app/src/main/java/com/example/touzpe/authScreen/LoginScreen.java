package com.example.touzpe.authScreen;

import androidx.annotation.NonNull;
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
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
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

import java.io.BufferedReader;
import java.io.FileReader;
import java.text.DecimalFormat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginScreen extends AppCompatActivity {
    AppCompatButton btnLogin;


    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private String userlat;

    private String userMacAddress;
    private String userLong;
    FusedLocationProviderClient mFusedLocationClient;
    int PERMISSION_ID = 44;
    private String mobileNumber;
    private TextView tvSignup, tvForgetPassword;
    private AppCompatButton btnlogin;
    private EditText etMobileNumber, etPassword;
    public ProgressDialog progressDialog;
    public PrefManager prefManager;
    private TextView tvForgetMPI;
    String password;

    DecimalFormat df = new DecimalFormat("#.0000");
    DecimalFormat longtude = new DecimalFormat("#.0000");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_screen);
        initi();
    }

    public void initi() {
//        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);


        prefManager = new PrefManager(this);
        tvSignup = findViewById(R.id.tvSignup);
        tvForgetPassword = findViewById(R.id.tvForgetPassword);
        etMobileNumber = findViewById(R.id.etMobileNumber);
        btnlogin = findViewById(R.id.btnLogin);
        tvForgetMPI = findViewById(R.id.tvForgetMPI);
        etPassword = findViewById(R.id.etNewMPIN);
        progressDialog = Utitlity.getInstance().getProgressDialog(this, Constants.p_dialog_mgs);

//        etMobileNumber.setText("");

        prefManager.setLatitude( new DecimalFormat("#.####").format(26.922070));
        prefManager.setLongitude(new DecimalFormat("#.####").format(75.778885));
        prefManager.setMacAddress("2:00:00:00:00");

        tvSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                 startActivity(new Intent(LoginScreen.this, UserRegistractionsActivtity.class));

            }
        });
//        getMac()

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mobileNumber = etMobileNumber.getText().toString();
                password = etPassword.getText().toString();
                if (mobileNumber.length() <= 9) {
                    Utitlity.getInstance().showSnackBar("Please Enter Mobile Number", LoginScreen.this);
                } else if (false) {
                    Utitlity.getInstance().showSnackBar("Password Must be Greater than 6 characters ", LoginScreen.this);
                } else {

                    if (true) {

                        // Utitlity.getInstance().showSnackBar("lat "+prefManager.getLatitude(),LoginScreen.this);
                        //  Utitlity.getInstance().showSnackBar(" login "+prefManager.getLatitude(),LoginScreen.this);
                        userLogin();

                    } else {
                        Utitlity.getInstance().showSnackBar("Please Trun On Location", LoginScreen.this);
                    }


                }

            }
        });
        tvForgetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginScreen.this, ForgetMPIN.class));
            }
        });
        tvForgetMPI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // startActivity(new Intent(LoginScreen.this, ForgetMPIN.class));
            }
        });
    }


    void getMac() {
        String macAddrs = "Not able to read the MAC address";
        try {
            BufferedReader br = new BufferedReader(new FileReader("/sys/class/net/eth0/address"));
            macAddrs = br.readLine().toUpperCase();
            Log.e("MAC::", macAddrs);

            userMacAddress = macAddrs;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private void getmacAddress() {
        WifiManager wifiManager = (WifiManager) this.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
        WifiInfo wifiInfo = wifiManager.getConnectionInfo();

        // Get the MAC address
        userMacAddress = wifiInfo.getMacAddress();
    }

    public void userLogin() {
        try {

            Utitlity.hideKeyboard(this);
            this.progressDialog.show();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("user_mobile", mobileNumber);
            jsonObject.addProperty("mac_address", "200:0:0:00");
            jsonObject.addProperty("ip_address", Utitlity.getLocalIpAddress());
            jsonObject.addProperty("latitude", prefManager.getLatitude());
            jsonObject.addProperty("longitude", prefManager.getLongitude());

            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).loginInsite(jsonObject).enqueue(new Callback<UserId_Varify_responseModel>() {
                public void onResponse(Call<UserId_Varify_responseModel> call, Response<UserId_Varify_responseModel> response) {
                    progressDialog.dismiss();

                    if (response.body().isStatus() == true) {

                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), LoginScreen.this);
//


                        startActivity(new Intent(LoginScreen.this, LoginOTPVerifications.class).putExtra("requestId", response.body().getRequestid()).putExtra("validSecond", response.body().getValidseconds())
                                .putExtra("firstName", "jajkdfahf").putExtra("lastName", "ajdfjafkj").putExtra("fatherName", "kdkjfak").putExtra("mobileNumber", mobileNumber).putExtra("userEmail", password));


                        //finish();
//                        }

                    } else {
                        Utitlity.getInstance().showSnackBar(response.body().getStatusDesc(), LoginScreen.this);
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
                            //  Utitlity.getInstance().showSnackBar("The locations isis "+location.getLongitude(), LoginScreen.this);


                            try {
                                //  Utitlity.getInstance().showSnackBar("the lat or long isisis "+prefManager.getLongitude(), LoginScreen.this);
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
                // getMac();  // Call your method here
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