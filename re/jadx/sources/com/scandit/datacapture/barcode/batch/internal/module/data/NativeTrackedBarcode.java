package com.scandit.datacapture.barcode.batch.internal.module.data;

import com.scandit.datacapture.barcode.internal.sdk.data.NativeBarcode;
import com.scandit.datacapture.core.common.geometry.Anchor;
import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeTrackedBarcode {

    @DjinniGenerated
    public static final class CppProxy extends NativeTrackedBarcode {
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

        private native Point native_getAnchorPosition(long j2, Anchor anchor);

        private native Point native_getAnchorPositionIgnoringLicense(long j2, Anchor anchor);

        private native NativeBarcode native_getBarcode(long j2);

        private native Integer native_getClusterIdentifier(long j2);

        private native int native_getIdentifier(long j2);

        private native Quadrilateral native_getLocation(long j2);

        private native Quadrilateral native_getLocationIgnoringLicense(long j2);

        private native float native_getPixelsPerElement(long j2);

        private native boolean native_hasCluster(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public Point getAnchorPosition(Anchor anchor) {
            return native_getAnchorPosition(this.nativeRef, anchor);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public Point getAnchorPositionIgnoringLicense(Anchor anchor) {
            return native_getAnchorPositionIgnoringLicense(this.nativeRef, anchor);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public NativeBarcode getBarcode() {
            return native_getBarcode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public Integer getClusterIdentifier() {
            return native_getClusterIdentifier(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public int getIdentifier() {
            return native_getIdentifier(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public Quadrilateral getLocation() {
            return native_getLocation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public Quadrilateral getLocationIgnoringLicense() {
            return native_getLocationIgnoringLicense(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public float getPixelsPerElement() {
            return native_getPixelsPerElement(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public boolean hasCluster() {
            return native_hasCluster(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public abstract Point getAnchorPosition(Anchor anchor);

    public abstract Point getAnchorPositionIgnoringLicense(Anchor anchor);

    public abstract NativeBarcode getBarcode();

    public abstract Integer getClusterIdentifier();

    public abstract int getIdentifier();

    public abstract Quadrilateral getLocation();

    public abstract Quadrilateral getLocationIgnoringLicense();

    public abstract float getPixelsPerElement();

    public abstract boolean hasCluster();

    public abstract String toJson();
}
