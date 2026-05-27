package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class TransactionReportResponse {

    @SerializedName("orders_listss")
    private List<ResultItem> result;

    @SerializedName("orders_list")
    private List<ResultItem> resultList;

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("success")
    private String success;

    @SerializedName("pending")
    private String pending;

    @SerializedName("failed")
    private String failed;

    @SerializedName("status")
    private boolean status;

    @SerializedName("total_amount")
    private String totalamount;

    @SerializedName("totalcharges")
    private String totalcharges;

    @SerializedName("total_commission")
    private String totalcommission;

    public String getTotalamount() {
        return totalamount;
    }

    public List<ResultItem> getResultList() {
        return resultList;
    }

    public void setResultList(List<ResultItem> resultList) {
        this.resultList = resultList;
    }

    public void setTotalamount(String totalamount) {
        this.totalamount = totalamount;
    }

    public String getTotalcharges() {
        return totalcharges;
    }

    public void setTotalcharges(String totalcharges) {
        this.totalcharges = totalcharges;
    }

    public String getTotalcommission() {
        return totalcommission;
    }

    public void setTotalcommission(String totalcommission) {
        this.totalcommission = totalcommission;
    }

    public List<ResultItem> getResult() {
        return result;
    }

    public String getStatusDesc() {
        return statusDesc;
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

        @SerializedName("trans_status")
        private String status;

        @SerializedName("trans_date")
        private String trans_date;

        @SerializedName("srno")
        private String srno;

        @SerializedName("service_type")
        private String service_type;

        @SerializedName("commissions")
        private String commissions;

        @SerializedName("service_provider")
        private String serviceProvider;

        @SerializedName("trans_amount")
        private String transactionAmount;
        @SerializedName("trans_type")
        private String trans_type;

        @SerializedName("amount")
        private String amount;

        @SerializedName("s_amount")
        private String serviceAccount;

        @SerializedName("service_account")
        private String serviceAccoun;

        @SerializedName("request_type")
        private String requestType;

        @SerializedName("req_type")
        private String req_type;

        @SerializedName("date")
        private String date;

        @SerializedName("trans_logo")
        private String trans_logo;

        @SerializedName("trans_id")
        private String transactionID;

        public String getStatus() {
            return status;
        }
        public String getTrans_date() {
            return trans_date;
        }

        public String getServiceProvider() {
            return serviceProvider;
        }
        public String getTrans_logo() {
            return trans_logo;
        }

        public String getTransactionAmount() {
            return transactionAmount;
        }
        public String getTrans_type() {
            return trans_type;
        }

        public String getReq_type() {
            return req_type;
        }

        public String getServiceAccoun() {
            return serviceAccoun;
        }

        public void setServiceAccoun(String serviceAccoun) {
            this.serviceAccoun = serviceAccoun;
        }

        public void setReq_type(String req_type) {
            this.req_type = req_type;
        }

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }

        public String getRequestType() {
            return requestType;
        }

        public void setRequestType(String requestType) {
            this.requestType = requestType;
        }

        public String getServiceAccount() {
            return serviceAccount;
        }

        public String getDate() {
            return date;
        }

        public String getTransactionID() {
            return transactionID;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public void setServiceProvider(String serviceProvider) {
            this.serviceProvider = serviceProvider;
        }

        public void setTransactionAmount(String transactionAmount) {
            this.transactionAmount = transactionAmount;
        }

        public void setServiceAccount(String serviceAccount) {
            this.serviceAccount = serviceAccount;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public void setTransactionID(String transactionID) {
            this.transactionID = transactionID;
        }

        public String getSrno() {
            return srno;
        }

        public void setSrno(String srno) {
            this.srno = srno;
        }

        public String getService_type() {
            return service_type;
        }

        public void setService_type(String service_type) {
            this.service_type = service_type;
        }

        public String getCommissions() {
            return commissions;
        }

        public void setCommissions(String commissions) {
            this.commissions = commissions;
        }
    }
}