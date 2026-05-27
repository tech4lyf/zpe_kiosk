package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MyWalletAddResponseModel {

    @SerializedName("status_desc")
    private String statusDesc;

    @SerializedName("status")
    private Boolean status;
    @SerializedName("balance")
    private String balance;
    @SerializedName("balance_locked")
    private String balance_locked;
    @SerializedName("balance_unclear")
    private String balance_unclear;


    @SerializedName("statement_list")
    private List<statement_list> statement_list;


    public List<statement_list> getStatement_list() {
        return statement_list;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    public boolean isStatus() {
        return status;
    }

    public String getBalance_locked() {
        return balance_locked;
    }

    public String getBalance() {
        return balance;
    }

    public String getBalance_unclear() {
        return balance_unclear;
    }

    public class statement_list {


        @SerializedName("date")
        private String date;
        @SerializedName("trans_type")
        private String trans_type;
        @SerializedName("trans_id")
        private String trans_id;
        @SerializedName("trans_logo")
        private String trans_logo;
        @SerializedName("bal_open")
        private String bal_open;
        @SerializedName("bal_close")
        private String bal_close;
        @SerializedName("debit")
        private Float debit;
        @SerializedName("remark")
        private String remark;
        @SerializedName("credit")
        private Float credit;

        public String getDate() {
            return date;
        }
        public String getTrans_type() {
            return trans_type;
        }
        public String getTrans_id() {
            return trans_id;
        }
        public String getBal_open() {
            return bal_open;
        }
        public String getTrans_logo() {
            return trans_logo;
        }
        public String getBal_close() {
            return bal_close;
        }  public Float getDebit() {
            return debit;
        }
        public String getRemark() {
            return remark;
        }
        public Float getCredit() {
            return credit;
        }

    }
}
