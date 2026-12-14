package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import com.scandit.datacapture.id.data.Sex;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeMrzResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeMrzResult {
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

        private native String native_getCapturedMrz(long j2);

        private native NativeDate native_getDateOfBirth(long j2);

        private native NativeDate native_getDateOfExpiry(long j2);

        private native NativeDate native_getDateOfIssue(long j2);

        private native String native_getDocumentCode(long j2);

        private native String native_getDocumentNumber(long j2);

        private native IdCaptureDocumentType native_getDocumentType(long j2);

        private native String native_getFirstName(long j2);

        private native String native_getFullName(long j2);

        private native String native_getFullNameSimplifiedChinese(long j2);

        private native String native_getIssuingAuthorityCode(long j2);

        private native IdCaptureRegion native_getIssuingCountry(long j2);

        private native String native_getIssuingCountryIso(long j2);

        private native String native_getLastName(long j2);

        private native boolean native_getNamesAreTruncated(long j2);

        private native String native_getNationality(long j2);

        private native Integer native_getOmittedCharacterCountInGbkName(long j2);

        private native Integer native_getOmittedNameCount(long j2);

        private native String native_getOptional(long j2);

        private native String native_getOptional1(long j2);

        private native String native_getOptionalDataInLine1(long j2);

        private native String native_getOptionalDataInLine2(long j2);

        private native NativeDate native_getPassportDateOfExpiry(long j2);

        private native String native_getPassportIssuerIso(long j2);

        private native String native_getPassportNumber(long j2);

        private native String native_getPersonalIdNumber(long j2);

        private native Integer native_getRenewalTimes(long j2);

        private native String native_getSex(long j2);

        private native Sex native_getSexType(long j2);

        private native void native_setAddress(long j2, String str);

        private native void native_setCapturedMrz(long j2, String str);

        private native void native_setDateOfBirth(long j2, NativeDate nativeDate);

        private native void native_setDateOfExpiry(long j2, NativeDate nativeDate);

        private native void native_setDateOfIssue(long j2, NativeDate nativeDate);

        private native void native_setDocumentCode(long j2, String str);

        private native void native_setDocumentNumber(long j2, String str);

        private native void native_setDocumentType(long j2, IdCaptureDocumentType idCaptureDocumentType);

        private native void native_setFirstName(long j2, String str);

        private native void native_setFullName(long j2, String str);

        private native void native_setFullNameSimplifiedChinese(long j2, String str);

        private native void native_setIssuingAuthorityCode(long j2, String str);

        private native void native_setIssuingCountry(long j2, IdCaptureRegion idCaptureRegion);

        private native void native_setIssuingCountryIso(long j2, String str);

        private native void native_setLastName(long j2, String str);

        private native void native_setNamesAreTruncated(long j2, boolean z2);

        private native void native_setNationality(long j2, String str);

        private native void native_setOmittedCharacterCountInGbkName(long j2, Integer num);

        private native void native_setOmittedNameCount(long j2, Integer num);

        private native void native_setOptional(long j2, String str);

        private native void native_setOptional1(long j2, String str);

        private native void native_setOptionalDataInLine1(long j2, String str);

        private native void native_setOptionalDataInLine2(long j2, String str);

        private native void native_setPassportDateOfExpiry(long j2, NativeDate nativeDate);

        private native void native_setPassportIssuerIso(long j2, String str);

        private native void native_setPassportNumber(long j2, String str);

        private native void native_setPersonalIdNumber(long j2, String str);

        private native void native_setRenewalTimes(long j2, Integer num);

        private native void native_setSex(long j2, String str);

        private native void native_setSexType(long j2, Sex sex);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getAddress() {
            return native_getAddress(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getCapturedMrz() {
            return native_getCapturedMrz(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public NativeDate getDateOfBirth() {
            return native_getDateOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public NativeDate getDateOfExpiry() {
            return native_getDateOfExpiry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public NativeDate getDateOfIssue() {
            return native_getDateOfIssue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getDocumentCode() {
            return native_getDocumentCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getDocumentNumber() {
            return native_getDocumentNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public IdCaptureDocumentType getDocumentType() {
            return native_getDocumentType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getFirstName() {
            return native_getFirstName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getFullName() {
            return native_getFullName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getFullNameSimplifiedChinese() {
            return native_getFullNameSimplifiedChinese(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getIssuingAuthorityCode() {
            return native_getIssuingAuthorityCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public IdCaptureRegion getIssuingCountry() {
            return native_getIssuingCountry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getIssuingCountryIso() {
            return native_getIssuingCountryIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getLastName() {
            return native_getLastName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public boolean getNamesAreTruncated() {
            return native_getNamesAreTruncated(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getNationality() {
            return native_getNationality(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public Integer getOmittedCharacterCountInGbkName() {
            return native_getOmittedCharacterCountInGbkName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public Integer getOmittedNameCount() {
            return native_getOmittedNameCount(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getOptional() {
            return native_getOptional(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getOptional1() {
            return native_getOptional1(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getOptionalDataInLine1() {
            return native_getOptionalDataInLine1(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getOptionalDataInLine2() {
            return native_getOptionalDataInLine2(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public NativeDate getPassportDateOfExpiry() {
            return native_getPassportDateOfExpiry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getPassportIssuerIso() {
            return native_getPassportIssuerIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getPassportNumber() {
            return native_getPassportNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getPersonalIdNumber() {
            return native_getPersonalIdNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public Integer getRenewalTimes() {
            return native_getRenewalTimes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public String getSex() {
            return native_getSex(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public Sex getSexType() {
            return native_getSexType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setAddress(String str) {
            native_setAddress(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setCapturedMrz(String str) {
            native_setCapturedMrz(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setDateOfBirth(NativeDate nativeDate) {
            native_setDateOfBirth(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setDateOfExpiry(NativeDate nativeDate) {
            native_setDateOfExpiry(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setDateOfIssue(NativeDate nativeDate) {
            native_setDateOfIssue(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setDocumentCode(String str) {
            native_setDocumentCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setDocumentNumber(String str) {
            native_setDocumentNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setDocumentType(IdCaptureDocumentType idCaptureDocumentType) {
            native_setDocumentType(this.nativeRef, idCaptureDocumentType);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setFirstName(String str) {
            native_setFirstName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setFullName(String str) {
            native_setFullName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setFullNameSimplifiedChinese(String str) {
            native_setFullNameSimplifiedChinese(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setIssuingAuthorityCode(String str) {
            native_setIssuingAuthorityCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setIssuingCountry(IdCaptureRegion idCaptureRegion) {
            native_setIssuingCountry(this.nativeRef, idCaptureRegion);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setIssuingCountryIso(String str) {
            native_setIssuingCountryIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setLastName(String str) {
            native_setLastName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setNamesAreTruncated(boolean z2) {
            native_setNamesAreTruncated(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setNationality(String str) {
            native_setNationality(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setOmittedCharacterCountInGbkName(Integer num) {
            native_setOmittedCharacterCountInGbkName(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setOmittedNameCount(Integer num) {
            native_setOmittedNameCount(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setOptional(String str) {
            native_setOptional(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setOptional1(String str) {
            native_setOptional1(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setOptionalDataInLine1(String str) {
            native_setOptionalDataInLine1(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setOptionalDataInLine2(String str) {
            native_setOptionalDataInLine2(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setPassportDateOfExpiry(NativeDate nativeDate) {
            native_setPassportDateOfExpiry(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setPassportIssuerIso(String str) {
            native_setPassportIssuerIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setPassportNumber(String str) {
            native_setPassportNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setPersonalIdNumber(String str) {
            native_setPersonalIdNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setRenewalTimes(Integer num) {
            native_setRenewalTimes(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setSex(String str) {
            native_setSex(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMrzResult
        public void setSexType(Sex sex) {
            native_setSexType(this.nativeRef, sex);
        }
    }

    public static native NativeMrzResult create();

    public abstract String getAddress();

    public abstract String getCapturedMrz();

    public abstract NativeDate getDateOfBirth();

    public abstract NativeDate getDateOfExpiry();

    public abstract NativeDate getDateOfIssue();

    public abstract String getDocumentCode();

    public abstract String getDocumentNumber();

    public abstract IdCaptureDocumentType getDocumentType();

    public abstract String getFirstName();

    public abstract String getFullName();

    public abstract String getFullNameSimplifiedChinese();

    public abstract String getIssuingAuthorityCode();

    public abstract IdCaptureRegion getIssuingCountry();

    public abstract String getIssuingCountryIso();

    public abstract String getLastName();

    public abstract boolean getNamesAreTruncated();

    public abstract String getNationality();

    public abstract Integer getOmittedCharacterCountInGbkName();

    public abstract Integer getOmittedNameCount();

    public abstract String getOptional();

    public abstract String getOptional1();

    public abstract String getOptionalDataInLine1();

    public abstract String getOptionalDataInLine2();

    public abstract NativeDate getPassportDateOfExpiry();

    public abstract String getPassportIssuerIso();

    public abstract String getPassportNumber();

    public abstract String getPersonalIdNumber();

    public abstract Integer getRenewalTimes();

    public abstract String getSex();

    public abstract Sex getSexType();

    public abstract void setAddress(String str);

    public abstract void setCapturedMrz(String str);

    public abstract void setDateOfBirth(NativeDate nativeDate);

    public abstract void setDateOfExpiry(NativeDate nativeDate);

    public abstract void setDateOfIssue(NativeDate nativeDate);

    public abstract void setDocumentCode(String str);

    public abstract void setDocumentNumber(String str);

    public abstract void setDocumentType(IdCaptureDocumentType idCaptureDocumentType);

    public abstract void setFirstName(String str);

    public abstract void setFullName(String str);

    public abstract void setFullNameSimplifiedChinese(String str);

    public abstract void setIssuingAuthorityCode(String str);

    public abstract void setIssuingCountry(IdCaptureRegion idCaptureRegion);

    public abstract void setIssuingCountryIso(String str);

    public abstract void setLastName(String str);

    public abstract void setNamesAreTruncated(boolean z2);

    public abstract void setNationality(String str);

    public abstract void setOmittedCharacterCountInGbkName(Integer num);

    public abstract void setOmittedNameCount(Integer num);

    public abstract void setOptional(String str);

    public abstract void setOptional1(String str);

    public abstract void setOptionalDataInLine1(String str);

    public abstract void setOptionalDataInLine2(String str);

    public abstract void setPassportDateOfExpiry(NativeDate nativeDate);

    public abstract void setPassportIssuerIso(String str);

    public abstract void setPassportNumber(String str);

    public abstract void setPersonalIdNumber(String str);

    public abstract void setRenewalTimes(Integer num);

    public abstract void setSex(String str);

    public abstract void setSexType(Sex sex);
}
