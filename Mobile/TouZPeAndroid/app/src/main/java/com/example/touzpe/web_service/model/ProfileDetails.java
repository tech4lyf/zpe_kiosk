package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

public class ProfileDetails {

    @SerializedName("status")
    private boolean status;


    @SerializedName("login_requestid")
    private String login_requestid;

    @SerializedName("session_token")
    private String session_token;

    @SerializedName("refer_name")
    private String refer_name;

    @SerializedName("user_details")
    private user_details user_details;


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


    public static class user_details {

        @SerializedName("unique_id")
        private String unique_id;

        @SerializedName("user_id")
        private String userId;

        @SerializedName("mobile")
        private String mobile;

        @SerializedName("name")
        private String name;

        @SerializedName("first_name")
        private String first_name;
        @SerializedName("last_name")
        private String last_name;

        @SerializedName("kyc_status")
        private String kyc_status;

        @SerializedName("pin_code")
        private String pin_code;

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
        @SerializedName("father_name")
        private String father_name;
        @SerializedName("aadhaar_no")
        private String aadhaar_no;
        @SerializedName("pan_no")
        private String pan_no;
        @SerializedName("district")
        private String district;
        @SerializedName("state")
        private String state;

        @SerializedName("address")
        private String address;

        @SerializedName("dob")
        private String dob;

        public String getFathername() {
            return fathername;
        }

        public String getFather_name() {
            return father_name;
        }

        public String getAadhaar_no() {
            return aadhaar_no;
        }
        public String getPan_no() {
            return pan_no;
        }
        public String getAddress() {
            return address;
        }
        public String getDistrict() {
            return district;
        }
        public String getState() {
            return state;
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

        public String getPin_code() {
            return pin_code;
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
        public String getFirst_name() {
            return first_name;
        }
        public String getLast_name() {
            return last_name;
        }
    }

    public user_details getUser() {
        return user_details;
    }


}
