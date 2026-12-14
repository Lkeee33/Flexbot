package com.scandit.datacapture.barcode.tracking.internal.module.data;

import com.scandit.datacapture.barcode.internal.sdk.data.NativeBarcode;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeCluster {

    @DjinniGenerated
    public static final class CppProxy extends NativeCluster {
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

        private native ArrayList<NativeBarcode> native_getBarcodes(long j2);

        private native int native_getIdentifier(long j2);

        private native Quadrilateral native_getLocationIgnoringLicense(long j2);

        private native String native_getUtf8String(long j2);

        @Override // com.scandit.datacapture.barcode.tracking.internal.module.data.NativeCluster
        public ArrayList<NativeBarcode> getBarcodes() {
            return native_getBarcodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.tracking.internal.module.data.NativeCluster
        public int getIdentifier() {
            return native_getIdentifier(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.tracking.internal.module.data.NativeCluster
        public Quadrilateral getLocationIgnoringLicense() {
            return native_getLocationIgnoringLicense(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.tracking.internal.module.data.NativeCluster
        public String getUtf8String() {
            return native_getUtf8String(this.nativeRef);
        }
    }

    public abstract ArrayList<NativeBarcode> getBarcodes();

    public abstract int getIdentifier();

    public abstract Quadrilateral getLocationIgnoringLicense();

    public abstract String getUtf8String();
}
