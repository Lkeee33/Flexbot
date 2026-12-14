package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import com.scandit.datacapture.id.data.RegionSpecificSubtype;
import com.scandit.datacapture.id.data.Sex;
import com.scandit.datacapture.id.data.UsRealIdStatus;
import com.scandit.datacapture.id.internal.module.verification.NativeVerificationResult;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeCapturedId {

    @DjinniGenerated
    public static final class CppProxy extends NativeCapturedId {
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

        private native String native_getAddress(long j2);

        private native Integer native_getAge(long j2);

        private native NativeBarcodeResult native_getBarcodeResult(long j2);

        private native NativeDate native_getDateOfBirth(long j2);

        private native NativeDate native_getDateOfExpiry(long j2);

        private native NativeDate native_getDateOfIssue(long j2);

        private native String native_getDocumentAdditionalNumber(long j2);

        private native String native_getDocumentNumber(long j2);

        private native RegionSpecificSubtype native_getDocumentSubtype(long j2);

        private native IdCaptureDocumentType native_getDocumentType(long j2);

        private native String native_getFirstName(long j2);

        private native String native_getFullName(long j2);

        private native NativeIdImages native_getImages(long j2);

        private native IdCaptureRegion native_getIssuingCountry(long j2);

        private native String native_getIssuingCountryIso(long j2);

        private native String native_getLastName(long j2);

        private native Quadrilateral native_getLocation(long j2);

        private native NativeMobileDocumentResult native_getMobileDocumentResult(long j2);

        private native NativeMrzResult native_getMrzResult(long j2);

        private native String native_getNationality(long j2);

        private native String native_getSecondaryLastName(long j2);

        private native String native_getSex(long j2);

        private native Sex native_getSexType(long j2);

        private native UsRealIdStatus native_getUsRealIdStatus(long j2);

        private native NativeVerificationResult native_getVerificationResult(long j2);

        private native NativeVizResult native_getVizResult(long j2);

        private native Boolean native_isExpired(long j2);

        private native boolean native_isRegionSpecific(long j2, RegionSpecificSubtype regionSpecificSubtype);

        private native void native_setBarcodeResult(long j2, NativeBarcodeResult nativeBarcodeResult);

        private native void native_setImages(long j2, NativeIdImages nativeIdImages);

        private native void native_setLocation(long j2, Quadrilateral quadrilateral);

        private native void native_setMobileDocumentResult(long j2, NativeMobileDocumentResult nativeMobileDocumentResult);

        private native void native_setMrzResult(long j2, NativeMrzResult nativeMrzResult);

        private native void native_setVerificationResult(long j2, NativeVerificationResult nativeVerificationResult);

        private native void native_setVizResult(long j2, NativeVizResult nativeVizResult);

        private native String native_toJson(long j2, NativeIdCaptureFrameDataSerializer nativeIdCaptureFrameDataSerializer);

        private native String native_toJsonWithoutImages(long j2);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getAddress() {
            return native_getAddress(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public Integer getAge() {
            return native_getAge(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeBarcodeResult getBarcodeResult() {
            return native_getBarcodeResult(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeDate getDateOfBirth() {
            return native_getDateOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeDate getDateOfExpiry() {
            return native_getDateOfExpiry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeDate getDateOfIssue() {
            return native_getDateOfIssue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getDocumentAdditionalNumber() {
            return native_getDocumentAdditionalNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getDocumentNumber() {
            return native_getDocumentNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public RegionSpecificSubtype getDocumentSubtype() {
            return native_getDocumentSubtype(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public IdCaptureDocumentType getDocumentType() {
            return native_getDocumentType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getFirstName() {
            return native_getFirstName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getFullName() {
            return native_getFullName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeIdImages getImages() {
            return native_getImages(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public IdCaptureRegion getIssuingCountry() {
            return native_getIssuingCountry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getIssuingCountryIso() {
            return native_getIssuingCountryIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getLastName() {
            return native_getLastName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public Quadrilateral getLocation() {
            return native_getLocation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeMobileDocumentResult getMobileDocumentResult() {
            return native_getMobileDocumentResult(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeMrzResult getMrzResult() {
            return native_getMrzResult(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getNationality() {
            return native_getNationality(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getSecondaryLastName() {
            return native_getSecondaryLastName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String getSex() {
            return native_getSex(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public Sex getSexType() {
            return native_getSexType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public UsRealIdStatus getUsRealIdStatus() {
            return native_getUsRealIdStatus(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeVerificationResult getVerificationResult() {
            return native_getVerificationResult(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public NativeVizResult getVizResult() {
            return native_getVizResult(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public Boolean isExpired() {
            return native_isExpired(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public boolean isRegionSpecific(RegionSpecificSubtype regionSpecificSubtype) {
            return native_isRegionSpecific(this.nativeRef, regionSpecificSubtype);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public void setBarcodeResult(NativeBarcodeResult nativeBarcodeResult) {
            native_setBarcodeResult(this.nativeRef, nativeBarcodeResult);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public void setImages(NativeIdImages nativeIdImages) {
            native_setImages(this.nativeRef, nativeIdImages);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public void setLocation(Quadrilateral quadrilateral) {
            native_setLocation(this.nativeRef, quadrilateral);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public void setMobileDocumentResult(NativeMobileDocumentResult nativeMobileDocumentResult) {
            native_setMobileDocumentResult(this.nativeRef, nativeMobileDocumentResult);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public void setMrzResult(NativeMrzResult nativeMrzResult) {
            native_setMrzResult(this.nativeRef, nativeMrzResult);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public void setVerificationResult(NativeVerificationResult nativeVerificationResult) {
            native_setVerificationResult(this.nativeRef, nativeVerificationResult);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public void setVizResult(NativeVizResult nativeVizResult) {
            native_setVizResult(this.nativeRef, nativeVizResult);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String toJson(NativeIdCaptureFrameDataSerializer nativeIdCaptureFrameDataSerializer) {
            return native_toJson(this.nativeRef, nativeIdCaptureFrameDataSerializer);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeCapturedId
        public String toJsonWithoutImages() {
            return native_toJsonWithoutImages(this.nativeRef);
        }
    }

    public static native NativeCapturedId create();

    public static native NativeCapturedId createFromJsonValue(NativeJsonValue nativeJsonValue);

    public abstract String getAddress();

    public abstract Integer getAge();

    public abstract NativeBarcodeResult getBarcodeResult();

    public abstract NativeDate getDateOfBirth();

    public abstract NativeDate getDateOfExpiry();

    public abstract NativeDate getDateOfIssue();

    public abstract String getDocumentAdditionalNumber();

    public abstract String getDocumentNumber();

    public abstract RegionSpecificSubtype getDocumentSubtype();

    public abstract IdCaptureDocumentType getDocumentType();

    public abstract String getFirstName();

    public abstract String getFullName();

    public abstract NativeIdImages getImages();

    public abstract IdCaptureRegion getIssuingCountry();

    public abstract String getIssuingCountryIso();

    public abstract String getLastName();

    public abstract Quadrilateral getLocation();

    public abstract NativeMobileDocumentResult getMobileDocumentResult();

    public abstract NativeMrzResult getMrzResult();

    public abstract String getNationality();

    public abstract String getSecondaryLastName();

    public abstract String getSex();

    public abstract Sex getSexType();

    public abstract UsRealIdStatus getUsRealIdStatus();

    public abstract NativeVerificationResult getVerificationResult();

    public abstract NativeVizResult getVizResult();

    public abstract Boolean isExpired();

    public abstract boolean isRegionSpecific(RegionSpecificSubtype regionSpecificSubtype);

    public abstract void setBarcodeResult(NativeBarcodeResult nativeBarcodeResult);

    public abstract void setImages(NativeIdImages nativeIdImages);

    public abstract void setLocation(Quadrilateral quadrilateral);

    public abstract void setMobileDocumentResult(NativeMobileDocumentResult nativeMobileDocumentResult);

    public abstract void setMrzResult(NativeMrzResult nativeMrzResult);

    public abstract void setVerificationResult(NativeVerificationResult nativeVerificationResult);

    public abstract void setVizResult(NativeVizResult nativeVizResult);

    public abstract String toJson(NativeIdCaptureFrameDataSerializer nativeIdCaptureFrameDataSerializer);

    public abstract String toJsonWithoutImages();
}
