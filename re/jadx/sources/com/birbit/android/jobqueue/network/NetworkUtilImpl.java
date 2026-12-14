package com.birbit.android.jobqueue.network;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.birbit.android.jobqueue.JobManagerThread;

/* JADX INFO: loaded from: classes26.dex */
public final class NetworkUtilImpl implements NetworkEventProvider {
    public JobManagerThread listener;

    @TargetApi(23)
    private static IntentFilter getNetworkIntentFilter() {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        return intentFilter;
    }

    @TargetApi(23)
    private static boolean isDozing(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager.isDeviceIdleMode() && !powerManager.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public final int getNetworkStatus(Context context) {
        NetworkInfo activeNetworkInfo;
        if (isDozing(context) || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY)).getActiveNetworkInfo()) == null) {
            return 0;
        }
        return (activeNetworkInfo.getType() == 1 || activeNetworkInfo.getType() == 9) ? 2 : 1;
    }

    @Override // com.birbit.android.jobqueue.network.NetworkEventProvider
    public final void setListener(JobManagerThread jobManagerThread) {
        this.listener = jobManagerThread;
    }
}
