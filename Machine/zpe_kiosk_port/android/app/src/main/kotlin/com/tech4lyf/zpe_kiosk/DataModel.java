package com.tech4lyf.zpe_kiosk;



public class DataModel {
String transactionAmount;
String transactionType;
String shop_name;
String brand_name;
String applicationType;
String paramB;
String paramC;
String device_type;
String device_name;
String apiUserName;
String user_mobile_number;
private String userName;
private String clientRefID;
private String clientID;
private String clientSecret;
String loginID;
Boolean skipReceipt;

public String getApiUserName() {
return apiUserName;
}
public void setApiUserName(String apiUserName) {
this.apiUserName = apiUserName;
}
public String getClientRefID() {
return clientRefID;
}
public void setClientRefID(String clientRefID) {
this.clientRefID = clientRefID;
}
public String getClientID() {
return clientID;
}
public void setClientID(String clientID) {
this.clientID = clientID;
}
public String getClientSecret() {
return clientSecret;
}
public void setClientSecret(String clientSecret) {
this.clientSecret = clientSecret;
}
public Boolean getSkipReceipt() {
return skipReceipt;
}
public void setSkipReceipt(Boolean skipReceipt) {
this.skipReceipt = skipReceipt;
}
public String getTransactionAmount() {
return transactionAmount;
}
public void setTransactionAmount(String transactionAmount) {
this.transactionAmount = transactionAmount;
}
public String getTransactionType() {
return transactionType;
}
public void setTransactionType(String transactionType) {
this.transactionType = transactionType;
}
public String getShop_name() {
return shop_name;
}
public void setShop_name(String shop_name) {
this.shop_name = shop_name;
}
public String getBrand_name() {
return brand_name;
}
public void setBrand_name(String brand_name) {
this.brand_name = brand_name;
}
public String getApplicationType() {
return applicationType;
}
public void setApplicationType(String applicationType) {
this.applicationType = applicationType;
}
public String getUserName() {
return userName;
}
public void setUserName(String userName) {
this.userName = userName;
}
public String getUser_mobile_number() {
return user_mobile_number;
}
public void setUser_mobile_number(String user_mobile_number) {
this.user_mobile_number = user_mobile_number;
}
public String getParamB() {
return paramB;
}
public void setParamB(String paramB) {
this.paramB = paramB;
}
public String getParamC() {
return paramC;
}
public void setParamC(String paramC) {
this.paramC = paramC;
}
public String getDevice_type() {
return device_type;
}
public void setDevice_type(String device_type) {
this.device_type = device_type;
}
public String getDevice_name() {
return device_name;
}
public void setDevice_name(String device_name) {
this.device_name = device_name;
}
public String getLoginID() {
return loginID;
}
public void setLoginID(String loginID) {
this.loginID = loginID;
}
}