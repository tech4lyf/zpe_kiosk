package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class LoginResponse {

    @SerializedName("status_desc")
    private String statusDesc;


    @SerializedName("results")
    private List<ResultItem> result;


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

    @SerializedName("mainwallet")
    private Mainwallet mainwallet;

    @SerializedName("user")
    private User user;

    @SerializedName("aepswallet")
    private Aepswallet aepswallet;

    @SerializedName("status")
    private boolean status;

    public String getStatusDesc() {
        return statusDesc;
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

    public Mainwallet getMainwallet() {
        return mainwallet;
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

    public Aepswallet getAepswallet() {
        return aepswallet;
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


    public static class Mainwallet {

        @SerializedName("balance")
        private String balance;

        @SerializedName("uncleared")
        private String uncleared;

        @SerializedName("locked")
        private String locked;

        public String getBalance() {
            return balance;
        }

        public String getUncleared() {
            return uncleared;
        }

        public String getLocked() {
            return locked;
        }
    }


    public static class Aepswallet {

        @SerializedName("balance")
        private String balance;

        @SerializedName("uncleared")
        private String uncleared;

        @SerializedName("locked")
        private String locked;

        public String getBalance() {
            return balance;
        }

        public String getUncleared() {
            return uncleared;
        }

        public String getLocked() {
            return locked;
        }
    }

    public static class ResultItem {

        @SerializedName("request_date")
        private String request_date;


        @SerializedName("trans_id")
        private String trans_id;


        @SerializedName("trans_type")
        private String trans_type;


        @SerializedName("payment_mode")
        private String payment_mode;


        @SerializedName("bank_ref_id")
        private String bank_ref_id;


        @SerializedName("bank_trans_id")
        private String bank_trans_id;


        @SerializedName("trans_amount")
        private String trans_amount;


        @SerializedName("trans_amount_inwords")
        private String trans_amount_inwords;


        @SerializedName("status")
        private String status;


        @SerializedName("date_update")
        private String date_update;


        @SerializedName("remark")
        private String remark;


        public String get_Remark() {
            return remark;
        }

        public String get_Date_Update() {
            return date_update;
        }


        public String get_status() {
            return status;
        }


        public String trans_amount_inwords() {
            return trans_amount_inwords;
        }


        public String get_Transactions_Amount() {
            return trans_amount;
        }


        public String get_Bank_trans_Id() {
            return bank_trans_id;
        }

        public String get_banrRefId() {
            return bank_ref_id;
        }

        public String get_payment_mode() {
            return payment_mode;
        }

        public String get_Transactions_type() {
            return trans_type;
        }

        public String getBillerName() {
            return request_date;
        }

        public String getTransactions_id() {
            return trans_id;
        }


    }


    public List<ResultItem> getResult() {
        return result;
    }
}