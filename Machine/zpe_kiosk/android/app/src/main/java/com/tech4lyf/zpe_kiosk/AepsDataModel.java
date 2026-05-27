package com.tech4lyf.zpe_kiosk;

public class AepsDataModel {

    String applicationType;
   String userNameFromCoreApp;
   String clientRefID;
   String clientID;
   String clientSecret;
   String paramB;
   String paramC;
   String API_USER_NAME_VALUE;
   String SHOP_NAME;
   String BRAND_NAME;
   String location;
   String agent;
   Boolean skipReceipt;
   String transactionAmount;
   String transactionType;
   String bankCode;
   public void setApplicationType(String applicationType) {
       this.applicationType = applicationType;
   }
   public void setUserNameFromCoreApp(String userNameFromCoreApp) {
       this.userNameFromCoreApp = userNameFromCoreApp;
   }
   public void setClientRefID(String clientRefID) {
       this.clientRefID = clientRefID;
   }
   public void setClientID(String clientID) {
       this.clientID = clientID;
   }
   public void setClientSecret(String clientSecret) {
       this.clientSecret = clientSecret;
   }
   public void setParamB(String paramB) {
       this.paramB = paramB;
   }
   public void setParamC(String paramC) {
       this.paramC = paramC;
   }
   public void setAPI_USER_NAME_VALUE(String API_USER_NAME_VALUE) {
       this.API_USER_NAME_VALUE = API_USER_NAME_VALUE;
   }
   public void setSHOP_NAME(String SHOP_NAME) {
       this.SHOP_NAME = SHOP_NAME;
   }
   public void setBRAND_NAME(String BRAND_NAME) {
       this.BRAND_NAME = BRAND_NAME;
   }
   public void setLocation(String location) {
       this.location = location;
   }
   public void setAgent(String agent) {
       this.agent = agent;
   }
   public void setSkipReceipt(Boolean skipReceipt) {
       this.skipReceipt = skipReceipt;
   }
   public void setTransactionAmount(String transactionAmount) {
       this.transactionAmount = transactionAmount;
   }
   public void setTransactionType(String transactionType) {
       this.transactionType = transactionType;
   }
   public void setBankCode(String bankCode) {
       this.bankCode = bankCode;
   }
}