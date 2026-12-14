package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class RoutePrefetchCallback {

    public static final class CppProxy extends RoutePrefetchCallback {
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

        private native void native_resolve(long j2, boolean z2);

        @Override // com.amazon.geo.client.navigation.RoutePrefetchCallback
        public void resolve(boolean z2) {
            native_resolve(this.nativeRef, z2);
        }
    }

    public abstract void resolve(boolean z2);
}
