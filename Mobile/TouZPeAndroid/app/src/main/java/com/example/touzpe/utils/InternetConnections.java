package com.example.touzpe.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo.State;

public class InternetConnections {
    public static final InternetConnections internetConnection = new InternetConnections();

    public static InternetConnections getInstance() {
        return internetConnection;
    }

    public boolean checkInternetConnnection(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager.getNetworkInfo(0).getState() == State.CONNECTED || connectivityManager.getNetworkInfo(1).getState() == State.CONNECTED) {
            return true;
        }
        return false;
    }
}
