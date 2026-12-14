package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class NetworkChangeListener {

    public static final class CppProxy extends NetworkChangeListener {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_onNetworkChange(long j2, NetworkType networkType);

        private native void native_setNetworkPreference(long j2, NetworkType networkType);

        @Override // com.amazon.geo.client.navigation.NetworkChangeListener
        public void onNetworkChange(NetworkType networkType) {
            native_onNetworkChange(this.nativeRef, networkType);
        }

        @Override // com.amazon.geo.client.navigation.NetworkChangeListener
        public void setNetworkPreference(NetworkType networkType) {
            native_setNetworkPreference(this.nativeRef, networkType);
        }
    }

    public abstract void onNetworkChange(NetworkType networkType);

    public abstract void setNetworkPreference(NetworkType networkType);
}
