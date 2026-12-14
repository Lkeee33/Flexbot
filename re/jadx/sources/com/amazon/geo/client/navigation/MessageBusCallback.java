package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class MessageBusCallback {

    public static final class CppProxy extends MessageBusCallback {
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

        private native void native_onFailure(long j2, MessageBusErrorType messageBusErrorType, String str);

        private native void native_onSuccess(long j2);

        @Override // com.amazon.geo.client.navigation.MessageBusCallback
        public void onFailure(MessageBusErrorType messageBusErrorType, String str) {
            native_onFailure(this.nativeRef, messageBusErrorType, str);
        }

        @Override // com.amazon.geo.client.navigation.MessageBusCallback
        public void onSuccess() {
            native_onSuccess(this.nativeRef);
        }
    }

    public abstract void onFailure(MessageBusErrorType messageBusErrorType, String str);

    public abstract void onSuccess();
}
