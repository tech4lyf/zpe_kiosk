package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

public class UserId_Varify_responseModel {

    @SerializedName("status_desc")
    private String statusDesc;


    @SerializedName("user_photo")
    private String user_photo;

    @SerializedName("otpcheck")
    private int otpcheck;

    @SerializedName("requestid")
    private String requestid;

    @SerializedName("app_status")
    private int app_status;

    @SerializedName("newmpin")
    private int newmpin;

    @SerializedName("trans_id")
    private String trans_id;


    @SerializedName("confirmmpin")
    private String confirmmpin;

    @SerializedName("trans_status")
    private String trans_status;


    @SerializedName("refer_name")
    private String refer_name;

    @SerializedName("service_fees")
    private double service_fees;

    @SerializedName("gst_charge")
    private double gst_charge;

    @SerializedName("service_charge")
    private double service_charge;

    @SerializedName("user_name")
    private String user_name;

    @SerializedName("validseconds")
    private String validseconds;

    @SerializedName("session_token")
    private String session_token;


    @SerializedName("user")
    private User user;

    @SerializedName("status")
    private boolean status;


    @SerializedName("kyc_status")
    private String kyc_status;

    public String getStatusDesc() {
        return statusDesc;
    }

    public String getUser_photo() {
        return user_photo;
    }


    public String isKyc_status() {
        return kyc_status;
    }


    public String get_refname() {
        return refer_name;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }


    public User getUser() {
        return user;
    }

    public String gettrans_status() {
        return trans_status;
    }

    public String getTrans_id() {
        return trans_id;
    }


    public double getService_fees() {
        return service_fees;
    }


    public void setService_fees(double service_fees) {
        this.service_fees = service_fees;
    }

    public double getGst_charge() {
        return gst_charge;
    }

    public void setGst_charge(double gst_charge) {
        this.gst_charge = gst_charge;
    }

    public double getService_charge() {
        return service_charge;
    }

    public void setService_charge(double service_charge) {
        this.service_charge = service_charge;
    }


    public boolean isStatus() {
        return status;
    }

    public String getRequestid() {
        return requestid;
    }

    public int get_app_status() {
        return app_status;
    }

    public int getOtpcheck() {
        return otpcheck;
    }

    public void setRequestid(String requestid) {
        this.requestid = requestid;
    }

    public String getValidseconds() {
        return validseconds;
    }

    public void setValidseconds(String validseconds) {
        this.validseconds = validseconds;
    }

    public String getSession_token() {
        return session_token;
    }

    public void setSession_token(String session_token) {
        this.session_token = session_token;
    }

    public static class User {

        @SerializedName("user_status")
        private String userStatus;

        @SerializedName("user_id")
        private String userId;

        @SerializedName("user_mobile")
        private String userMobile;

        @SerializedName("user_name")
        private String userName;

        public String getUserStatus() {
            return userStatus;
        }

        public String getUserId() {
            return userId;
        }

        public String getUserMobile() {
            return userMobile;
        }

        public String getUserName() {
            return userName;
        }
    }

}
