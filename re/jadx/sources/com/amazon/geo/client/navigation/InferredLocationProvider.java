package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class InferredLocationProvider {

    public static final class CppProxy extends InferredLocationProvider {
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

        private native boolean native_addInferredLocationListener(long j2, InferredLocationListener inferredLocationListener, InferredLocationStreamType inferredLocationStreamType);

        private native boolean native_removeInferredLocationListener(long j2, InferredLocationListener inferredLocationListener, InferredLocationStreamType inferredLocationStreamType);

        private native void native_startInferredLocationStream(long j2, InferredLocationStreamType inferredLocationStreamType);

        private native void native_stopInferredLocationStream(long j2, InferredLocationStreamType inferredLocationStreamType);

        private native InferredLocationStreamResult native_streamStatus(long j2, InferredLocationStreamType inferredLocationStreamType);

        @Override // com.amazon.geo.client.navigation.InferredLocationProvider
        public boolean addInferredLocationListener(InferredLocationListener inferredLocationListener, InferredLocationStreamType inferredLocationStreamType) {
            return native_addInferredLocationListener(this.nativeRef, inferredLocationListener, inferredLocationStreamType);
        }

        @Override // com.amazon.geo.client.navigation.InferredLocationProvider
        public boolean removeInferredLocationListener(InferredLocationListener inferredLocationListener, InferredLocationStreamType inferredLocationStreamType) {
            return native_removeInferredLocationListener(this.nativeRef, inferredLocationListener, inferredLocationStreamType);
        }

        @Override // com.amazon.geo.client.navigation.InferredLocationProvider
        public void startInferredLocationStream(InferredLocationStreamType inferredLocationStreamType) {
            native_startInferredLocationStream(this.nativeRef, inferredLocationStreamType);
        }

        @Override // com.amazon.geo.client.navigation.InferredLocationProvider
        public void stopInferredLocationStream(InferredLocationStreamType inferredLocationStreamType) {
            native_stopInferredLocationStream(this.nativeRef, inferredLocationStreamType);
        }

        @Override // com.amazon.geo.client.navigation.InferredLocationProvider
        public InferredLocationStreamResult streamStatus(InferredLocationStreamType inferredLocationStreamType) {
            return native_streamStatus(this.nativeRef, inferredLocationStreamType);
        }
    }

    public abstract boolean addInferredLocationListener(InferredLocationListener inferredLocationListener, InferredLocationStreamType inferredLocationStreamType);

    public abstract boolean removeInferredLocationListener(InferredLocationListener inferredLocationListener, InferredLocationStreamType inferredLocationStreamType);

    public abstract void startInferredLocationStream(InferredLocationStreamType inferredLocationStreamType);

    public abstract void stopInferredLocationStream(InferredLocationStreamType inferredLocationStreamType);

    public abstract InferredLocationStreamResult streamStatus(InferredLocationStreamType inferredLocationStreamType);
}
