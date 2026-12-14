package com.scandit.datacapture.barcode.internal.sdk.data;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeArucoMarker {

    @DjinniGenerated
    public static final class CppProxy extends NativeArucoMarker {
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

        private native byte[] native_getBits(long j2);

        private native int native_getSize(long j2);

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeArucoMarker
        public byte[] getBits() {
            return native_getBits(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeArucoMarker
        public int getSize() {
            return native_getSize(this.nativeRef);
        }
    }

    public static native NativeArucoMarker create(int i2, byte[] bArr);

    public abstract byte[] getBits();

    public abstract int getSize();
}
