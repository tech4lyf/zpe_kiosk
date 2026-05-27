package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AddressResponseModel {

    @SerializedName("status_desc")
    private String statusDesc;
    @SerializedName("status")
    private boolean status;


    public boolean isStatus() {
        return status;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    private List<state_list> state_list;
    private List<district_list> district_list;
    private List<tehsil_list> tehsil_list;


    public static class state_list {

        @SerializedName("state_id")
        private String state_id;

        @SerializedName("state_name")
        private String state_name;


        public String getState_id() {
            return state_id;
        }

        public String getState_name() {
            return state_name;
        }
    }

    public static class district_list {

        @SerializedName("district_id")
        private String district_id;

        @SerializedName("district_name")
        private String district_name;


        public String getDistrict_id() {
            return district_id;
        }

        public String getState_name() {
            return district_name;
        }
    }

    public static class tehsil_list {

        @SerializedName("tehsil_id")
        private String tehsil_id;

        @SerializedName("tehsil_name")
        private String tehsil_name;


        public String getTehsil_id() {
            return tehsil_id;
        }

        public String getTehsil_name() {
            return tehsil_name;
        }
    }

    public List<state_list> getState() {
        return this.state_list;
    }
    public List<tehsil_list> getTehsil_list() {
        return this.tehsil_list;
    }

    public List<district_list> getDistrict_list() {
        return this.district_list;
    }
}
