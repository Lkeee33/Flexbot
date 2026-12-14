package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class HttpCallback {

    public static final class CppProxy extends HttpCallback {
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

        private native void native_onNetworkError(long j2, short s2, String str);

        private native void native_onSuccessResponse(long j2, HttpResponse httpResponse);

        @Override // com.amazon.geo.client.navigation.HttpCallback
        public void onNetworkError(short s2, String str) {
            native_onNetworkError(this.nativeRef, s2, str);
        }

        @Override // com.amazon.geo.client.navigation.HttpCallback
        public void onSuccessResponse(HttpResponse httpResponse) {
            native_onSuccessResponse(this.nativeRef, httpResponse);
        }
    }

    public abstract void onNetworkError(short s2, String str);

    public abstract void onSuccessResponse(HttpResponse httpResponse);
}
