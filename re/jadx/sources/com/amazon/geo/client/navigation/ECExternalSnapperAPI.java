package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class ECExternalSnapperAPI {

    public static final class CppProxy extends ECExternalSnapperAPI {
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

        private native void native_getSnappedPosition(long j2, ECSnapRequest eCSnapRequest, ECSnapDataSource eCSnapDataSource, boolean z2, ECSnapRequestCallback eCSnapRequestCallback);

        @Override // com.amazon.geo.client.navigation.ECExternalSnapperAPI
        public void getSnappedPosition(ECSnapRequest eCSnapRequest, ECSnapDataSource eCSnapDataSource, boolean z2, ECSnapRequestCallback eCSnapRequestCallback) {
            native_getSnappedPosition(this.nativeRef, eCSnapRequest, eCSnapDataSource, z2, eCSnapRequestCallback);
        }
    }

    public abstract void getSnappedPosition(ECSnapRequest eCSnapRequest, ECSnapDataSource eCSnapDataSource, boolean z2, ECSnapRequestCallback eCSnapRequestCallback);
}
