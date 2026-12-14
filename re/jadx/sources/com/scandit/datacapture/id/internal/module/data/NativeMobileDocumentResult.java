package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.data.Sex;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeMobileDocumentResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeMobileDocumentResult {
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

        private native String native_getAdministrativeNumber(long j2);

        private native Integer native_getAge(long j2);

        private native String native_getBirthPlace(long j2);

        private native NativeDate native_getDateOfBirth(long j2);

        private native NativeDate native_getDateOfExpiry(long j2);

        private native NativeDate native_getDateOfIssue(long j2);

        private native String native_getDocumentNumber(long j2);

        private native ArrayList<NativeDrivingLicenseCategory> native_getDrivingLicenseCategories(long j2);

        private native String native_getEyeColor(long j2);

        private native String native_getFirstName(long j2);

        private native String native_getFullName(long j2);

        private native String native_getHairColor(long j2);

        private native Integer native_getHeight(long j2);

        private native String native_getIssuingAuthority(long j2);

        private native String native_getIssuingCountryIso(long j2);

        private native String native_getIssuingJurisdictionIso(long j2);

        private native String native_getLastName(long j2);

        private native String native_getNationality(long j2);

        private native byte[] native_getPortrait(long j2);

        private native String native_getResidentCity(long j2);

        private native String native_getResidentCountry(long j2);

        private native String native_getSex(long j2);

        private native Sex native_getSexType(long j2);

        private native Integer native_getWeight(long j2);

        private native void native_setAddress(long j2, String str);

        private native void native_setAdministrativeNumber(long j2, String str);

        private native void native_setBirthPlace(long j2, String str);

        private native void native_setDateOfBirth(long j2, NativeDate nativeDate);

        private native void native_setDateOfExpiry(long j2, NativeDate nativeDate);

        private native void native_setDateOfIssue(long j2, NativeDate nativeDate);

        private native void native_setDocumentNumber(long j2, String str);

        private native void native_setDrivingLicenseCategories(long j2, ArrayList<NativeDrivingLicenseCategory> arrayList);

        private native void native_setEyeColor(long j2, String str);

        private native void native_setFirstName(long j2, String str);

        private native void native_setFullName(long j2, String str);

        private native void native_setHairColor(long j2, String str);

        private native void native_setHeight(long j2, Integer num);

        private native void native_setIssuingAuthority(long j2, String str);

        private native void native_setIssuingCountryIso(long j2, String str);

        private native void native_setIssuingJurisdictionIso(long j2, String str);

        private native void native_setLastName(long j2, String str);

        private native void native_setNationality(long j2, String str);

        private native void native_setPortrait(long j2, byte[] bArr);

        private native void native_setResidentCity(long j2, String str);

        private native void native_setResidentCountry(long j2, String str);

        private native void native_setSex(long j2, String str);

        private native void native_setSexType(long j2, Sex sex);

        private native void native_setWeight(long j2, Integer num);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getAddress() {
            return native_getAddress(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getAdministrativeNumber() {
            return native_getAdministrativeNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public Integer getAge() {
            return native_getAge(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getBirthPlace() {
            return native_getBirthPlace(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public NativeDate getDateOfBirth() {
            return native_getDateOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public NativeDate getDateOfExpiry() {
            return native_getDateOfExpiry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public NativeDate getDateOfIssue() {
            return native_getDateOfIssue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getDocumentNumber() {
            return native_getDocumentNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public ArrayList<NativeDrivingLicenseCategory> getDrivingLicenseCategories() {
            return native_getDrivingLicenseCategories(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getEyeColor() {
            return native_getEyeColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getFirstName() {
            return native_getFirstName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getFullName() {
            return native_getFullName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getHairColor() {
            return native_getHairColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public Integer getHeight() {
            return native_getHeight(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getIssuingAuthority() {
            return native_getIssuingAuthority(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getIssuingCountryIso() {
            return native_getIssuingCountryIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getIssuingJurisdictionIso() {
            return native_getIssuingJurisdictionIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getLastName() {
            return native_getLastName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getNationality() {
            return native_getNationality(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public byte[] getPortrait() {
            return native_getPortrait(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getResidentCity() {
            return native_getResidentCity(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getResidentCountry() {
            return native_getResidentCountry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public String getSex() {
            return native_getSex(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public Sex getSexType() {
            return native_getSexType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public Integer getWeight() {
            return native_getWeight(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setAddress(String str) {
            native_setAddress(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setAdministrativeNumber(String str) {
            native_setAdministrativeNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setBirthPlace(String str) {
            native_setBirthPlace(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setDateOfBirth(NativeDate nativeDate) {
            native_setDateOfBirth(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setDateOfExpiry(NativeDate nativeDate) {
            native_setDateOfExpiry(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setDateOfIssue(NativeDate nativeDate) {
            native_setDateOfIssue(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setDocumentNumber(String str) {
            native_setDocumentNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setDrivingLicenseCategories(ArrayList<NativeDrivingLicenseCategory> arrayList) {
            native_setDrivingLicenseCategories(this.nativeRef, arrayList);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setEyeColor(String str) {
            native_setEyeColor(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setFirstName(String str) {
            native_setFirstName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setFullName(String str) {
            native_setFullName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setHairColor(String str) {
            native_setHairColor(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setHeight(Integer num) {
            native_setHeight(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setIssuingAuthority(String str) {
            native_setIssuingAuthority(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setIssuingCountryIso(String str) {
            native_setIssuingCountryIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setIssuingJurisdictionIso(String str) {
            native_setIssuingJurisdictionIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setLastName(String str) {
            native_setLastName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setNationality(String str) {
            native_setNationality(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setPortrait(byte[] bArr) {
            native_setPortrait(this.nativeRef, bArr);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setResidentCity(String str) {
            native_setResidentCity(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setResidentCountry(String str) {
            native_setResidentCountry(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setSex(String str) {
            native_setSex(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setSexType(Sex sex) {
            native_setSexType(this.nativeRef, sex);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeMobileDocumentResult
        public void setWeight(Integer num) {
            native_setWeight(this.nativeRef, num);
        }
    }

    public static native NativeMobileDocumentResult create();

    public abstract String getAddress();

    public abstract String getAdministrativeNumber();

    public abstract Integer getAge();

    public abstract String getBirthPlace();

    public abstract NativeDate getDateOfBirth();

    public abstract NativeDate getDateOfExpiry();

    public abstract NativeDate getDateOfIssue();

    public abstract String getDocumentNumber();

    public abstract ArrayList<NativeDrivingLicenseCategory> getDrivingLicenseCategories();

    public abstract String getEyeColor();

    public abstract String getFirstName();

    public abstract String getFullName();

    public abstract String getHairColor();

    public abstract Integer getHeight();

    public abstract String getIssuingAuthority();

    public abstract String getIssuingCountryIso();

    public abstract String getIssuingJurisdictionIso();

    public abstract String getLastName();

    public abstract String getNationality();

    public abstract byte[] getPortrait();

    public abstract String getResidentCity();

    public abstract String getResidentCountry();

    public abstract String getSex();

    public abstract Sex getSexType();

    public abstract Integer getWeight();

    public abstract void setAddress(String str);

    public abstract void setAdministrativeNumber(String str);

    public abstract void setBirthPlace(String str);

    public abstract void setDateOfBirth(NativeDate nativeDate);

    public abstract void setDateOfExpiry(NativeDate nativeDate);

    public abstract void setDateOfIssue(NativeDate nativeDate);

    public abstract void setDocumentNumber(String str);

    public abstract void setDrivingLicenseCategories(ArrayList<NativeDrivingLicenseCategory> arrayList);

    public abstract void setEyeColor(String str);

    public abstract void setFirstName(String str);

    public abstract void setFullName(String str);

    public abstract void setHairColor(String str);

    public abstract void setHeight(Integer num);

    public abstract void setIssuingAuthority(String str);

    public abstract void setIssuingCountryIso(String str);

    public abstract void setIssuingJurisdictionIso(String str);

    public abstract void setLastName(String str);

    public abstract void setNationality(String str);

    public abstract void setPortrait(byte[] bArr);

    public abstract void setResidentCity(String str);

    public abstract void setResidentCountry(String str);

    public abstract void setSex(String str);

    public abstract void setSexType(Sex sex);

    public abstract void setWeight(Integer num);
}
