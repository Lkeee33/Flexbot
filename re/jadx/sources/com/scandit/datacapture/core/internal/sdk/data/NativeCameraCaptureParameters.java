package com.scandit.datacapture.core.internal.sdk.data;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeCameraCaptureParameters {

    @DjinniGenerated
    public static final class CppProxy extends NativeCameraCaptureParameters {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_clear(long j2);

        private native float native_getFloatForKeyOr(long j2, NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, float f2);

        private native long native_getInt64ForKeyOr(long j2, NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, long j3);

        private native void native_insertBool(long j2, NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, boolean z2);

        private native void native_insertFloat(long j2, NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, float f2);

        private native void native_insertInt64(long j2, NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, long j3);

        @Override // com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters
        public void clear() {
            native_clear(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters
        public float getFloatForKeyOr(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, float f2) {
            return native_getFloatForKeyOr(this.nativeRef, nativeCameraCaptureParameterKey, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters
        public long getInt64ForKeyOr(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, long j2) {
            return native_getInt64ForKeyOr(this.nativeRef, nativeCameraCaptureParameterKey, j2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters
        public void insertBool(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, boolean z2) {
            native_insertBool(this.nativeRef, nativeCameraCaptureParameterKey, z2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters
        public void insertFloat(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, float f2) {
            native_insertFloat(this.nativeRef, nativeCameraCaptureParameterKey, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters
        public void insertInt64(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, long j2) {
            native_insertInt64(this.nativeRef, nativeCameraCaptureParameterKey, j2);
        }
    }

    public static native NativeCameraCaptureParameters create();

    public abstract void clear();

    public abstract float getFloatForKeyOr(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, float f2);

    public abstract long getInt64ForKeyOr(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, long j2);

    public abstract void insertBool(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, boolean z2);

    public abstract void insertFloat(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, float f2);

    public abstract void insertInt64(NativeCameraCaptureParameterKey nativeCameraCaptureParameterKey, long j2);
}
