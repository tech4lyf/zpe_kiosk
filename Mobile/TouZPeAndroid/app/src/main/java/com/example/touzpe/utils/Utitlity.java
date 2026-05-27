package com.example.touzpe.utils;

import static android.content.Context.INPUT_METHOD_SERVICE;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.example.touzpe.R;
import com.google.android.material.snackbar.Snackbar;


import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utitlity {
    public static final Utitlity utility = new Utitlity();

    public static Utitlity getInstance() {
        return utility;
    }

    public static String getRandomKey() {
        String number = "";
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            number = number + random.nextInt();
            System.out.println("Random Integers : " + random.nextInt());
        }
        return number;
    }

    public void showToast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    public void ShowDialogNoCancable(Context context, String title, String btnNegative, String message, final DialogClickListner dialogClickListner) {
        final AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.AlertDialogStyle);
        builder.setTitle(title);
        builder.setMessage(message)
                .setPositiveButton(btnNegative, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialogClickListner.onDialogClick(true);
                        dialog.dismiss();
                    }
                });
        AlertDialog alertdialog = builder.create();
        alertdialog.show();
    }

    public void ShowMessageDialog(String message, Context context) {
        final Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.message_dialog);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView messageTv = dialog.findViewById(R.id.tv_message);
        TextView okTv = dialog.findViewById(R.id.tv_ok);

        messageTv.setText(message);

        okTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }


    public void show_Error_message_dialog(String message, Context context) {
        final Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.errer_dialog);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView messageTv = dialog.findViewById(R.id.tv_message);
        TextView okTv = dialog.findViewById(R.id.btn_ok);

        messageTv.setText(message);

        okTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    public void ShowSuccessDialog(Context context, String message, String buttonTitle, final DialogClickListner dialogClickListner) {
        final Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.success_dialog);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView successMessageTv = dialog.findViewById(R.id.tv_message);
        TextView nextTv = dialog.findViewById(R.id.tv_okay);

        successMessageTv.setText(message);
        nextTv.setText(buttonTitle);

        nextTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogClickListner.onDialogClick(true);
                dialog.dismiss();
            }
        });
    }

    public void ShowDialogNoCancable(Context context, String title, String btnNegative, String btnPositive, String message, final DialogClickListner dialogClickListner) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.AlertDialogStyle);
        builder.setTitle(title);
        builder.setCancelable(false);
        builder.setMessage(message)
                .setPositiveButton(btnNegative, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialogClickListner.onDialogClick(false);
                        dialog.dismiss();
                    }
                })
                .setNegativeButton(btnPositive, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialogClickListner.onDialogClick(true);
                        dialog.dismiss();
                    }
                });
        AlertDialog alertdialog = builder.create();
        alertdialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        alertdialog.show();
    }

    public boolean checkPasswordValidation(String password) {
        if (TextUtils.isEmpty(password))
            return false;
        else {
            Pattern pattern;
            Matcher matcher;
            final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{4,}$";
            pattern = Pattern.compile(PASSWORD_PATTERN);
            matcher = pattern.matcher(password);

            return matcher.matches();
        }
    }

    public boolean checkEmailValidation(String email) {
        if (TextUtils.isEmpty(email))
            return false;
        else if (Patterns.EMAIL_ADDRESS.matcher(email).matches())
            return true;
        else
            return false;
    }


//    public boolean checkLocations(Context context) {
//
////        LocationManager locationManager = (LocationManager) getSystemService(context.LOCATION_SERVICE);
////        boolean isLocationEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
////                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
////
////        if (isLocationEnabled) {
////            // Location is currently turned on
////            return true;
////        } else {
////            // Location is currently turned off
////            return false;
////        }
////
//
//
//    }




    public ProgressDialog getProgressDialog(Context context, String message) {
        ProgressDialog progress = new ProgressDialog(context);
        progress.setMessage(message);
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }

    public void showSnackBar(String Message, Activity context) {
        if (context != null) {
            Snackbar snackbar = Snackbar.make(context.findViewById(android.R.id.content), Message, Snackbar.LENGTH_LONG);
            snackbar.show();
        }
    }

    public void showConnections_popup(Context context) {
        final Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.network_not_found);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.show();

        TextView retryTv = dialog.findViewById(R.id.retryTv);
        TextView cancelTv = dialog.findViewById(R.id.cancelTv);

        retryTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                showConnections_popup(context);

            }
        });

        cancelTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });


    }

    public void showSnackBar(String Message, Activity context, View view) {
        if (context != null) {
            Snackbar snackbar = Snackbar.make(view, Message, Snackbar.LENGTH_LONG);
            snackbar.show();
        }
    }

    public static String getLocalIpAddress() {
        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements(); ) {
                NetworkInterface intf = en.nextElement();
                for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements(); ) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && inetAddress instanceof Inet4Address) {
                        return inetAddress.getHostAddress();
                    }
                }
            }
        } catch (SocketException ex) {

            ex.printStackTrace();
        }
        return "Unable to find";
    }

    public static String getMacAddress(Context context) {
        String macAddress = "";
        try {
            macAddress =
                    android.provider.Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "android_id");
        } catch (Exception ex) {

            ex.printStackTrace();
        }
        return macAddress;
    }

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public boolean checkMobile(EditText edtMobile) {
        if (edtMobile.getText() != null && !edtMobile.getText().toString().equalsIgnoreCase("") && edtMobile.getText().toString().trim().length() == 10)
            return true;
        else
            return false;
    }

    public boolean checkMobile(EditText edtMobile, int type) {
        if (type == 1) {
            if (edtMobile.getText() != null && !edtMobile.getText().toString().equalsIgnoreCase("") && edtMobile.getText().toString().trim().length() == 10)
                return true;
            else
                return false;
        } else {
            if (edtMobile.getText() != null && !edtMobile.getText().toString().equalsIgnoreCase(""))
                return true;
            else
                return false;
        }
    }

    public boolean checkEmpty(EditText editText) {
        if (editText.getText() != null && !editText.getText().toString().equalsIgnoreCase("") && editText.getText().toString().trim().length() > 0)
            return true;
        else
            return false;
    }

//    public void rechargeRequest(final Activity activity, String RechargeNumber, String OperatorID,
//                                String CircleID, String RechargeAmount, String CANumber, String Cycle, String DueDate, String CouponCodeStr, String CouponAmount, String PromoCode
//            , String CustomerNumber, String CustomerEmailID) {
//        try {
//            final ProgressDialog progressDialog = getProgressDialog(activity, Constants.p_dialog_mgs);
//            progressDialog.show();
//            JSONObject jsonObject = new JSONObject();
//            jsonObject.put("ActionName", "MakeRecharge");
//            jsonObject.put("LoginID", AppController.loginId);
//            jsonObject.put("LoginPassword", AppController.loginPassword);
//            jsonObject.put("ResellerMsrNo", AppController.resellerMsrNo);
//            jsonObject.put("RechargeNumber", RechargeNumber);
//            jsonObject.put("OperatorID", Integer.valueOf(OperatorID));
//            jsonObject.put("CircleID", CircleID);
//            jsonObject.put("RechargeAmount", RechargeAmount);
//            jsonObject.put("CANumber", CANumber);
//            jsonObject.put("Cycle", Cycle);
//            jsonObject.put("DueDate", DueDate);
//            jsonObject.put("CouponCodeStr", CouponCodeStr);
//            jsonObject.put("CouponAmount", CouponAmount);
//            jsonObject.put("PromoCode", PromoCode);
//            jsonObject.put("CustomerNumber", CustomerNumber);
//            jsonObject.put("CustomerEmailID", CustomerEmailID);
//            jsonObject.put("SystemAddress", AppController.imeiNumber);
//            jsonObject.put("SystemType", getSystemDetial());
//            jsonObject.put("GUID", guidNubmer());
//            jsonObject.put("IPAddress", getLocalIpAddress());
//            HashMap<String, String> map = new HashMap<>();
//            map.put("RequestJson", jsonObject.toString());
//            APIService apiService = RetrofitBuilder.getRetrofitInstance().create(APIService.class);
//            apiService.getRecharge(map).enqueue(new Callback<GetRechargeResponesBean>() {
//                @Override
//                public void onResponse(Call<GetRechargeResponesBean> call, Response<GetRechargeResponesBean> response) {
//                    progressDialog.dismiss();
//                    if (response.body() != null && response.body().getStatusCode().equalsIgnoreCase("0")) {
//                        Bundle bundle = new Bundle();
//                        bundle.putString("RechargeStatus", response.body().getData().getRechargeStatus());
//                        bundle.putString("RechargeMSG", response.body().getMessage());
//                        bundle.putString("RechargeAmount", response.body().getData().getRechargeAmount());
//                        bundle.putString("RemainingBalance", response.body().getData().getRemainingBalance());
//                        bundle.putString("TransID", response.body().getData().getTransID());
//                        bundle.putString("Provider", response.body().getData().getProvider());
//                        bundle.putString("tdate", response.body().getData().getDataTime());
//                        bundle.putString("optURL", response.body().getData().getOperatorImage());
//                        final FragmentTransaction ft = activity.getFragmentManager().beginTransaction();
//                        Intent i = new Intent(activity, RechargeStatusActivity.class);
//                        i.putExtra("rechagStatus", bundle);
//                        activity.startActivity(i);
//                        activity.finish();
//                    } else {
//                        showSnackBar(response.body().getMessage(), activity);
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<GetRechargeResponesBean> call, Throwable t) {
//                    progressDialog.dismiss();
//                    showSnackBar(t.getMessage(), activity);
//                }
//            });
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    public String guidNubmer() {
        String uniqueID = UUID.randomUUID().toString();
        return uniqueID;
    }

    public String getSystemDetial() {

        String osVersion = System.getProperty("os.version"); // OS version
        String osAPI = android.os.Build.VERSION.SDK;      // API Level
        String device = android.os.Build.DEVICE;           // Device
        String model = android.os.Build.MODEL;            // Model
        String product = android.os.Build.PRODUCT;
        JSONObject jsonObject;
        try {
            jsonObject = new JSONObject();
            jsonObject.put("osVersion", osVersion);
            jsonObject.put("osAPI", osAPI);
            jsonObject.put("device", device);
            jsonObject.put("model", model);
            jsonObject.put("product", product);
        } catch (Exception e) {
            return "{\"status\":\"NotAvailable\"}";
        }
        return jsonObject.toString();
    }

    public String updateLabel(String myCalendar) {
        String outputText = "";
        try {
            DateFormat inputFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
            DateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
            Date date = inputFormat.parse(myCalendar);
            outputText = outputFormat.format(date);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return outputText;
    }

    public void showSnacbar_frg(View view, String Message) {
        Snackbar.make(view, Message, Snackbar.LENGTH_LONG).show();
    }

//    public void billFetchRequest(final Activity activity, String OperatorID, String Number, String Optional1, String Optional2, final BillFetchClickListner billFetchClickListner) {
//        try {
//            final ProgressDialog progressDialog = getProgressDialog(activity, Constants.p_dialog_mgs);
//            progressDialog.show();
//            JSONObject jsonObject = new JSONObject();
//            jsonObject.put("ActionName", "OperatorBillFetch");
//            jsonObject.put("LoginID", AppController.loginId);
//            jsonObject.put("LoginPassword", AppController.loginPassword);
//            jsonObject.put("OperatorID", OperatorID);
//            jsonObject.put("Number", Number);
//            jsonObject.put("Optional1", Optional1);
//            jsonObject.put("Optional2", Optional2);
//            HashMap<String, String> map = new HashMap<>();
//            map.put("RequestJson", jsonObject.toString());
//            ((APIService) RetrofitBuilder.getRetrofitInstance().create(APIService.class)).getBillFetch(map).enqueue(new Callback<GetOperatorBillFetchResponseBean>() {
//                public void onResponse(Call<GetOperatorBillFetchResponseBean> call, Response<GetOperatorBillFetchResponseBean> response) {
//                    progressDialog.dismiss();
//                    if (response.body() == null || !((GetOperatorBillFetchResponseBean) response.body()).getStatusCode().equalsIgnoreCase("0")) {
//                        Utitlity.this.showSnackBar(((GetOperatorBillFetchResponseBean) response.body()).getMessage(), activity);
//                        return;
//                    }
//                    try {
//                        String json = new Gson().toJson((Object) ((GetOperatorBillFetchResponseBean) response.body()).getData(), GetOperatorFetchResponseBean.DataBean.class);
//                        BillFetchDialogFragment dialogChangePassFragment = new BillFetchDialogFragment(new BillFetchClickListner() {
//                            public void onClick(String amount) {
//                                billFetchClickListner.onClick(String.valueOf((int) Double.parseDouble(amount)));
//                            }
//                        });
//                        Bundle bundle = new Bundle();
//                        bundle.putString(Constants.Frag_Type, json);
//                        dialogChangePassFragment.setArguments(bundle);
//                        dialogChangePassFragment.show(activity.getFragmentManager(), "find");
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                }
//
//                public void onFailure(Call<GetOperatorBillFetchResponseBean> call, Throwable t) {
//                    progressDialog.dismiss();
//                    Utitlity.this.showSnackBar(t.getMessage(), activity);
//                }
//            });
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }


    public static boolean CheckNetworkConnection(Context context) {
        ConnectivityManager cm =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null &&
                activeNetwork.isConnectedOrConnecting();

        return isConnected;
    }

    public static String parseDateToddMMyyyy(String time) {
        Date date = null;
        String str = null;

        try {
            String inputPattern = "MM/dd/yyyy hh:mm:ss a";
            String outputPattern = "dd-MM-yyyy hh:mm a";
            SimpleDateFormat inputFormat = new SimpleDateFormat(inputPattern);
            SimpleDateFormat outputFormat = new SimpleDateFormat(outputPattern);

            date = inputFormat.parse(time);
            str = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return time;
        }
        return str;
    }

    public static void hideKeybaord(View v, Context context) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService(INPUT_METHOD_SERVICE);
        inputMethodManager.hideSoftInputFromWindow(v.getApplicationWindowToken(), 0);
    }

    public static File saveBitmapToFile(File file) {
        try {

            // BitmapFactory options to downsize the image
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            o.inSampleSize = 6;
            // factor of downsizing the image

            FileInputStream inputStream = new FileInputStream(file);
            //Bitmap selectedBitmap = null;
            BitmapFactory.decodeStream(inputStream, null, o);
            inputStream.close();

            // The new size we want to scale to
            final int REQUIRED_SIZE = 75;

            // Find the correct scale value. It should be the power of 2.
            int scale = 1;
            while (o.outWidth / scale / 2 >= REQUIRED_SIZE &&
                    o.outHeight / scale / 2 >= REQUIRED_SIZE) {
                scale *= 2;
            }

            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = scale;
            inputStream = new FileInputStream(file);

            Bitmap selectedBitmap = BitmapFactory.decodeStream(inputStream, null, o2);
            inputStream.close();

            // here i override the original image file
            file.createNewFile();
            FileOutputStream outputStream = new FileOutputStream(file);

            selectedBitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);

            return file;
        } catch (Exception e) {
            return null;
        }
    }

}
