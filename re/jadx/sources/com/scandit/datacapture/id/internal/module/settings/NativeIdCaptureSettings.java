package com.scandit.datacapture.id.internal.module.settings;

import com.scandit.datacapture.id.data.IdAnonymizationMode;
import com.scandit.datacapture.id.data.IdImageType;
import com.scandit.datacapture.id.internal.module.data.NativeBlinkIdSettings;
import com.scandit.datacapture.id.internal.module.data.NativeDuration;
import com.scandit.datacapture.id.internal.module.data.NativeIdCaptureDocumentsSelection;
import com.scandit.datacapture.id.internal.module.data.NativeIdCaptureScannerType;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureSettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdCaptureSettings {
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

        private native NativeIdCaptureDocumentsSelection native_getAcceptedDocuments(long j2);

        private native IdAnonymizationMode native_getAnonymizationMode(long j2);

        private native NativeBlinkIdSettings native_getBlinkIdSettings(long j2);

        private native Boolean native_getBoolProperty(long j2, String str);

        private native Integer native_getIntProperty(long j2, String str);

        private native String native_getLicenseKey(long j2);

        private native String native_getLicensee(long j2);

        private native NativeIdCaptureDocumentsSelection native_getRejectedDocuments(long j2);

        private native NativeIdCaptureScannerType native_getScannerType(long j2);

        private native boolean native_getShouldPassImageTypeToResult(long j2, IdImageType idImageType);

        private native String native_getStringProperty(long j2, String str);

        private native void native_setAcceptedDocuments(long j2, NativeIdCaptureDocumentsSelection nativeIdCaptureDocumentsSelection);

        private native void native_setAnonymizationMode(long j2, IdAnonymizationMode idAnonymizationMode);

        private native void native_setBoolProperty(long j2, String str, boolean z2);

        private native void native_setDecodeEuropeanDlBack(long j2, boolean z2);

        private native void native_setDecodeIsoMobileDriverLicenses(long j2, boolean z2);

        private native void native_setDecodeMobileDriverLicenseViz(long j2, boolean z2);

        private native void native_setIntProperty(long j2, String str, int i2);

        private native void native_setLicenseKey(long j2, String str);

        private native void native_setLicensee(long j2, String str);

        private native void native_setNotifyOnSideCapture(long j2, boolean z2);

        private native void native_setRejectExpiredIds(long j2, boolean z2);

        private native void native_setRejectForgedAamvaBarcodes(long j2, boolean z2);

        private native void native_setRejectHolderBelowAge(long j2, Integer num);

        private native void native_setRejectIdsExpiringIn(long j2, NativeDuration nativeDuration);

        private native void native_setRejectInconsistentData(long j2, boolean z2);

        private native void native_setRejectNotRealIdCompliant(long j2, boolean z2);

        private native void native_setRejectVoidedIds(long j2, boolean z2);

        private native void native_setRejectedDocuments(long j2, NativeIdCaptureDocumentsSelection nativeIdCaptureDocumentsSelection);

        private native void native_setScannerType(long j2, NativeIdCaptureScannerType nativeIdCaptureScannerType);

        private native void native_setShouldPassImageTypeToResult(long j2, IdImageType idImageType, boolean z2);

        private native void native_setStringProperty(long j2, String str, String str2);

        private native boolean native_shouldDecodeEuropeanDlBack(long j2);

        private native boolean native_shouldDecodeIsoMobileDriverLicenses(long j2);

        private native boolean native_shouldDecodeMobileDriverLicenseViz(long j2);

        private native boolean native_shouldNotifyOnSideCapture(long j2);

        private native boolean native_shouldRejectExpiredIds(long j2);

        private native boolean native_shouldRejectForgedAamvaBarcodes(long j2);

        private native Integer native_shouldRejectHolderBelowAge(long j2);

        private native NativeDuration native_shouldRejectIdsExpiringIn(long j2);

        private native boolean native_shouldRejectInconsistentData(long j2);

        private native boolean native_shouldRejectNotRealIdCompliant(long j2);

        private native boolean native_shouldRejectVoidedIds(long j2);

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public NativeIdCaptureDocumentsSelection getAcceptedDocuments() {
            return native_getAcceptedDocuments(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public IdAnonymizationMode getAnonymizationMode() {
            return native_getAnonymizationMode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public NativeBlinkIdSettings getBlinkIdSettings() {
            return native_getBlinkIdSettings(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public Boolean getBoolProperty(String str) {
            return native_getBoolProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public Integer getIntProperty(String str) {
            return native_getIntProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public String getLicenseKey() {
            return native_getLicenseKey(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public String getLicensee() {
            return native_getLicensee(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public NativeIdCaptureDocumentsSelection getRejectedDocuments() {
            return native_getRejectedDocuments(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public NativeIdCaptureScannerType getScannerType() {
            return native_getScannerType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean getShouldPassImageTypeToResult(IdImageType idImageType) {
            return native_getShouldPassImageTypeToResult(this.nativeRef, idImageType);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public String getStringProperty(String str) {
            return native_getStringProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setAcceptedDocuments(NativeIdCaptureDocumentsSelection nativeIdCaptureDocumentsSelection) {
            native_setAcceptedDocuments(this.nativeRef, nativeIdCaptureDocumentsSelection);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setAnonymizationMode(IdAnonymizationMode idAnonymizationMode) {
            native_setAnonymizationMode(this.nativeRef, idAnonymizationMode);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setBoolProperty(String str, boolean z2) {
            native_setBoolProperty(this.nativeRef, str, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setDecodeEuropeanDlBack(boolean z2) {
            native_setDecodeEuropeanDlBack(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setDecodeIsoMobileDriverLicenses(boolean z2) {
            native_setDecodeIsoMobileDriverLicenses(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setDecodeMobileDriverLicenseViz(boolean z2) {
            native_setDecodeMobileDriverLicenseViz(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setIntProperty(String str, int i2) {
            native_setIntProperty(this.nativeRef, str, i2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setLicenseKey(String str) {
            native_setLicenseKey(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setLicensee(String str) {
            native_setLicensee(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setNotifyOnSideCapture(boolean z2) {
            native_setNotifyOnSideCapture(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectExpiredIds(boolean z2) {
            native_setRejectExpiredIds(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectForgedAamvaBarcodes(boolean z2) {
            native_setRejectForgedAamvaBarcodes(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectHolderBelowAge(Integer num) {
            native_setRejectHolderBelowAge(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectIdsExpiringIn(NativeDuration nativeDuration) {
            native_setRejectIdsExpiringIn(this.nativeRef, nativeDuration);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectInconsistentData(boolean z2) {
            native_setRejectInconsistentData(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectNotRealIdCompliant(boolean z2) {
            native_setRejectNotRealIdCompliant(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectVoidedIds(boolean z2) {
            native_setRejectVoidedIds(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setRejectedDocuments(NativeIdCaptureDocumentsSelection nativeIdCaptureDocumentsSelection) {
            native_setRejectedDocuments(this.nativeRef, nativeIdCaptureDocumentsSelection);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setScannerType(NativeIdCaptureScannerType nativeIdCaptureScannerType) {
            native_setScannerType(this.nativeRef, nativeIdCaptureScannerType);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setShouldPassImageTypeToResult(IdImageType idImageType, boolean z2) {
            native_setShouldPassImageTypeToResult(this.nativeRef, idImageType, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public void setStringProperty(String str, String str2) {
            native_setStringProperty(this.nativeRef, str, str2);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldDecodeEuropeanDlBack() {
            return native_shouldDecodeEuropeanDlBack(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldDecodeIsoMobileDriverLicenses() {
            return native_shouldDecodeIsoMobileDriverLicenses(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldDecodeMobileDriverLicenseViz() {
            return native_shouldDecodeMobileDriverLicenseViz(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldNotifyOnSideCapture() {
            return native_shouldNotifyOnSideCapture(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldRejectExpiredIds() {
            return native_shouldRejectExpiredIds(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldRejectForgedAamvaBarcodes() {
            return native_shouldRejectForgedAamvaBarcodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public Integer shouldRejectHolderBelowAge() {
            return native_shouldRejectHolderBelowAge(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public NativeDuration shouldRejectIdsExpiringIn() {
            return native_shouldRejectIdsExpiringIn(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldRejectInconsistentData() {
            return native_shouldRejectInconsistentData(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldRejectNotRealIdCompliant() {
            return native_shouldRejectNotRealIdCompliant(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings
        public boolean shouldRejectVoidedIds() {
            return native_shouldRejectVoidedIds(this.nativeRef);
        }
    }

    public static native NativeIdCaptureSettings create();

    public abstract NativeIdCaptureDocumentsSelection getAcceptedDocuments();

    public abstract IdAnonymizationMode getAnonymizationMode();

    public abstract NativeBlinkIdSettings getBlinkIdSettings();

    public abstract Boolean getBoolProperty(String str);

    public abstract Integer getIntProperty(String str);

    public abstract String getLicenseKey();

    public abstract String getLicensee();

    public abstract NativeIdCaptureDocumentsSelection getRejectedDocuments();

    public abstract NativeIdCaptureScannerType getScannerType();

    public abstract boolean getShouldPassImageTypeToResult(IdImageType idImageType);

    public abstract String getStringProperty(String str);

    public abstract void setAcceptedDocuments(NativeIdCaptureDocumentsSelection nativeIdCaptureDocumentsSelection);

    public abstract void setAnonymizationMode(IdAnonymizationMode idAnonymizationMode);

    public abstract void setBoolProperty(String str, boolean z2);

    public abstract void setDecodeEuropeanDlBack(boolean z2);

    public abstract void setDecodeIsoMobileDriverLicenses(boolean z2);

    public abstract void setDecodeMobileDriverLicenseViz(boolean z2);

    public abstract void setIntProperty(String str, int i2);

    public abstract void setLicenseKey(String str);

    public abstract void setLicensee(String str);

    public abstract void setNotifyOnSideCapture(boolean z2);

    public abstract void setRejectExpiredIds(boolean z2);

    public abstract void setRejectForgedAamvaBarcodes(boolean z2);

    public abstract void setRejectHolderBelowAge(Integer num);

    public abstract void setRejectIdsExpiringIn(NativeDuration nativeDuration);

    public abstract void setRejectInconsistentData(boolean z2);

    public abstract void setRejectNotRealIdCompliant(boolean z2);

    public abstract void setRejectVoidedIds(boolean z2);

    public abstract void setRejectedDocuments(NativeIdCaptureDocumentsSelection nativeIdCaptureDocumentsSelection);

    public abstract void setScannerType(NativeIdCaptureScannerType nativeIdCaptureScannerType);

    public abstract void setShouldPassImageTypeToResult(IdImageType idImageType, boolean z2);

    public abstract void setStringProperty(String str, String str2);

    public abstract boolean shouldDecodeEuropeanDlBack();

    public abstract boolean shouldDecodeIsoMobileDriverLicenses();

    public abstract boolean shouldDecodeMobileDriverLicenseViz();

    public abstract boolean shouldNotifyOnSideCapture();

    public abstract boolean shouldRejectExpiredIds();

    public abstract boolean shouldRejectForgedAamvaBarcodes();

    public abstract Integer shouldRejectHolderBelowAge();

    public abstract NativeDuration shouldRejectIdsExpiringIn();

    public abstract boolean shouldRejectInconsistentData();

    public abstract boolean shouldRejectNotRealIdCompliant();

    public abstract boolean shouldRejectVoidedIds();
}
