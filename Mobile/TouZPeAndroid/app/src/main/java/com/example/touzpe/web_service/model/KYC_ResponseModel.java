package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class KYC_ResponseModel {

    @SerializedName("status")
    private boolean status;

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("service_charge")
    private int service_charge;

    @SerializedName("gst_charge")
    private int gst_charge;

    @SerializedName("service_fees")
    private int service_fees;


    @SerializedName("trans_id")
    private String trans_id;

    @SerializedName("results")
    private List<result> result;

    @SerializedName("signature")
    private String signature;

    @SerializedName("cf_order_id")
    private String cf_order_id;

    @SerializedName("txntoken")
    private String txntoken;

    @SerializedName("app_status")
    private int app_status;

    @SerializedName("trans_status")
    private String trans_status;

    public String getStatusDesc() {
        return statusDesc;
    }

    public String getTrans_status() {
        return trans_status;
    }


    public String getTxntoken() {
        return txntoken;
    }

    public String getCf_order_id() {
        return cf_order_id;
    }

    public String getSignature() {
        return signature;
    }

    public String getTrans_id() {
        return trans_id;
    }

    public boolean isStatus() {
        return status;
    }

    public int getService_charge() {
        return service_charge;
    }

    public int getGst_charge() {
        return gst_charge;
    }

    public int getService_fees() {
        return service_fees;
    }

    public int getApp_status() {
        return app_status;
    }

    public static class result {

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

    public List<result> getResult() {
        return result;
    }
}
