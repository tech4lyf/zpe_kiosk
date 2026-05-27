package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

public class ChangePasswordResponseModel {

    @SerializedName("status_desc")
    private String statusDesc;
    @SerializedName("status")
    private boolean status;
    @SerializedName("requestid")
    private String requestid;


    public boolean isStatus() {
        return status;
    }

    public String getRequestid() {
        return requestid;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

}
