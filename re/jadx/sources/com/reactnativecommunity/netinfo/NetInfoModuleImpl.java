package com.reactnativecommunity.netinfo;

import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: classes17.dex */
public final class NetInfoModuleImpl {
    public static final String NAME = "RNCNetInfo";
    public final AmazonFireDeviceConnectivityPoller mAmazonConnectivityChecker;
    public final NetworkCallbackConnectivityReceiver mConnectivityReceiver;
    public int numberOfListeners = 0;

    public NetInfoModuleImpl(ReactApplicationContext reactApplicationContext) {
        this.mConnectivityReceiver = new NetworkCallbackConnectivityReceiver(reactApplicationContext);
        this.mAmazonConnectivityChecker = new AmazonFireDeviceConnectivityPoller(reactApplicationContext, this);
    }
}
