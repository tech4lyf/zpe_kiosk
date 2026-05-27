package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

public class Add_FundResponseModel {

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("trans_id")
    private String transid;

    @SerializedName("invoice")
    private String invoice;

    @SerializedName("upicode")
    private String upicode;

    @SerializedName("transamt")
    private String transamt;

    @SerializedName("status")
    private boolean status;

    public String getStatusDesc() {
        return statusDesc;
    }

    public void setStatusDesc(String statusDesc) {
        this.statusDesc = statusDesc;
    }

    public String getTransid() {
        return transid;
    }

    public String getTransamt() {
        return transamt;
    }

    public void setTransamt(String transamt) {
        this.transamt = transamt;
    }

    public void setTransid(String transid) {
        this.transid = transid;
    }

    public String getUpicode() {
        return upicode;
    }

    public void setUpicode(String upicode) {
        this.upicode = upicode;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getInvoice() {
        return invoice;
    }

    public void setInvoice(String invoice) {
        this.invoice = invoice;
    }
}