package com.amazon.device.utils.thirdparty;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import android.util.Log;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class NetworkManager {
    private static final String TAG = "NetworkManager";
    private static final List<Integer> TYPE_WAN_LIST = Arrays.asList(0, 4, 5, 2, 3, 6);
    private static NetworkManager sNetworkManager;
    private final ConnectivityManager mConnectivityManager;
    private final Context mContext;
    private final NetworkBroadcastReceiver mNetworkBroadcastReceiver;
    private final PowerManager mPowerManager;
    private final WifiManager mWifiManager;

    private NetworkManager(Context context) {
        this.mContext = context;
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
        this.mWifiManager = (WifiManager) context.getSystemService("wifi");
        this.mPowerManager = (PowerManager) context.getSystemService("power");
        this.mNetworkBroadcastReceiver = new NetworkBroadcastReceiver(context);
    }

    public static synchronized NetworkManager instance(Context context) {
        try {
            if (sNetworkManager == null) {
                sNetworkManager = new NetworkManager(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sNetworkManager;
    }

    private boolean isConnectedToType(NetworkInfo networkInfo, Integer num) {
        return networkInfo != null && networkInfo.isConnected() && num.intValue() == networkInfo.getType();
    }

    public static synchronized void reset() {
        sNetworkManager = null;
    }

    public void acquireWakeLock(PowerManager.WakeLock wakeLock) {
        if (wakeLock != null) {
            try {
                wakeLock.acquire();
            } catch (SecurityException e2) {
                Log.e(TAG, "acquireWifiLock : SecurityException caught while trying to acquire wake lock: ", e2);
            }
        }
    }

    public void acquireWakeLock(PowerManager.WakeLock wakeLock, long j2) {
        if (wakeLock == null || j2 <= 0) {
            acquireWakeLock(wakeLock);
            return;
        }
        try {
            wakeLock.acquire(j2);
        } catch (SecurityException e2) {
            Log.e(TAG, "acquireWifiLock : SecurityException caught while trying to acquire wake lock with timeout: ", e2);
        }
    }

    public void acquireWifiLock(WifiManager.WifiLock wifiLock) {
        if (wifiLock != null) {
            try {
                wifiLock.acquire();
            } catch (SecurityException e2) {
                Log.e(TAG, "acquireWifiLock : SecurityException caught while trying to acquire wifi lock: ", e2);
            }
        }
    }

    public PowerManager.WakeLock createWakeLock(String str) {
        PowerManager powerManager = this.mPowerManager;
        if (powerManager != null) {
            return powerManager.newWakeLock(1, str);
        }
        return null;
    }

    public WifiManager.WifiLock createWifiLock(String str) {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            return wifiManager.createWifiLock(3, str);
        }
        return null;
    }

    public boolean isConnected() {
        NetworkInfo activeNetworkInfo = this.mConnectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public boolean isEthernetConnected() {
        return isConnectedToType(this.mConnectivityManager.getActiveNetworkInfo(), 9);
    }

    public boolean isWanConnected() {
        NetworkInfo activeNetworkInfo = this.mConnectivityManager.getActiveNetworkInfo();
        Iterator<Integer> it = TYPE_WAN_LIST.iterator();
        while (it.hasNext()) {
            if (isConnectedToType(activeNetworkInfo, it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean isWifiConnected() {
        return isConnectedToType(this.mConnectivityManager.getActiveNetworkInfo(), 1);
    }

    public void registerNetworkListener(NetworkListener networkListener) {
        this.mNetworkBroadcastReceiver.registerNetworkListener(networkListener);
    }

    public void releaseWakeLock(PowerManager.WakeLock wakeLock) {
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        wakeLock.release();
    }

    public void releaseWifiLock(WifiManager.WifiLock wifiLock) {
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        wifiLock.release();
    }

    public void unregisterNetworkListener(NetworkListener networkListener) {
        this.mNetworkBroadcastReceiver.unregisterNetworkListener(networkListener);
    }
}
