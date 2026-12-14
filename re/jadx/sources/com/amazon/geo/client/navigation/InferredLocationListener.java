package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class InferredLocationListener {

    public static final class CppProxy extends InferredLocationListener {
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

        private native void native_onInferredLocationGenerated(long j2, InferredLocationResult inferredLocationResult);

        private native void native_onInferredLocationStreamBegun(long j2, InferredLocationStreamResult inferredLocationStreamResult);

        private native void native_onInferredLocationStreamEnded(long j2, InferredLocationStreamResult inferredLocationStreamResult);

        @Override // com.amazon.geo.client.navigation.InferredLocationListener
        public void onInferredLocationGenerated(InferredLocationResult inferredLocationResult) {
            native_onInferredLocationGenerated(this.nativeRef, inferredLocationResult);
        }

        @Override // com.amazon.geo.client.navigation.InferredLocationListener
        public void onInferredLocationStreamBegun(InferredLocationStreamResult inferredLocationStreamResult) {
            native_onInferredLocationStreamBegun(this.nativeRef, inferredLocationStreamResult);
        }

        @Override // com.amazon.geo.client.navigation.InferredLocationListener
        public void onInferredLocationStreamEnded(InferredLocationStreamResult inferredLocationStreamResult) {
            native_onInferredLocationStreamEnded(this.nativeRef, inferredLocationStreamResult);
        }
    }

    public abstract void onInferredLocationGenerated(InferredLocationResult inferredLocationResult);

    public abstract void onInferredLocationStreamBegun(InferredLocationStreamResult inferredLocationStreamResult);

    public abstract void onInferredLocationStreamEnded(InferredLocationStreamResult inferredLocationStreamResult);
}
