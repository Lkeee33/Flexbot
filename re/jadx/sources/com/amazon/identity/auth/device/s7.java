package com.amazon.identity.auth.device;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class s7 {
    public static String a(int i2, URL url) {
        return c(url) + ":" + i2;
    }

    public static String a(String str) {
        try {
            return b(str) + ":" + new URL(str).getHost();
        } catch (MalformedURLException unused) {
            return "CannotGetURL";
        }
    }

    public static String a(URL url) {
        return c(url) + ":Availability";
    }

    public static String a(URL url, int i2, String str) {
        if (str == null) {
            return a(i2, url);
        }
        return a(i2, url) + ":" + str;
    }

    public static String a(URL url, IOException iOException, Context context) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(b(url));
        sb.append(":");
        sb.append(iOException.getClass().getSimpleName());
        sb.append(":");
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY)).getActiveNetworkInfo();
            str = (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) ? "NotConnected" : "Connected";
        } catch (SecurityException e2) {
            o7.a("SSOMetrics", "We do not have permission to get the network state. Please make sure the permission android.permission.ACCESS_NETWORK_STATE is included in your manifest", e2);
            str = "NetworkStatusUnknown";
        }
        sb.append(str);
        return sb.toString();
    }

    public static boolean a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY)).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (SecurityException unused) {
        }
    }

    public static String b(String str) {
        if (str == null) {
            return "CannotGetURL";
        }
        if (str.contains("/ap/signin")) {
            return "/ap/signin";
        }
        if (str.contains("/ap/forgotpassword")) {
            return "/ap/forgotpassword";
        }
        if (str.contains("/ap/register")) {
            return "/ap/register";
        }
        if (str.contains("/ap/challenge")) {
            return "/ap/challenge";
        }
        if (str.contains("/ap/mfa")) {
            return "/ap/mfa";
        }
        return str.contains("/ap/dcq") ? "/ap/dcq" : "NonMAPURL";
    }

    public static String b(URL url) {
        return url.getPath() + ":" + url.getHost() + ":IOException";
    }

    public static String c(String str) {
        if (str == null) {
            return "CannotGetURL";
        }
        if (str.contains("getNewDeviceCredentials")) {
            return "getNewDeviceCredentials";
        }
        if (str.contains("registerAssociatedDevice")) {
            return "registerAssociatedDevice";
        }
        if (str.contains("registerDeviceWithToken")) {
            return "registerDeviceWithToken";
        }
        if (str.contains("registerDeviceToSecondaryCustomer")) {
            return "registerDeviceToSecondaryCustomer";
        }
        if (str.contains("registerDevice")) {
            return "registerDevice";
        }
        if (str.contains("renameFiona")) {
            return "renameFiona";
        }
        if (str.contains("disownFiona")) {
            return "disownFiona";
        }
        if (str.contains("/auth/register")) {
            return "/auth/register";
        }
        if (str.contains("/auth/signin")) {
            return "/auth/signin";
        }
        return str.contains("/ap/exchangetoken") ? "/ap/exchangetoken" : "NonMAPURL";
    }

    public static String c(URL url) {
        return url.getPath() + ":" + url.getHost();
    }
}
