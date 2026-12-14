package com.reactnativecommunity.netinfo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import com.amazon.geospatial.styles.Stylesheet;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: classes17.dex */
public final class AmazonFireDeviceConnectivityPoller {
    private static final String ACTION_CONNECTIVITY_CHECK = "com.amazon.tv.networkmonitor.CONNECTIVITY_CHECK";
    private static final String ACTION_INTERNET_DOWN = "com.amazon.tv.networkmonitor.INTERNET_DOWN";
    private static final String ACTION_INTERNET_UP = "com.amazon.tv.networkmonitor.INTERNET_UP";
    private static final long POLLING_INTERVAL_MS = 10000;
    public final NetInfoModuleImpl callback;
    public final Context context;
    public Handler handler;
    public final Receiver receiver = new Receiver();
    public final PollerTask checker = new PollerTask();
    public boolean pollerRunning = false;

    public class PollerTask implements Runnable {
        public PollerTask() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AmazonFireDeviceConnectivityPoller amazonFireDeviceConnectivityPoller = AmazonFireDeviceConnectivityPoller.this;
            if (amazonFireDeviceConnectivityPoller.pollerRunning) {
                amazonFireDeviceConnectivityPoller.context.sendBroadcast(new Intent(AmazonFireDeviceConnectivityPoller.ACTION_CONNECTIVITY_CHECK));
                amazonFireDeviceConnectivityPoller.handler.postDelayed(amazonFireDeviceConnectivityPoller.checker, 10000L);
            }
        }
    }

    public class Receiver extends BroadcastReceiver {
        public Boolean lastIsConnected;
        public boolean registered = false;

        public Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean z2;
            String action = intent == null ? null : intent.getAction();
            if (AmazonFireDeviceConnectivityPoller.ACTION_INTERNET_DOWN.equals(action)) {
                z2 = false;
            } else if (!AmazonFireDeviceConnectivityPoller.ACTION_INTERNET_UP.equals(action)) {
                return;
            } else {
                z2 = true;
            }
            Boolean bool = this.lastIsConnected;
            if (bool == null || bool.booleanValue() != z2) {
                this.lastIsConnected = Boolean.valueOf(z2);
                NetworkCallbackConnectivityReceiver networkCallbackConnectivityReceiver = AmazonFireDeviceConnectivityPoller.this.callback.mConnectivityReceiver;
                networkCallbackConnectivityReceiver.mIsInternetReachableOverride = Boolean.valueOf(z2);
                networkCallbackConnectivityReceiver.updateConnectivity(networkCallbackConnectivityReceiver.mConnectionType, networkCallbackConnectivityReceiver.mCellularGeneration, networkCallbackConnectivityReceiver.mIsInternetReachable);
            }
        }
    }

    public AmazonFireDeviceConnectivityPoller(ReactApplicationContext reactApplicationContext, NetInfoModuleImpl netInfoModuleImpl) {
        this.context = reactApplicationContext;
        this.callback = netInfoModuleImpl;
    }

    public static boolean isFireOsDevice() {
        if (!Build.MANUFACTURER.equals(Stylesheet.AMZN)) {
            return false;
        }
        String str = Build.MODEL;
        return str.startsWith("AF") || str.startsWith("KF");
    }
}
