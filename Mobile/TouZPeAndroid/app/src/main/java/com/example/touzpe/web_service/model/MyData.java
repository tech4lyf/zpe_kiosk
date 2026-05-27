package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MyData {

    @SerializedName("status")
    private boolean status;
    @SerializedName("edit_allow")
    private boolean edit_allow;


    @SerializedName("login_requestid")
    private String login_requestid;

    @SerializedName("session_token")
    private String session_token;

    @SerializedName("instruction_list")
    private instruction_list instruction_list;

    @SerializedName("refer_name")
    private String refer_name;

    @SerializedName("user_details")
    private ProfileDetails.user_details user_details;


    @SerializedName("validseconds")
    private String validseconds;


    @SerializedName("user_name")
    private String user_name;

    @SerializedName("requestid")
    private String requestid;

    @SerializedName("status_desc")
    private String statusDesc;


    public String getLogin_requestid() {
        return login_requestid;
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
  public boolean isEdit_allow() {
        return edit_allow;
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

    public List getInstruction_list() {
        return (List) instruction_list;
    }


    public static class instruction_list{
        @SerializedName("inst_name")
        private String inst_name;

        public String getInst_name() {
            return inst_name;
        }

    }
    public static class user_details {

        @SerializedName("unique_id")
        private String unique_id;

        @SerializedName("user_id")
        private String userId;

        @SerializedName("mobile")
        private String mobile;

        @SerializedName("name")
        private String name;

        @SerializedName("kyc_status")
        private String kyc_status;

        @SerializedName("user_role")
        private String user_role;


        @SerializedName("email_id")
        private String email_id;

        public String getUnique_id() {
            return unique_id;
        }

        @SerializedName("gender")
        private String gender;

        public String getGender() {
            return gender;
        }

        @SerializedName("fathername")
        private String fathername;

        @SerializedName("dob")
        private String dob;

        public String getFathername() {
            return fathername;
        }

        public String getEmail_id() {
            return email_id;
        }

        public String getDob() {
            return dob;
        }

        public String getUser_role() {
            return user_role;
        }

        public String getKyc_status() {
            return kyc_status;
        }

        public String getMobile() {
            return mobile;
        }

        public String getUserId() {
            return userId;
        }


        public String getName() {
            return name;
        }
    }

    public ProfileDetails.user_details getUser() {
        return user_details;
    }





}
