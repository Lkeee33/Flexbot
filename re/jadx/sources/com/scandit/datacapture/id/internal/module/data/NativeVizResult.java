package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.data.CapturedSides;
import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import com.scandit.datacapture.id.data.IdSide;
import com.scandit.datacapture.id.data.RegionSpecificSubtype;
import com.scandit.datacapture.id.data.Sex;
import com.scandit.datacapture.id.data.UsRealIdStatus;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeVizResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeVizResult {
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

        private native String native_getAdditionalAddressInformation(long j2);

        private native String native_getAdditionalNameInformation(long j2);

        private native String native_getAddress(long j2);

        private native String native_getBloodType(long j2);

        private native CapturedSides native_getCapturedSides(long j2);

        private native NativeDate native_getDateOfBirth(long j2);

        private native NativeDate native_getDateOfExpiry(long j2);

        private native NativeDate native_getDateOfIssue(long j2);

        private native String native_getDocumentAdditionalNumber(long j2);

        private native String native_getDocumentNumber(long j2);

        private native RegionSpecificSubtype native_getDocumentSubtype(long j2);

        private native IdCaptureDocumentType native_getDocumentType(long j2);

        private native NativeDrivingLicenseDetails native_getDrivingLicenseDetails(long j2);

        private native String native_getEmployer(long j2);

        private native String native_getFathersName(long j2);

        private native String native_getFirstName(long j2);

        private native String native_getFullName(long j2);

        private native boolean native_getIsBackSideCaptureSupported(long j2);

        private native String native_getIssuingAuthority(long j2);

        private native IdCaptureRegion native_getIssuingCountry(long j2);

        private native String native_getIssuingCountryIso(long j2);

        private native String native_getIssuingJurisdiction(long j2);

        private native String native_getIssuingJurisdictionIso(long j2);

        private native String native_getLastName(long j2);

        private native String native_getMaritalStatus(long j2);

        private native String native_getMothersName(long j2);

        private native String native_getNationality(long j2);

        private native String native_getPassportNumber(long j2);

        private native String native_getPersonalIdNumber(long j2);

        private native String native_getPlaceOfBirth(long j2);

        private native String native_getProfession(long j2);

        private native String native_getRace(long j2);

        private native String native_getReligion(long j2);

        private native String native_getResidentialStatus(long j2);

        private native String native_getSecondaryLastName(long j2);

        private native String native_getSex(long j2);

        private native Sex native_getSexType(long j2);

        private native String native_getSponsor(long j2);

        private native UsRealIdStatus native_getUsRealIdStatus(long j2);

        private native String native_getVehicleOwner(long j2);

        private native String native_getVisaNumber(long j2);

        private native void native_setAdditionalAddressInformation(long j2, String str);

        private native void native_setAdditionalNameInformation(long j2, String str);

        private native void native_setAddress(long j2, String str);

        private native void native_setBloodType(long j2, String str);

        private native void native_setCapturedSides(long j2, CapturedSides capturedSides);

        private native void native_setDateOfBirth(long j2, NativeDate nativeDate);

        private native void native_setDateOfExpiry(long j2, NativeDate nativeDate);

        private native void native_setDateOfIssue(long j2, NativeDate nativeDate);

        private native void native_setDocumentAdditionalNumber(long j2, String str);

        private native void native_setDocumentNumber(long j2, String str);

        private native void native_setDocumentSubtype(long j2, RegionSpecificSubtype regionSpecificSubtype);

        private native void native_setDocumentType(long j2, IdCaptureDocumentType idCaptureDocumentType);

        private native void native_setDrivingLicenseDetails(long j2, NativeDrivingLicenseDetails nativeDrivingLicenseDetails);

        private native void native_setEmployer(long j2, String str);

        private native void native_setFathersName(long j2, String str);

        private native void native_setFieldLocation(long j2, String str, Quadrilateral quadrilateral, IdSide idSide);

        private native void native_setFirstName(long j2, String str);

        private native void native_setFullName(long j2, String str);

        private native void native_setIsBackSideCaptureSupported(long j2, boolean z2);

        private native void native_setIssuingAuthority(long j2, String str);

        private native void native_setIssuingCountry(long j2, IdCaptureRegion idCaptureRegion);

        private native void native_setIssuingCountryIso(long j2, String str);

        private native void native_setIssuingJurisdiction(long j2, String str);

        private native void native_setLastName(long j2, String str);

        private native void native_setMaritalStatus(long j2, String str);

        private native void native_setMothersName(long j2, String str);

        private native void native_setNationality(long j2, String str);

        private native void native_setPassportNumber(long j2, String str);

        private native void native_setPersonalIdNumber(long j2, String str);

        private native void native_setPlaceOfBirth(long j2, String str);

        private native void native_setProfession(long j2, String str);

        private native void native_setRace(long j2, String str);

        private native void native_setReligion(long j2, String str);

        private native void native_setResidentialStatus(long j2, String str);

        private native void native_setSecondaryLastName(long j2, String str);

        private native void native_setSex(long j2, String str);

        private native void native_setSexType(long j2, Sex sex);

        private native void native_setSponsor(long j2, String str);

        private native void native_setUsRealIdStatus(long j2, UsRealIdStatus usRealIdStatus);

        private native void native_setVehicleOwner(long j2, String str);

        private native void native_setVisaNumber(long j2, String str);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getAdditionalAddressInformation() {
            return native_getAdditionalAddressInformation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getAdditionalNameInformation() {
            return native_getAdditionalNameInformation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getAddress() {
            return native_getAddress(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getBloodType() {
            return native_getBloodType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public CapturedSides getCapturedSides() {
            return native_getCapturedSides(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public NativeDate getDateOfBirth() {
            return native_getDateOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public NativeDate getDateOfExpiry() {
            return native_getDateOfExpiry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public NativeDate getDateOfIssue() {
            return native_getDateOfIssue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getDocumentAdditionalNumber() {
            return native_getDocumentAdditionalNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getDocumentNumber() {
            return native_getDocumentNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public RegionSpecificSubtype getDocumentSubtype() {
            return native_getDocumentSubtype(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public IdCaptureDocumentType getDocumentType() {
            return native_getDocumentType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public NativeDrivingLicenseDetails getDrivingLicenseDetails() {
            return native_getDrivingLicenseDetails(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getEmployer() {
            return native_getEmployer(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getFathersName() {
            return native_getFathersName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getFirstName() {
            return native_getFirstName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getFullName() {
            return native_getFullName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public boolean getIsBackSideCaptureSupported() {
            return native_getIsBackSideCaptureSupported(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getIssuingAuthority() {
            return native_getIssuingAuthority(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public IdCaptureRegion getIssuingCountry() {
            return native_getIssuingCountry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getIssuingCountryIso() {
            return native_getIssuingCountryIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getIssuingJurisdiction() {
            return native_getIssuingJurisdiction(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getIssuingJurisdictionIso() {
            return native_getIssuingJurisdictionIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getLastName() {
            return native_getLastName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getMaritalStatus() {
            return native_getMaritalStatus(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getMothersName() {
            return native_getMothersName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getNationality() {
            return native_getNationality(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getPassportNumber() {
            return native_getPassportNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getPersonalIdNumber() {
            return native_getPersonalIdNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getPlaceOfBirth() {
            return native_getPlaceOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getProfession() {
            return native_getProfession(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getRace() {
            return native_getRace(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getReligion() {
            return native_getReligion(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getResidentialStatus() {
            return native_getResidentialStatus(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getSecondaryLastName() {
            return native_getSecondaryLastName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getSex() {
            return native_getSex(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public Sex getSexType() {
            return native_getSexType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getSponsor() {
            return native_getSponsor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public UsRealIdStatus getUsRealIdStatus() {
            return native_getUsRealIdStatus(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getVehicleOwner() {
            return native_getVehicleOwner(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public String getVisaNumber() {
            return native_getVisaNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setAdditionalAddressInformation(String str) {
            native_setAdditionalAddressInformation(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setAdditionalNameInformation(String str) {
            native_setAdditionalNameInformation(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setAddress(String str) {
            native_setAddress(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setBloodType(String str) {
            native_setBloodType(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setCapturedSides(CapturedSides capturedSides) {
            native_setCapturedSides(this.nativeRef, capturedSides);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDateOfBirth(NativeDate nativeDate) {
            native_setDateOfBirth(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDateOfExpiry(NativeDate nativeDate) {
            native_setDateOfExpiry(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDateOfIssue(NativeDate nativeDate) {
            native_setDateOfIssue(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDocumentAdditionalNumber(String str) {
            native_setDocumentAdditionalNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDocumentNumber(String str) {
            native_setDocumentNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDocumentSubtype(RegionSpecificSubtype regionSpecificSubtype) {
            native_setDocumentSubtype(this.nativeRef, regionSpecificSubtype);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDocumentType(IdCaptureDocumentType idCaptureDocumentType) {
            native_setDocumentType(this.nativeRef, idCaptureDocumentType);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setDrivingLicenseDetails(NativeDrivingLicenseDetails nativeDrivingLicenseDetails) {
            native_setDrivingLicenseDetails(this.nativeRef, nativeDrivingLicenseDetails);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setEmployer(String str) {
            native_setEmployer(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setFathersName(String str) {
            native_setFathersName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setFieldLocation(String str, Quadrilateral quadrilateral, IdSide idSide) {
            native_setFieldLocation(this.nativeRef, str, quadrilateral, idSide);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setFirstName(String str) {
            native_setFirstName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setFullName(String str) {
            native_setFullName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setIsBackSideCaptureSupported(boolean z2) {
            native_setIsBackSideCaptureSupported(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setIssuingAuthority(String str) {
            native_setIssuingAuthority(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setIssuingCountry(IdCaptureRegion idCaptureRegion) {
            native_setIssuingCountry(this.nativeRef, idCaptureRegion);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setIssuingCountryIso(String str) {
            native_setIssuingCountryIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setIssuingJurisdiction(String str) {
            native_setIssuingJurisdiction(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setLastName(String str) {
            native_setLastName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setMaritalStatus(String str) {
            native_setMaritalStatus(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setMothersName(String str) {
            native_setMothersName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setNationality(String str) {
            native_setNationality(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setPassportNumber(String str) {
            native_setPassportNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setPersonalIdNumber(String str) {
            native_setPersonalIdNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setPlaceOfBirth(String str) {
            native_setPlaceOfBirth(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setProfession(String str) {
            native_setProfession(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setRace(String str) {
            native_setRace(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setReligion(String str) {
            native_setReligion(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setResidentialStatus(String str) {
            native_setResidentialStatus(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setSecondaryLastName(String str) {
            native_setSecondaryLastName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setSex(String str) {
            native_setSex(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setSexType(Sex sex) {
            native_setSexType(this.nativeRef, sex);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setSponsor(String str) {
            native_setSponsor(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setUsRealIdStatus(UsRealIdStatus usRealIdStatus) {
            native_setUsRealIdStatus(this.nativeRef, usRealIdStatus);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setVehicleOwner(String str) {
            native_setVehicleOwner(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeVizResult
        public void setVisaNumber(String str) {
            native_setVisaNumber(this.nativeRef, str);
        }
    }

    public static native NativeVizResult create();

    public abstract String getAdditionalAddressInformation();

    public abstract String getAdditionalNameInformation();

    public abstract String getAddress();

    public abstract String getBloodType();

    public abstract CapturedSides getCapturedSides();

    public abstract NativeDate getDateOfBirth();

    public abstract NativeDate getDateOfExpiry();

    public abstract NativeDate getDateOfIssue();

    public abstract String getDocumentAdditionalNumber();

    public abstract String getDocumentNumber();

    public abstract RegionSpecificSubtype getDocumentSubtype();

    public abstract IdCaptureDocumentType getDocumentType();

    public abstract NativeDrivingLicenseDetails getDrivingLicenseDetails();

    public abstract String getEmployer();

    public abstract String getFathersName();

    public abstract String getFirstName();

    public abstract String getFullName();

    public abstract boolean getIsBackSideCaptureSupported();

    public abstract String getIssuingAuthority();

    public abstract IdCaptureRegion getIssuingCountry();

    public abstract String getIssuingCountryIso();

    public abstract String getIssuingJurisdiction();

    public abstract String getIssuingJurisdictionIso();

    public abstract String getLastName();

    public abstract String getMaritalStatus();

    public abstract String getMothersName();

    public abstract String getNationality();

    public abstract String getPassportNumber();

    public abstract String getPersonalIdNumber();

    public abstract String getPlaceOfBirth();

    public abstract String getProfession();

    public abstract String getRace();

    public abstract String getReligion();

    public abstract String getResidentialStatus();

    public abstract String getSecondaryLastName();

    public abstract String getSex();

    public abstract Sex getSexType();

    public abstract String getSponsor();

    public abstract UsRealIdStatus getUsRealIdStatus();

    public abstract String getVehicleOwner();

    public abstract String getVisaNumber();

    public abstract void setAdditionalAddressInformation(String str);

    public abstract void setAdditionalNameInformation(String str);

    public abstract void setAddress(String str);

    public abstract void setBloodType(String str);

    public abstract void setCapturedSides(CapturedSides capturedSides);

    public abstract void setDateOfBirth(NativeDate nativeDate);

    public abstract void setDateOfExpiry(NativeDate nativeDate);

    public abstract void setDateOfIssue(NativeDate nativeDate);

    public abstract void setDocumentAdditionalNumber(String str);

    public abstract void setDocumentNumber(String str);

    public abstract void setDocumentSubtype(RegionSpecificSubtype regionSpecificSubtype);

    public abstract void setDocumentType(IdCaptureDocumentType idCaptureDocumentType);

    public abstract void setDrivingLicenseDetails(NativeDrivingLicenseDetails nativeDrivingLicenseDetails);

    public abstract void setEmployer(String str);

    public abstract void setFathersName(String str);

    public abstract void setFieldLocation(String str, Quadrilateral quadrilateral, IdSide idSide);

    public abstract void setFirstName(String str);

    public abstract void setFullName(String str);

    public abstract void setIsBackSideCaptureSupported(boolean z2);

    public abstract void setIssuingAuthority(String str);

    public abstract void setIssuingCountry(IdCaptureRegion idCaptureRegion);

    public abstract void setIssuingCountryIso(String str);

    public abstract void setIssuingJurisdiction(String str);

    public abstract void setLastName(String str);

    public abstract void setMaritalStatus(String str);

    public abstract void setMothersName(String str);

    public abstract void setNationality(String str);

    public abstract void setPassportNumber(String str);

    public abstract void setPersonalIdNumber(String str);

    public abstract void setPlaceOfBirth(String str);

    public abstract void setProfession(String str);

    public abstract void setRace(String str);

    public abstract void setReligion(String str);

    public abstract void setResidentialStatus(String str);

    public abstract void setSecondaryLastName(String str);

    public abstract void setSex(String str);

    public abstract void setSexType(Sex sex);

    public abstract void setSponsor(String str);

    public abstract void setUsRealIdStatus(UsRealIdStatus usRealIdStatus);

    public abstract void setVehicleOwner(String str);

    public abstract void setVisaNumber(String str);
}
