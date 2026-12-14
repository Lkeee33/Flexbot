package com.scandit.datacapture.barcode.internal.module.find.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeFindItem {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeFindItem {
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

        private native int native_getCount(long j2);

        private native byte[] native_getFindableData(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindItem
        public int getCount() {
            return native_getCount(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindItem
        public byte[] getFindableData() {
            return native_getFindableData(this.nativeRef);
        }
    }

    public static native NativeBarcodeFindItem create(String str);

    public static native NativeBarcodeFindItem createWithRaw(byte[] bArr);

    public abstract int getCount();

    public abstract byte[] getFindableData();
}
