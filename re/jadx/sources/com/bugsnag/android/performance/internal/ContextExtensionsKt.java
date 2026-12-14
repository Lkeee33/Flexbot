package com.bugsnag.android.performance.internal;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.RemoteException;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.bugsnag.android.performance.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ContextExtensionsKt {
    public static final String RELEASE_STAGE_DEVELOPMENT = "development";
    public static final String RELEASE_STAGE_PRODUCTION = "production";

    public static final ActivityManager getActivityManagerFrom(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("activity");
            if (!(systemService instanceof ActivityManager)) {
                systemService = null;
            }
            return (ActivityManager) systemService;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final ConnectivityManager getConnectivityManagerFrom(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
            if (!(systemService instanceof ConnectivityManager)) {
                systemService = null;
            }
            return (ConnectivityManager) systemService;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final String getReleaseStage(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return Intrinsics.areEqual(isDebuggable(context), Boolean.TRUE) ? "development" : "production";
    }

    public static final TelephonyManager getTelephonyManagerFrom(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            if (!(systemService instanceof TelephonyManager)) {
                systemService = null;
            }
            return (TelephonyManager) systemService;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final Boolean isDebuggable(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null) {
            return null;
        }
        return Boolean.valueOf((applicationInfo.flags & 2) != 0);
    }

    public static final Intent registerReceiverSafe(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            return context.registerReceiver(broadcastReceiver, intentFilter);
        } catch (RemoteException e2) {
            Logger.Global.w("Failed to register receiver", e2);
            return null;
        } catch (IllegalArgumentException e3) {
            Logger.Global.w("Failed to register receiver", e3);
            return null;
        } catch (SecurityException e4) {
            Logger.Global.w("Failed to register receiver", e4);
            return null;
        }
    }

    @RequiresApi(21)
    public static final NetworkCapabilities safeGetNetworkCapabilities(ConnectivityManager connectivityManager, Network network) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        try {
            return connectivityManager.getNetworkCapabilities(network);
        } catch (SecurityException unused) {
            return null;
        }
    }

    private static final /* synthetic */ <T> T safeGetSystemService(Context context, String str) {
        try {
            T t2 = (T) context.getSystemService(str);
            Intrinsics.reifiedOperationMarker(2, ExifInterface.GPS_DIRECTION_TRUE);
            return t2;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final void unregisterReceiverSafe(Context context, BroadcastReceiver broadcastReceiver) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (RemoteException e2) {
            Logger.Global.w("Failed to register receiver", e2);
        } catch (IllegalArgumentException e3) {
            Logger.Global.w("Failed to register receiver", e3);
        } catch (SecurityException e4) {
            Logger.Global.w("Failed to register receiver", e4);
        }
    }
}
