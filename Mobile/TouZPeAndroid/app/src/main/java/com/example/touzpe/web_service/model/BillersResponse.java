package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BillersResponse {


    @SerializedName("old_recharges")
    private List<Old_recharge> Old_recharge;
    @SerializedName("circle_list")
    private List<circle_list> circle_list;


    @SerializedName("billers_list")
    private List<billers_list> billers_list;

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("default_circle_code")
    private String default_circle_code;

    @SerializedName("default_biller_code")
    private String default_biller_code;

    @SerializedName("billers_type")
    private String billersType;


    @SerializedName("minikyc_status")
    private Boolean mini_kyc;

    @SerializedName("status")
    private boolean status;
    @SerializedName("is_circle")
    private boolean is_circle;
    @SerializedName("wallet_balance")
    private String wallet_balance;

    public List<billers_list> getBillers_list() {
        return billers_list;
    }

    public String getDefault_circle_code() {
        return default_circle_code;
    }

    public String getDefault_biller_code() {
        return default_biller_code;
    }


    public List<Old_recharge> getOld_recharge() {
        return Old_recharge;
    }

    public List<circle_list> getCircle_list() {
        return circle_list;
    }

    public String getStatusDesc() {
        return statusDesc;
    }


    @SerializedName("transfer_user_details")
    private transfer_user_details transfer_user_details;

    @SerializedName("user_balance")
    private user_balance user_balance;

    public String getBillersType() {
        return billersType;
    }

    public Boolean getMini_kyc() {
        return mini_kyc;
    }

    public boolean isStatus() {
        return status;
    }
    public boolean isIs_circle() {
        return is_circle;
    }
    public String getWallet_balance() {
        return wallet_balance;
    }

    public BillersResponse.transfer_user_details getTransfer_user_details() {
        return transfer_user_details;
    }
    public BillersResponse.user_balance getUser_balance() {
        return user_balance;
    }


    public static class transfer_user_details{
        @SerializedName("user_mobile")
        private String user_mobile;

        @SerializedName("user_name")
        private String user_name;

        public String getUser_mobile() {
            return user_mobile;
        }

        public String getUser_name() {
            return user_name;
        }
    }
    public static class user_balance{
        @SerializedName("balance_main")
        private String balance_main;

        public String getBalance_main() {
            return balance_main;
        }


    }

    public static class ResultItem {

        @SerializedName("biller_name")
        private String billerName;

        @SerializedName("biller_code")
        private String billerCode;

        public String getBillerName() {
            return billerName;
        }

        public String getBillerCode() {
            return billerCode;
        }
    }

    public static class circle_list{
        @SerializedName("circle_code")
        private String circle_code;
        @SerializedName("circle_name")
        private String circle_name;


        public String getCircle_code() {
            return circle_code;
        }

        public String getCircle_name() {
            return circle_name;
        }
    }

    public static class Old_recharge {

        @SerializedName("trans_date")
        private String trans_date;
        @SerializedName("trans_id")
        private String tranaction_id;


        @SerializedName("service_provider")
        private String service_provider;

        @SerializedName("service_account")
        private String service_account;

        @SerializedName("trans_amount")
        private Float amount;

        @SerializedName("trans_status")
        private String status;

        @SerializedName("trans_logo")
        private String trans_logo;


        public String getTranaction_id() {
            return tranaction_id;
        }

        public String getTranns_date() {
            return trans_date;
        }

        public String getService_provider() {
            return service_provider;
        }

        public String getService_account() {
            return service_account;
        }

        public Float getAmount() {
            return amount;
        }

        public String getStatus() {
            return status;
        }

        public String getTrans_logo() {
            return trans_logo;
        }

    }


    public static class billers_list {

        @SerializedName("biller_code")
        private String biller_code;

        @SerializedName("biller_name")
        private String biller_name;

        public String getBiller_code() {
            return biller_code;
        }

        public String getBiller_name() {
            return biller_name;
        }
    }



}