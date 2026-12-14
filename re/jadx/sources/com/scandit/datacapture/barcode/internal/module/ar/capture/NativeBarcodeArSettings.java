package com.scandit.datacapture.barcode.internal.module.ar.capture;

import com.scandit.datacapture.barcode.data.Symbology;
import com.scandit.datacapture.barcode.internal.module.capture.NativeSymbologySettings;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeArSettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeArSettings {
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

        private native Boolean native_getBoolProperty(long j2, String str);

        private native HashSet<Symbology> native_getEnabledSymbologies(long j2);

        private native Integer native_getIntProperty(long j2, String str);

        private native NativeSymbologySettings native_getSymbologySettings(long j2, Symbology symbology);

        private native void native_setBoolProperty(long j2, String str, boolean z2);

        private native void native_setExpectsOnlyUniqueBarcodes(long j2, boolean z2);

        private native void native_setIntProperty(long j2, String str, int i2);

        private native void native_setSymbologyEnabled(long j2, Symbology symbology, boolean z2);

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public void enableSymbologies(HashSet<Symbology> hashSet) {
            native_enableSymbologies(this.nativeRef, hashSet);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public boolean expectsOnlyUniqueBarcodes() {
            return native_expectsOnlyUniqueBarcodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public Boolean getBoolProperty(String str) {
            return native_getBoolProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public HashSet<Symbology> getEnabledSymbologies() {
            return native_getEnabledSymbologies(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public Integer getIntProperty(String str) {
            return native_getIntProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public NativeSymbologySettings getSymbologySettings(Symbology symbology) {
            return native_getSymbologySettings(this.nativeRef, symbology);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public void setBoolProperty(String str, boolean z2) {
            native_setBoolProperty(this.nativeRef, str, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public void setExpectsOnlyUniqueBarcodes(boolean z2) {
            native_setExpectsOnlyUniqueBarcodes(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public void setIntProperty(String str, int i2) {
            native_setIntProperty(this.nativeRef, str, i2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings
        public void setSymbologyEnabled(Symbology symbology, boolean z2) {
            native_setSymbologyEnabled(this.nativeRef, symbology, z2);
        }
    }

    public static native NativeBarcodeArSettings create();

    public static native NativeBarcodeArSettings fromJson(NativeJsonValue nativeJsonValue);

    public abstract void enableSymbologies(HashSet<Symbology> hashSet);

    public abstract boolean expectsOnlyUniqueBarcodes();

    public abstract Boolean getBoolProperty(String str);

    public abstract HashSet<Symbology> getEnabledSymbologies();

    public abstract Integer getIntProperty(String str);

    public abstract NativeSymbologySettings getSymbologySettings(Symbology symbology);

    public abstract void setBoolProperty(String str, boolean z2);

    public abstract void setExpectsOnlyUniqueBarcodes(boolean z2);

    public abstract void setIntProperty(String str, int i2);

    public abstract void setSymbologyEnabled(Symbology symbology, boolean z2);
}
