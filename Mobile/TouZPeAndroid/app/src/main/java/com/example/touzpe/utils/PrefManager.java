package com.example.touzpe.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {
    SharedPreferences preferences;

    public PrefManager(Context context) {
        this.preferences = context.getSharedPreferences("pref", 0);
    }

    public String getBalance() {
        return this.preferences.getString(Constants.balance, "0.0");
    }

    public int notification() {
        return this.preferences.getInt(Constants.notification, 0);
    }


    public void set_notifications(String notifications) {
        this.preferences.edit().putString(Constants.notification, notifications).commit();
    }


    public void setBalance(String balance) {
        this.preferences.edit().putString(Constants.balance, balance).commit();
    }

    public void set_request_id(String requestid) {
        this.preferences.edit().putString(Constants.requestid, requestid).commit();
    }

    public void setMemeberPrifile(String photourl) {
        this.preferences.edit().putString(Constants.MemberImage, photourl).commit();
    }

    public String get_earn_blance() {
        return this.preferences.getString(Constants.wallet_earn, "0.0");
    }

    public String getMemeberPrifile() {
        return this.preferences.getString(Constants.MemberImage, "");
    }

    public String getnotifications() {
        return this.preferences.getString(Constants.notification, "");
    }

    public void set_earn_blance(String earn_blance) {
        this.preferences.edit().putString(Constants.wallet_earn, earn_blance).commit();
    }

    public int getKycStatus() {
        return this.preferences.getInt(Constants.KycStatus, 0);
    }

    public void setKycStatus(int KycStatus) {
        this.preferences.edit().putInt(Constants.KycStatus, KycStatus).commit();
    }

    public String getCompanyDetail() {
        return this.preferences.getString(Constants.companyDetail, null);
    }

    public void setCompanyDetail(String companyJson) {
        this.preferences.edit().putString(Constants.companyDetail, companyJson).commit();
    }

    public String getDeviceToken() {
        return this.preferences.getString(Constants.DeviceToken, "1234");
    }

    public void setDeviceToken(String DeviceToken) {
        this.preferences.edit().putString(Constants.DeviceToken, DeviceToken).commit();
    }

    public String getRandomKey() {
        return this.preferences.getString(Constants.RandomKey, null);
    }

    public void setRandomKey(String RandomKey) {
        this.preferences.edit().putString(Constants.RandomKey, RandomKey).commit();
    }

    public String getLatitude() {
        return this.preferences.getString(Constants.latitude, "0.0000");
    }

    public void setLatitude(String RandomKey) {
        this.preferences.edit().putString(Constants.latitude, String.valueOf(RandomKey)).commit();
    }


    public void setUplatedMacAddress(String RandomKey) {
        this.preferences.edit().putString(Constants.upldatedMacAddress, String.valueOf(RandomKey)).commit();
    }

    public void setMacAddress(String RandomKey) {
        this.preferences.edit().putString(Constants.macAddress, RandomKey).commit();
    }

    public String getLongitude() {
        return this.preferences.getString(Constants.longitude, "0.0000");
    }

    public String getMacAddress() {
        return this.preferences.getString(Constants.macAddress, "0.0000");
    }


    public void setLongitude(String RandomKey) {
        this.preferences.edit().putString(Constants.longitude, String.valueOf(RandomKey)).commit();
    }

    public void setIsLogin(boolean isLogind) {
        this.preferences.edit().putBoolean(Constants.isLogin, isLogind).commit();
    }

    public boolean getIsLogin() {
        return this.preferences.getBoolean(Constants.isLogin, false);
    }

    public void setPinAvailable(boolean user_is_pin_available) {
        this.preferences.edit().putBoolean(Constants.user_is_pin_available, user_is_pin_available).commit();
    }

    public boolean getPinAvailable() {
        return this.preferences.getBoolean(Constants.user_is_pin_available, false);
    }

    public void setUnreadCount(int UnreadCount) {
        this.preferences.edit().putInt(Constants.UnreadCount, UnreadCount).commit();
    }

    public int getUnreadCount() {
        return this.preferences.getInt(Constants.UnreadCount, 0);
    }

    public void setIsFirstTime(boolean isFirstTime) {
        this.preferences.edit().putBoolean(Constants.IsFirstTime, isFirstTime).commit();
    }

    public boolean getIsFirstTime() {
        return this.preferences.getBoolean(Constants.IsFirstTime, true);
    }

    public boolean clear() {
        return this.preferences.edit().clear().commit();
    }

    public void setLoginDetail(String userID, String password, String msrNo, String memberID, String Name, String lastName, String Email, String MobileNo, String status, String CompletedProfile, String memberImg, boolean isLogin) {
        this.preferences.edit().putString(Constants.userID, userID).apply();
        this.preferences.edit().putString(Constants.password, password).apply();
        this.preferences.edit().putString(Constants.msrNo, msrNo).apply();
        this.preferences.edit().putString(Constants.memberID, memberID).apply();
        this.preferences.edit().putString(Constants.Name, Name).apply();
        this.preferences.edit().putString(Constants.Email, Email).apply();
        this.preferences.edit().putString(Constants.MobileNo, MobileNo).apply();
        this.preferences.edit().putString(String.valueOf(Constants.status), status).apply();
        this.preferences.edit().putString(Constants.CompletedProfile, CompletedProfile).apply();
        this.preferences.edit().putString(Constants.lastName, lastName).apply();
        this.preferences.edit().putBoolean(Constants.isLogin, isLogin).apply();
        this.preferences.edit().putString(Constants.MemberImage, memberImg).apply();
    }

    public String getString(String key) {
        return this.preferences.getString(key, null);
    }

    public void putStrring(String Key, String value) {
        this.preferences.edit().putString(Key, value).commit();
    }
}
