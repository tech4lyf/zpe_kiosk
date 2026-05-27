package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class LevelReportResponse {

    @SerializedName("statement")
    private List<ResultItem> result;

    @SerializedName("results")
    private List<ResultItem> resultList;

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("total_trans_amount")
    private String total_trans_amount;

    @SerializedName("success")
    private String success;

    @SerializedName("pending")
    private String pending;

    @SerializedName("failed")
    private String failed;

    @SerializedName("status")
    private boolean status;

    @SerializedName("total_level_amount")
    private String total_level_amount;

    @SerializedName("total_tds")
    private String total_tds;

    @SerializedName("total_level_tds")
    private String total_level_tds;

    @SerializedName("total_level_income")
    private String total_level_income;

    public List<ResultItem> getResultList() {
        return resultList;
    }

    public void setResultList(List<ResultItem> resultList) {
        this.resultList = resultList;
    }

    public List<ResultItem> getResult() {
        return result;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    public String getTotal_level_tds() {
        return total_level_tds;
    }

    public String getTotal_level_amount() {
        return total_level_amount;
    }

    public String getTotal_trans_amount() {
        return total_trans_amount;
    }

    public void setTotal_level_amount(String total_level_amount) {
        this.total_level_amount = total_level_amount;
    }

    public String getTotal_tds() {
        return total_tds;
    }

    public void setTotal_tds(String total_tds) {
        this.total_tds = total_tds;
    }

    public String getTotal_level_income() {
        return total_level_income;
    }

    public void setTotal_level_income(String total_level_income) {
        this.total_level_income = total_level_income;
    }

    public boolean isStatus() {
        return status;
    }

    public String getSuccess() {
        return success;
    }

    public void setSuccess(String success) {
        this.success = success;
    }

    public String getPending() {
        return pending;
    }

    public void setPending(String pending) {
        this.pending = pending;
    }

    public String getFailed() {
        return failed;
    }

    public void setFailed(String failed) {
        this.failed = failed;
    }

    public class ResultItem {

        @SerializedName("srno")
        private String srno;

        @SerializedName("level_no")
        private String level_no;

        @SerializedName("level_percent")
        private String level_percent;

        @SerializedName("tds")
        private String tds;

        @SerializedName("level_amount")
        private String level_amount;

        @SerializedName("level_income")
        private String level_income;

        @SerializedName("remark")
        private String remark;

        @SerializedName("income_date")
        private String date;

        public String getSrno() {
            return srno;
        }

        public void setSrno(String srno) {
            this.srno = srno;
        }

        public String getLevel_no() {
            return level_no;
        }

        public void setLevel_no(String level_no) {
            this.level_no = level_no;
        }

        public String getLevel_percent() {
            return level_percent;
        }

        public void setLevel_percent(String level_percent) {
            this.level_percent = level_percent;
        }

        public String getTds() {
            return tds;
        }

        public void setTds(String tds) {
            this.tds = tds;
        }

        public String getLevel_amount() {
            return level_amount;
        }

        public void setLevel_amount(String level_amount) {
            this.level_amount = level_amount;
        }

        public String getLevel_income() {
            return level_income;
        }

        public void setLevel_income(String level_income) {
            this.level_income = level_income;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }
    }
}