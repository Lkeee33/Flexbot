package com.amazon.rabbitmessagebroker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;

/* JADX INFO: loaded from: classes17.dex */
final class ConnectivityNetworkStateSource implements NetworkStateSource {
    private final Context context;

    private ConnectivityNetworkStateSource(Context context) {
        this.context = context;
    }

    public static NetworkStateSource from(Context context) {
        if (context == null) {
            return NetworkStateSource.UNKNOWN;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        return new ConnectivityNetworkStateSource(context);
    }

    @Override // com.amazon.rabbitmessagebroker.NetworkStateSource
    @SuppressLint({"MissingPermission"})
    public Boolean isNetworkAvailable() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
            if (connectivityManager == null) {
                return null;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return Boolean.FALSE;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            return Boolean.valueOf(networkCapabilities != null && networkCapabilities.hasCapability(12));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
