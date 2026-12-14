package com.scandit.datacapture.barcode.internal.module.find.capture;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeFindSession {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeFindSession {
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

        private native HashSet<NativeBarcodeFindItem> native_getAllFoundItems(long j2);

        private native HashSet<NativeBarcodeFindItem> native_getFoundItemsInLastProcessedFrame(long j2);

        private native HashMap<Integer, NativeTrackedBarcode> native_getFoundTrackedBarcodes(long j2);

        private native HashMap<Integer, NativeTrackedBarcode> native_getTrackedBarcodes(long j2);

        private native byte[] native_getTransformedDataForData(long j2, byte[] bArr);

        private native String native_toPublicJson(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindSession
        public HashSet<NativeBarcodeFindItem> getAllFoundItems() {
            return native_getAllFoundItems(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindSession
        public HashSet<NativeBarcodeFindItem> getFoundItemsInLastProcessedFrame() {
            return native_getFoundItemsInLastProcessedFrame(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindSession
        public HashMap<Integer, NativeTrackedBarcode> getFoundTrackedBarcodes() {
            return native_getFoundTrackedBarcodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindSession
        public HashMap<Integer, NativeTrackedBarcode> getTrackedBarcodes() {
            return native_getTrackedBarcodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindSession
        public byte[] getTransformedDataForData(byte[] bArr) {
            return native_getTransformedDataForData(this.nativeRef, bArr);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFindSession
        public String toPublicJson() {
            return native_toPublicJson(this.nativeRef);
        }
    }

    public abstract HashSet<NativeBarcodeFindItem> getAllFoundItems();

    public abstract HashSet<NativeBarcodeFindItem> getFoundItemsInLastProcessedFrame();

    public abstract HashMap<Integer, NativeTrackedBarcode> getFoundTrackedBarcodes();

    public abstract HashMap<Integer, NativeTrackedBarcode> getTrackedBarcodes();

    public abstract byte[] getTransformedDataForData(byte[] bArr);

    public abstract String toPublicJson();
}
