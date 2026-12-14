package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class RegionManagerCallbacks {

    public static final class CppProxy extends RegionManagerCallbacks {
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

        private native void native_onListDownloadedRegionsFailed(long j2, String str);

        private native void native_onListDownloadedRegionsSuccess(long j2, ArrayList<ElCaminoOfflineRegion> arrayList);

        @Override // com.amazon.geo.client.navigation.RegionManagerCallbacks
        public void onListDownloadedRegionsFailed(String str) {
            native_onListDownloadedRegionsFailed(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.RegionManagerCallbacks
        public void onListDownloadedRegionsSuccess(ArrayList<ElCaminoOfflineRegion> arrayList) {
            native_onListDownloadedRegionsSuccess(this.nativeRef, arrayList);
        }
    }

    public abstract void onListDownloadedRegionsFailed(String str);

    public abstract void onListDownloadedRegionsSuccess(ArrayList<ElCaminoOfflineRegion> arrayList);
}
