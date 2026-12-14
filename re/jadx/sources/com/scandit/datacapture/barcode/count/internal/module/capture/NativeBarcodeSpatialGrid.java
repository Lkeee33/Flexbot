package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.barcode.count.capture.Coordinate2d;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import com.scandit.djinni.ext.ResultOrError;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeSpatialGrid {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeSpatialGrid {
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

        private native ArrayList<NativeBarcodeSpatialGridElement> native_column(long j2, int i2);

        private native int native_columns(long j2);

        private native ArrayList<Coordinate2d> native_coordinatesForElement(long j2, NativeBarcodeSpatialGridElement nativeBarcodeSpatialGridElement);

        private native NativeBarcodeSpatialGridElement native_elementAt(long j2, int i2, int i3);

        private native ArrayList<NativeBarcodeSpatialGridElement> native_row(long j2, int i2);

        private native int native_rows(long j2);

        private native ResultOrError<Boolean, String> native_swapElementsAtCoordinates(long j2, int i2, int i3, int i4, int i5);

        private native ResultOrError<Boolean, String> native_swapSubsAtCoordinates(long j2, int i2, int i3, int i4, int i5);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public ArrayList<NativeBarcodeSpatialGridElement> column(int i2) {
            return native_column(this.nativeRef, i2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public int columns() {
            return native_columns(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public ArrayList<Coordinate2d> coordinatesForElement(NativeBarcodeSpatialGridElement nativeBarcodeSpatialGridElement) {
            return native_coordinatesForElement(this.nativeRef, nativeBarcodeSpatialGridElement);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public NativeBarcodeSpatialGridElement elementAt(int i2, int i3) {
            return native_elementAt(this.nativeRef, i2, i3);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public ArrayList<NativeBarcodeSpatialGridElement> row(int i2) {
            return native_row(this.nativeRef, i2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public int rows() {
            return native_rows(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public ResultOrError<Boolean, String> swapElementsAtCoordinates(int i2, int i3, int i4, int i5) {
            return native_swapElementsAtCoordinates(this.nativeRef, i2, i3, i4, i5);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public ResultOrError<Boolean, String> swapSubsAtCoordinates(int i2, int i3, int i4, int i5) {
            return native_swapSubsAtCoordinates(this.nativeRef, i2, i3, i4, i5);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public abstract ArrayList<NativeBarcodeSpatialGridElement> column(int i2);

    public abstract int columns();

    public abstract ArrayList<Coordinate2d> coordinatesForElement(NativeBarcodeSpatialGridElement nativeBarcodeSpatialGridElement);

    public abstract NativeBarcodeSpatialGridElement elementAt(int i2, int i3);

    public abstract ArrayList<NativeBarcodeSpatialGridElement> row(int i2);

    public abstract int rows();

    public abstract ResultOrError<Boolean, String> swapElementsAtCoordinates(int i2, int i3, int i4, int i5);

    public abstract ResultOrError<Boolean, String> swapSubsAtCoordinates(int i2, int i3, int i4, int i5);

    public abstract String toJson();
}
