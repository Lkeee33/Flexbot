package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.barcode.data.Symbology;
import com.scandit.datacapture.barcode.filter.capture.NativeBarcodeFilterSettings;
import com.scandit.datacapture.barcode.internal.module.capture.NativeSymbologySettings;
import com.scandit.datacapture.core.data.ClusteringMode;
import com.scandit.datacapture.core.internal.sdk.engine.NativeProperty;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeCountSettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeCountSettings {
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

        private native void native_enableSymbologies(long j2, HashSet<Symbology> hashSet);

        private native boolean native_expectsOnlyUniqueBarcodes(long j2);

        private native HashMap<String, ArrayList<NativeProperty>> native_getAllProperties(long j2);

        private native Boolean native_getBoolProperty(long j2, String str);

        private native ClusteringMode native_getClusteringMode(long j2);

        private native boolean native_getEnableUnrecognizedBarcodeDetection(long j2);

        private native HashSet<Symbology> native_getEnabledSymbologies(long j2);

        private native NativeBarcodeFilterSettings native_getFilterSettings(long j2);

        private native Integer native_getIntProperty(long j2, String str);

        private native boolean native_getMappingEnabled(long j2);

        private native boolean native_getShouldUseIMUData(long j2);

        private native NativeSymbologySettings native_getSymbologySettings(long j2, Symbology symbology);

        private native void native_setBoolProperty(long j2, String str, boolean z2);

        private native void native_setClusteringMode(long j2, ClusteringMode clusteringMode);

        private native void native_setEnableUnrecognizedBarcodeDetection(long j2, boolean z2);

        private native void native_setExpectsOnlyUniqueBarcodes(long j2, boolean z2);

        private native void native_setIntProperty(long j2, String str, int i2);

        private native void native_setMappingEnabled(long j2, boolean z2);

        private native void native_setShouldDisableModeWhenCaptureListCompleted(long j2, boolean z2);

        private native void native_setShouldUseIMUData(long j2, boolean z2);

        private native void native_setSymbologyEnabled(long j2, Symbology symbology, boolean z2);

        private native boolean native_shouldDisableModeWhenCaptureListCompleted(long j2);

        private native void native_updateFromJson(long j2, NativeJsonValue nativeJsonValue);

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void enableSymbologies(HashSet<Symbology> hashSet) {
            native_enableSymbologies(this.nativeRef, hashSet);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public boolean expectsOnlyUniqueBarcodes() {
            return native_expectsOnlyUniqueBarcodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public HashMap<String, ArrayList<NativeProperty>> getAllProperties() {
            return native_getAllProperties(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public Boolean getBoolProperty(String str) {
            return native_getBoolProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public ClusteringMode getClusteringMode() {
            return native_getClusteringMode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public boolean getEnableUnrecognizedBarcodeDetection() {
            return native_getEnableUnrecognizedBarcodeDetection(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public HashSet<Symbology> getEnabledSymbologies() {
            return native_getEnabledSymbologies(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public NativeBarcodeFilterSettings getFilterSettings() {
            return native_getFilterSettings(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public Integer getIntProperty(String str) {
            return native_getIntProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public boolean getMappingEnabled() {
            return native_getMappingEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public boolean getShouldUseIMUData() {
            return native_getShouldUseIMUData(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public NativeSymbologySettings getSymbologySettings(Symbology symbology) {
            return native_getSymbologySettings(this.nativeRef, symbology);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setBoolProperty(String str, boolean z2) {
            native_setBoolProperty(this.nativeRef, str, z2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setClusteringMode(ClusteringMode clusteringMode) {
            native_setClusteringMode(this.nativeRef, clusteringMode);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setEnableUnrecognizedBarcodeDetection(boolean z2) {
            native_setEnableUnrecognizedBarcodeDetection(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setExpectsOnlyUniqueBarcodes(boolean z2) {
            native_setExpectsOnlyUniqueBarcodes(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setIntProperty(String str, int i2) {
            native_setIntProperty(this.nativeRef, str, i2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setMappingEnabled(boolean z2) {
            native_setMappingEnabled(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setShouldDisableModeWhenCaptureListCompleted(boolean z2) {
            native_setShouldDisableModeWhenCaptureListCompleted(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setShouldUseIMUData(boolean z2) {
            native_setShouldUseIMUData(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void setSymbologyEnabled(Symbology symbology, boolean z2) {
            native_setSymbologyEnabled(this.nativeRef, symbology, z2);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public boolean shouldDisableModeWhenCaptureListCompleted() {
            return native_shouldDisableModeWhenCaptureListCompleted(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings
        public void updateFromJson(NativeJsonValue nativeJsonValue) {
            native_updateFromJson(this.nativeRef, nativeJsonValue);
        }
    }

    public static native NativeBarcodeCountSettings create();

    public static native NativeBarcodeCountSettings fromJson(NativeJsonValue nativeJsonValue);

    public abstract void enableSymbologies(HashSet<Symbology> hashSet);

    public abstract boolean expectsOnlyUniqueBarcodes();

    public abstract HashMap<String, ArrayList<NativeProperty>> getAllProperties();

    public abstract Boolean getBoolProperty(String str);

    public abstract ClusteringMode getClusteringMode();

    public abstract boolean getEnableUnrecognizedBarcodeDetection();

    public abstract HashSet<Symbology> getEnabledSymbologies();

    public abstract NativeBarcodeFilterSettings getFilterSettings();

    public abstract Integer getIntProperty(String str);

    public abstract boolean getMappingEnabled();

    public abstract boolean getShouldUseIMUData();

    public abstract NativeSymbologySettings getSymbologySettings(Symbology symbology);

    public abstract void setBoolProperty(String str, boolean z2);

    public abstract void setClusteringMode(ClusteringMode clusteringMode);

    public abstract void setEnableUnrecognizedBarcodeDetection(boolean z2);

    public abstract void setExpectsOnlyUniqueBarcodes(boolean z2);

    public abstract void setIntProperty(String str, int i2);

    public abstract void setMappingEnabled(boolean z2);

    public abstract void setShouldDisableModeWhenCaptureListCompleted(boolean z2);

    public abstract void setShouldUseIMUData(boolean z2);

    public abstract void setSymbologyEnabled(Symbology symbology, boolean z2);

    public abstract boolean shouldDisableModeWhenCaptureListCompleted();

    public abstract void updateFromJson(NativeJsonValue nativeJsonValue);
}
