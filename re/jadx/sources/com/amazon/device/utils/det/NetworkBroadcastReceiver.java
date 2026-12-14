package com.amazon.device.utils.det;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class NetworkBroadcastReceiver extends BroadcastReceiver {
    private Context mContext;
    private List<NetworkListener> mNetworkListenerList = new ArrayList();
    private boolean isRegistered = false;

    public NetworkBroadcastReceiver(Context context) {
        this.mContext = context;
    }

    private void tryRegister() {
        if (!this.isRegistered && this.mNetworkListenerList.size() > 0) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.mContext.registerReceiver(this, intentFilter);
            this.isRegistered = true;
        }
    }

    private void tryUnregister() {
        if (this.isRegistered && this.mNetworkListenerList.size() == 0) {
            this.mContext.unregisterReceiver(this);
            this.isRegistered = false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public synchronized void onReceive(Context context, Intent intent) {
        try {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                if (intent.getBooleanExtra("noConnectivity", true)) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (NetworkManager.instance(this.mContext).isWifiConnected()) {
                    for (NetworkListener networkListener : this.mNetworkListenerList) {
                        if (networkListener.onWifiAvailable()) {
                            arrayList.add(networkListener);
                        }
                    }
                } else if (NetworkManager.instance(this.mContext).isEthernetConnected()) {
                    for (NetworkListener networkListener2 : this.mNetworkListenerList) {
                        if (networkListener2.onEthernetAvailable()) {
                            arrayList.add(networkListener2);
                        }
                    }
                } else if (NetworkManager.instance(this.mContext).isWanConnected()) {
                    for (NetworkListener networkListener3 : this.mNetworkListenerList) {
                        if (networkListener3.onWanAvailable()) {
                            arrayList.add(networkListener3);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.mNetworkListenerList.remove((NetworkListener) it.next());
                }
                tryUnregister();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void registerNetworkListener(NetworkListener networkListener) {
        try {
            if (!this.mNetworkListenerList.contains(networkListener)) {
                this.mNetworkListenerList.add(networkListener);
            }
            tryRegister();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void unregisterNetworkListener(NetworkListener networkListener) {
        try {
            if (this.mNetworkListenerList.contains(networkListener)) {
                this.mNetworkListenerList.remove(networkListener);
            }
            tryUnregister();
        } catch (Throwable th) {
            throw th;
        }
    }
}
