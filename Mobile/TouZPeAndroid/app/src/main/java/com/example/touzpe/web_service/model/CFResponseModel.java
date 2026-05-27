package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class CFResponseModel implements Serializable {

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("trans_status")
    private String trans_status;

    @SerializedName("trans_id")
    private String trans_id;

    @SerializedName("txntoken")
    private String txntoken;

    @SerializedName("signature")
    private String signature;

    @SerializedName("minikyc_status")
    private boolean minikyc_status;

    @SerializedName("status")
    private boolean status;

    @SerializedName("cf_order_id")
    private String cf_order_id;


    public String getStatusDesc() {
        return statusDesc;
    }

    public boolean isMinikyc_status() {
        return minikyc_status;
    }

    public String getCf_order_id() {
        return cf_order_id;
    }

    public String getTxntoken() {
        return txntoken;
    }

    public String getSignature() {
        return signature;
    }

    public String getTrans_status() {
        return trans_status;
    }

    public boolean isStatus() {
        return status;
    }

    public String getTrans_id() {
        return trans_id;
    }

}
