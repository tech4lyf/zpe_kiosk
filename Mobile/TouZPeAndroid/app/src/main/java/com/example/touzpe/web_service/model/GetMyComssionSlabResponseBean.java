package com.example.touzpe.web_service.model;

import java.util.List;

public class GetMyComssionSlabResponseBean {
    private List<DataBean> Data;
    private String Message;
    private String StatusCode;

    public static class DataBean {
        private String BillingModel;
        private String Commission;
        private String CommissionID;
        private String IsDisplay;
        private String IsFlat;
        private String IsPartialPay;
        private String IsSurcharge;
        private String IsTDS;
        private String MaxAmount;
        private String MinAmount;
        private String MyCommissionType;
        private String OperatorCode;
        private String OperatorID;
        private String OperatorImage;
        private String OperatorName;
        private String PackageID;
        private String ServiceTypeID;
        private String ServiceTypeName;
        private String Status;

        public String getCommissionID() {
            return this.CommissionID;
        }

        public void setCommissionID(String CommissionID2) {
            this.CommissionID = CommissionID2;
        }

        public String getPackageID() {
            return this.PackageID;
        }

        public void setPackageID(String PackageID2) {
            this.PackageID = PackageID2;
        }

        public String getOperatorID() {
            return this.OperatorID;
        }

        public void setOperatorID(String OperatorID2) {
            this.OperatorID = OperatorID2;
        }

        public String getOperatorName() {
            return this.OperatorName;
        }

        public void setOperatorName(String OperatorName2) {
            this.OperatorName = OperatorName2;
        }

        public String getServiceTypeID() {
            return this.ServiceTypeID;
        }

        public void setServiceTypeID(String ServiceTypeID2) {
            this.ServiceTypeID = ServiceTypeID2;
        }

        public String getServiceTypeName() {
            return this.ServiceTypeName;
        }

        public void setServiceTypeName(String ServiceTypeName2) {
            this.ServiceTypeName = ServiceTypeName2;
        }

        public String getCommission() {
            return this.Commission;
        }

        public void setCommission(String Commission2) {
            this.Commission = Commission2;
        }

        public String getIsFlat() {
            return this.IsFlat;
        }

        public void setIsFlat(String IsFlat2) {
            this.IsFlat = IsFlat2;
        }

        public String getIsSurcharge() {
            return this.IsSurcharge;
        }

        public void setIsSurcharge(String IsSurcharge2) {
            this.IsSurcharge = IsSurcharge2;
        }

        public String getBillingModel() {
            return this.BillingModel;
        }

        public void setBillingModel(String BillingModel2) {
            this.BillingModel = BillingModel2;
        }

        public String getStatus() {
            return this.Status;
        }

        public void setStatus(String Status2) {
            this.Status = Status2;
        }

        public String getMinAmount() {
            return this.MinAmount;
        }

        public void setMinAmount(String MinAmount2) {
            this.MinAmount = MinAmount2;
        }

        public String getMaxAmount() {
            return this.MaxAmount;
        }

        public void setMaxAmount(String MaxAmount2) {
            this.MaxAmount = MaxAmount2;
        }

        public String getIsPartialPay() {
            return this.IsPartialPay;
        }

        public void setIsPartialPay(String IsPartialPay2) {
            this.IsPartialPay = IsPartialPay2;
        }

        public String getIsTDS() {
            return this.IsTDS;
        }

        public void setIsTDS(String IsTDS2) {
            this.IsTDS = IsTDS2;
        }

        public String getMyCommissionType() {
            return this.MyCommissionType;
        }

        public void setMyCommissionType(String MyCommissionType2) {
            this.MyCommissionType = MyCommissionType2;
        }

        public String getOperatorCode() {
            return this.OperatorCode;
        }

        public void setOperatorCode(String OperatorCode2) {
            this.OperatorCode = OperatorCode2;
        }

        public String getOperatorImage() {
            return this.OperatorImage;
        }

        public void setOperatorImage(String OperatorImage2) {
            this.OperatorImage = OperatorImage2;
        }

        public String getIsDisplay() {
            return this.IsDisplay;
        }

        public void setIsDisplay(String IsDisplay2) {
            this.IsDisplay = IsDisplay2;
        }
    }

    public String getStatusCode() {
        return this.StatusCode;
    }

    public void setStatusCode(String StatusCode2) {
        this.StatusCode = StatusCode2;
    }

    public String getMessage() {
        return this.Message;
    }

    public void setMessage(String Message2) {
        this.Message = Message2;
    }

    public List<DataBean> getData() {
        return this.Data;
    }

    public void setData(List<DataBean> Data2) {
        this.Data = Data2;
    }
}
