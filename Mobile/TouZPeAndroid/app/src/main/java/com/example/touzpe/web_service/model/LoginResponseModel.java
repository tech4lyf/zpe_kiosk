package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class LoginResponseModel {

    @SerializedName("status")
    private boolean status;


    @SerializedName("login_requestid")
    private String login_requestid;

    @SerializedName("session_token")
    private String session_token;

    @SerializedName("refer_name")
    private String refer_name;

    @SerializedName("user")
    private User user;


    @SerializedName("validseconds")
    private String validseconds;


    @SerializedName("user_name")
    private String user_name;

    @SerializedName("requestid")
    private String requestid;

    @SerializedName("kyc_status")
    private String kyc_status;

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("user_photo")
    private String user_photo;



    public String getLogin_requestid() {
        return login_requestid;
    }
    public String getUser_photo() {
        return user_photo;
    }
    public String isKyc_status() {
        return kyc_status;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    public String getSession_token() {
        return session_token;
    }

    public boolean isStatus() {
        return status;
    }


    public String get_refname() {
        return refer_name;
    }

    public String getValidseconds() {
        return validseconds;
    }

    public String getRequestid() {
        return requestid;
    }

    public String getUser_name() {
        return user_name;
    }


    private List<state> state;

    public static class state {

        @SerializedName("state_code")
        private String state_code;

        @SerializedName("state_name")
        private String state_name;


        public String getState_code() {
            return state_code;
        }

        public String getState_name() {
            return state_name;
        }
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

    public User getUser() {
        return user;
    }

    public List<state> getState() {
        return this.state;
    }


}
