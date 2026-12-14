package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class AuthProviderCallback {

    public static final class CppProxy extends AuthProviderCallback {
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

        private native void native_onError(long j2, AuthenticationError authenticationError);

        private native void native_onSuccess(long j2, AuthenticationResponse authenticationResponse);

        @Override // com.amazon.geo.client.navigation.AuthProviderCallback
        public void onError(AuthenticationError authenticationError) {
            native_onError(this.nativeRef, authenticationError);
        }

        @Override // com.amazon.geo.client.navigation.AuthProviderCallback
        public void onSuccess(AuthenticationResponse authenticationResponse) {
            native_onSuccess(this.nativeRef, authenticationResponse);
        }
    }

    public abstract void onError(AuthenticationError authenticationError);

    public abstract void onSuccess(AuthenticationResponse authenticationResponse);
}
