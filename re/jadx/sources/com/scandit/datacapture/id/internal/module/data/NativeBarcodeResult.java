package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import com.scandit.datacapture.id.data.Sex;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeResult {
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

        private native Integer native_getAamvaVersion(long j2);

        private native String native_getAddress(long j2);

        private native String native_getAliasFamilyName(long j2);

        private native String native_getAliasGivenName(long j2);

        private native String native_getAliasSuffixName(long j2);

        private native String native_getBloodType(long j2);

        private native String native_getBranchOfService(long j2);

        private native String native_getCardInstanceIdentifier(long j2);

        private native NativeDate native_getCardRevisionDate(long j2);

        private native ArrayList<String> native_getCategories(long j2);

        private native NativeDate native_getChampusEffectiveDate(long j2);

        private native NativeDate native_getChampusExpiryDate(long j2);

        private native String native_getCitizenshipStatus(long j2);

        private native String native_getCivilianHealthCareFlagCode(long j2);

        private native String native_getCivilianHealthCareFlagDescription(long j2);

        private native String native_getCommissaryFlagCode(long j2);

        private native String native_getCommissaryFlagDescription(long j2);

        private native String native_getCountryOfBirth(long j2);

        private native String native_getCountryOfBirthIso(long j2);

        private native NativeDate native_getDateOfBirth(long j2);

        private native NativeDate native_getDateOfExpiry(long j2);

        private native NativeDate native_getDateOfIssue(long j2);

        private native Integer native_getDeersDependentSuffixCode(long j2);

        private native String native_getDeersDependentSuffixDescription(long j2);

        private native HashMap<String, String> native_getDictionary(long j2);

        private native String native_getDirectCareFlagCode(long j2);

        private native String native_getDirectCareFlagDescription(long j2);

        private native String native_getDocumentCopy(long j2);

        private native String native_getDocumentDiscriminatorNumber(long j2);

        private native String native_getDocumentNumber(long j2);

        private native String native_getDriverNamePrefix(long j2);

        private native String native_getDriverNameSuffix(long j2);

        private native ArrayList<Integer> native_getDriverRestrictionCodes(long j2);

        private native String native_getEdiPersonIdentifier(long j2);

        private native String native_getEndorsementsCode(long j2);

        private native String native_getExchangeFlagCode(long j2);

        private native String native_getExchangeFlagDescription(long j2);

        private native String native_getEyeColor(long j2);

        private native Integer native_getFamilySequenceNumber(long j2);

        private native String native_getFirstName(long j2);

        private native String native_getFirstNameTruncation(long j2);

        private native String native_getFirstNameWithoutMiddleName(long j2);

        private native String native_getFormNumber(long j2);

        private native String native_getFullName(long j2);

        private native String native_getGenevaConventionCategory(long j2);

        private native String native_getHairColor(long j2);

        private native Integer native_getHeightCm(long j2);

        private native Integer native_getHeightInch(long j2);

        private native String native_getIIN(long j2);

        private native String native_getIdentificationType(long j2);

        private native String native_getIssuingJurisdiction(long j2);

        private native String native_getIssuingJurisdictionIso(long j2);

        private native String native_getJpegData(long j2);

        private native Integer native_getJurisdictionVersion(long j2);

        private native String native_getLastName(long j2);

        private native String native_getLastNameTruncation(long j2);

        private native String native_getLicenseCountryOfIssue(long j2);

        private native String native_getMiddleName(long j2);

        private native String native_getMiddleNameTruncation(long j2);

        private native String native_getMwrFlagCode(long j2);

        private native String native_getMwrFlagDescription(long j2);

        private native String native_getNationality(long j2);

        private native String native_getPayGrade(long j2);

        private native String native_getPayPlanCode(long j2);

        private native String native_getPayPlanGradeCode(long j2);

        private native Integer native_getPersonDesignatorDocument(long j2);

        private native String native_getPersonDesignatorTypeCode(long j2);

        private native String native_getPersonMiddleInitial(long j2);

        private native String native_getPersonalIdNumber(long j2);

        private native String native_getPersonalIdNumberType(long j2);

        private native String native_getPersonnelCategoryCode(long j2);

        private native String native_getPersonnelEntitlementConditionType(long j2);

        private native String native_getPlaceOfBirth(long j2);

        private native NativeProfessionalDrivingPermit native_getProfessionalDrivingPermit(long j2);

        private native String native_getRace(long j2);

        private native String native_getRank(long j2);

        private native String native_getRawData(long j2);

        private native String native_getRelationshipCode(long j2);

        private native String native_getRelationshipDescription(long j2);

        private native String native_getRestrictionsCode(long j2);

        private native String native_getSecurityCode(long j2);

        private native String native_getServiceCode(long j2);

        private native String native_getSex(long j2);

        private native String native_getSponsorFlag(long j2);

        private native String native_getSponsorName(long j2);

        private native Integer native_getSponsorPersonDesignatorIdentifier(long j2);

        private native String native_getStatusCode(long j2);

        private native String native_getStatusCodeDescription(long j2);

        private native String native_getVehicleClass(long j2);

        private native ArrayList<NativeVehicleRestriction> native_getVehicleRestrictions(long j2);

        private native String native_getVersion(long j2);

        private native Integer native_getWeightKg(long j2);

        private native Integer native_getWeightLbs(long j2);

        private native Boolean native_isRealId(long j2);

        private native void native_setAamvaVersion(long j2, Integer num);

        private native void native_setAddress(long j2, String str);

        private native void native_setAliasFamilyName(long j2, String str);

        private native void native_setAliasGivenName(long j2, String str);

        private native void native_setAliasSuffixName(long j2, String str);

        private native void native_setBloodType(long j2, String str);

        private native void native_setBranchOfService(long j2, String str);

        private native void native_setCardInstanceIdentifier(long j2, String str);

        private native void native_setCardRevisionDate(long j2, NativeDate nativeDate);

        private native void native_setCategories(long j2, ArrayList<String> arrayList);

        private native void native_setChampusEffectiveDate(long j2, NativeDate nativeDate);

        private native void native_setChampusExpiryDate(long j2, NativeDate nativeDate);

        private native void native_setCitizenshipStatus(long j2, String str);

        private native void native_setCivilianHealthCareFlagCode(long j2, String str);

        private native void native_setCivilianHealthCareFlagDescription(long j2, String str);

        private native void native_setCommissaryFlagCode(long j2, String str);

        private native void native_setCommissaryFlagDescription(long j2, String str);

        private native void native_setCountryOfBirth(long j2, String str);

        private native void native_setCountryOfBirthIso(long j2, String str);

        private native void native_setDateOfBirth(long j2, NativeDate nativeDate);

        private native void native_setDateOfExpiry(long j2, NativeDate nativeDate);

        private native void native_setDateOfIssue(long j2, NativeDate nativeDate);

        private native void native_setDeersDependentSuffixCode(long j2, Integer num);

        private native void native_setDeersDependentSuffixDescription(long j2, String str);

        private native void native_setDictionary(long j2, HashMap<String, String> map);

        private native void native_setDirectCareFlagCode(long j2, String str);

        private native void native_setDirectCareFlagDescription(long j2, String str);

        private native void native_setDocumentCopy(long j2, String str);

        private native void native_setDocumentDiscriminatorNumber(long j2, String str);

        private native void native_setDocumentNumber(long j2, String str);

        private native void native_setDocumentType(long j2, IdCaptureDocumentType idCaptureDocumentType);

        private native void native_setDriverNamePrefix(long j2, String str);

        private native void native_setDriverNameSuffix(long j2, String str);

        private native void native_setDriverRestrictionCodes(long j2, ArrayList<Integer> arrayList);

        private native void native_setEdiPersonIdentifier(long j2, String str);

        private native void native_setEndorsementsCode(long j2, String str);

        private native void native_setExchangeFlagCode(long j2, String str);

        private native void native_setExchangeFlagDescription(long j2, String str);

        private native void native_setEyeColor(long j2, String str);

        private native void native_setFamilySequenceNumber(long j2, Integer num);

        private native void native_setFirstName(long j2, String str);

        private native void native_setFirstNameTruncation(long j2, String str);

        private native void native_setFirstNameWithoutMiddleName(long j2, String str);

        private native void native_setFormNumber(long j2, String str);

        private native void native_setFullName(long j2, String str);

        private native void native_setGenevaConventionCategory(long j2, String str);

        private native void native_setHairColor(long j2, String str);

        private native void native_setHeightCm(long j2, Integer num);

        private native void native_setHeightInch(long j2, Integer num);

        private native void native_setIIN(long j2, String str);

        private native void native_setIdentificationType(long j2, String str);

        private native void native_setIsRealId(long j2, Boolean bool);

        private native void native_setIssuingCountry(long j2, IdCaptureRegion idCaptureRegion);

        private native void native_setIssuingCountryIso(long j2, String str);

        private native void native_setIssuingJurisdiction(long j2, String str);

        private native void native_setIssuingJurisdictionIso(long j2, String str);

        private native void native_setJpegData(long j2, String str);

        private native void native_setJurisdictionVersion(long j2, Integer num);

        private native void native_setLastName(long j2, String str);

        private native void native_setLastNameTruncation(long j2, String str);

        private native void native_setLicenseCountryOfIssue(long j2, String str);

        private native void native_setMiddleName(long j2, String str);

        private native void native_setMiddleNameTruncation(long j2, String str);

        private native void native_setMwrFlagCode(long j2, String str);

        private native void native_setMwrFlagDescription(long j2, String str);

        private native void native_setNationality(long j2, String str);

        private native void native_setPayGrade(long j2, String str);

        private native void native_setPayPlanCode(long j2, String str);

        private native void native_setPayPlanGradeCode(long j2, String str);

        private native void native_setPersonDesignatorDocument(long j2, Integer num);

        private native void native_setPersonDesignatorTypeCode(long j2, String str);

        private native void native_setPersonMiddleInitial(long j2, String str);

        private native void native_setPersonalIdNumber(long j2, String str);

        private native void native_setPersonalIdNumberType(long j2, String str);

        private native void native_setPersonnelCategoryCode(long j2, String str);

        private native void native_setPersonnelEntitlementConditionType(long j2, String str);

        private native void native_setPlaceOfBirth(long j2, String str);

        private native void native_setProfessionalDrivingPermit(long j2, NativeProfessionalDrivingPermit nativeProfessionalDrivingPermit);

        private native void native_setRace(long j2, String str);

        private native void native_setRank(long j2, String str);

        private native void native_setRelationshipCode(long j2, String str);

        private native void native_setRelationshipDescription(long j2, String str);

        private native void native_setRestrictionsCode(long j2, String str);

        private native void native_setSecurityCode(long j2, String str);

        private native void native_setServiceCode(long j2, String str);

        private native void native_setSex(long j2, String str);

        private native void native_setSexType(long j2, Sex sex);

        private native void native_setSponsorFlag(long j2, String str);

        private native void native_setSponsorName(long j2, String str);

        private native void native_setSponsorPersonDesignatorIdentifier(long j2, Integer num);

        private native void native_setStatusCode(long j2, String str);

        private native void native_setStatusCodeDescription(long j2, String str);

        private native void native_setVehicleClass(long j2, String str);

        private native void native_setVehicleRestrictions(long j2, ArrayList<NativeVehicleRestriction> arrayList);

        private native void native_setVersion(long j2, String str);

        private native void native_setWeightKg(long j2, Integer num);

        private native void native_setWeightLbs(long j2, Integer num);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getAamvaVersion() {
            return native_getAamvaVersion(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getAddress() {
            return native_getAddress(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getAliasFamilyName() {
            return native_getAliasFamilyName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getAliasGivenName() {
            return native_getAliasGivenName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getAliasSuffixName() {
            return native_getAliasSuffixName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getBloodType() {
            return native_getBloodType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getBranchOfService() {
            return native_getBranchOfService(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCardInstanceIdentifier() {
            return native_getCardInstanceIdentifier(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public NativeDate getCardRevisionDate() {
            return native_getCardRevisionDate(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public ArrayList<String> getCategories() {
            return native_getCategories(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public NativeDate getChampusEffectiveDate() {
            return native_getChampusEffectiveDate(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public NativeDate getChampusExpiryDate() {
            return native_getChampusExpiryDate(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCitizenshipStatus() {
            return native_getCitizenshipStatus(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCivilianHealthCareFlagCode() {
            return native_getCivilianHealthCareFlagCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCivilianHealthCareFlagDescription() {
            return native_getCivilianHealthCareFlagDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCommissaryFlagCode() {
            return native_getCommissaryFlagCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCommissaryFlagDescription() {
            return native_getCommissaryFlagDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCountryOfBirth() {
            return native_getCountryOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getCountryOfBirthIso() {
            return native_getCountryOfBirthIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public NativeDate getDateOfBirth() {
            return native_getDateOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public NativeDate getDateOfExpiry() {
            return native_getDateOfExpiry(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public NativeDate getDateOfIssue() {
            return native_getDateOfIssue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getDeersDependentSuffixCode() {
            return native_getDeersDependentSuffixCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDeersDependentSuffixDescription() {
            return native_getDeersDependentSuffixDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public HashMap<String, String> getDictionary() {
            return native_getDictionary(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDirectCareFlagCode() {
            return native_getDirectCareFlagCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDirectCareFlagDescription() {
            return native_getDirectCareFlagDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDocumentCopy() {
            return native_getDocumentCopy(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDocumentDiscriminatorNumber() {
            return native_getDocumentDiscriminatorNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDocumentNumber() {
            return native_getDocumentNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDriverNamePrefix() {
            return native_getDriverNamePrefix(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getDriverNameSuffix() {
            return native_getDriverNameSuffix(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public ArrayList<Integer> getDriverRestrictionCodes() {
            return native_getDriverRestrictionCodes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getEdiPersonIdentifier() {
            return native_getEdiPersonIdentifier(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getEndorsementsCode() {
            return native_getEndorsementsCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getExchangeFlagCode() {
            return native_getExchangeFlagCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getExchangeFlagDescription() {
            return native_getExchangeFlagDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getEyeColor() {
            return native_getEyeColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getFamilySequenceNumber() {
            return native_getFamilySequenceNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getFirstName() {
            return native_getFirstName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getFirstNameTruncation() {
            return native_getFirstNameTruncation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getFirstNameWithoutMiddleName() {
            return native_getFirstNameWithoutMiddleName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getFormNumber() {
            return native_getFormNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getFullName() {
            return native_getFullName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getGenevaConventionCategory() {
            return native_getGenevaConventionCategory(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getHairColor() {
            return native_getHairColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getHeightCm() {
            return native_getHeightCm(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getHeightInch() {
            return native_getHeightInch(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getIIN() {
            return native_getIIN(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getIdentificationType() {
            return native_getIdentificationType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getIssuingJurisdiction() {
            return native_getIssuingJurisdiction(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getIssuingJurisdictionIso() {
            return native_getIssuingJurisdictionIso(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getJpegData() {
            return native_getJpegData(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getJurisdictionVersion() {
            return native_getJurisdictionVersion(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getLastName() {
            return native_getLastName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getLastNameTruncation() {
            return native_getLastNameTruncation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getLicenseCountryOfIssue() {
            return native_getLicenseCountryOfIssue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getMiddleName() {
            return native_getMiddleName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getMiddleNameTruncation() {
            return native_getMiddleNameTruncation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getMwrFlagCode() {
            return native_getMwrFlagCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getMwrFlagDescription() {
            return native_getMwrFlagDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getNationality() {
            return native_getNationality(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPayGrade() {
            return native_getPayGrade(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPayPlanCode() {
            return native_getPayPlanCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPayPlanGradeCode() {
            return native_getPayPlanGradeCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getPersonDesignatorDocument() {
            return native_getPersonDesignatorDocument(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPersonDesignatorTypeCode() {
            return native_getPersonDesignatorTypeCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPersonMiddleInitial() {
            return native_getPersonMiddleInitial(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPersonalIdNumber() {
            return native_getPersonalIdNumber(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPersonalIdNumberType() {
            return native_getPersonalIdNumberType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPersonnelCategoryCode() {
            return native_getPersonnelCategoryCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPersonnelEntitlementConditionType() {
            return native_getPersonnelEntitlementConditionType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getPlaceOfBirth() {
            return native_getPlaceOfBirth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public NativeProfessionalDrivingPermit getProfessionalDrivingPermit() {
            return native_getProfessionalDrivingPermit(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getRace() {
            return native_getRace(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getRank() {
            return native_getRank(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getRawData() {
            return native_getRawData(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getRelationshipCode() {
            return native_getRelationshipCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getRelationshipDescription() {
            return native_getRelationshipDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getRestrictionsCode() {
            return native_getRestrictionsCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getSecurityCode() {
            return native_getSecurityCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getServiceCode() {
            return native_getServiceCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getSex() {
            return native_getSex(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getSponsorFlag() {
            return native_getSponsorFlag(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getSponsorName() {
            return native_getSponsorName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getSponsorPersonDesignatorIdentifier() {
            return native_getSponsorPersonDesignatorIdentifier(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getStatusCode() {
            return native_getStatusCode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getStatusCodeDescription() {
            return native_getStatusCodeDescription(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getVehicleClass() {
            return native_getVehicleClass(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public ArrayList<NativeVehicleRestriction> getVehicleRestrictions() {
            return native_getVehicleRestrictions(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public String getVersion() {
            return native_getVersion(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getWeightKg() {
            return native_getWeightKg(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Integer getWeightLbs() {
            return native_getWeightLbs(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public Boolean isRealId() {
            return native_isRealId(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setAamvaVersion(Integer num) {
            native_setAamvaVersion(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setAddress(String str) {
            native_setAddress(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setAliasFamilyName(String str) {
            native_setAliasFamilyName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setAliasGivenName(String str) {
            native_setAliasGivenName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setAliasSuffixName(String str) {
            native_setAliasSuffixName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setBloodType(String str) {
            native_setBloodType(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setBranchOfService(String str) {
            native_setBranchOfService(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCardInstanceIdentifier(String str) {
            native_setCardInstanceIdentifier(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCardRevisionDate(NativeDate nativeDate) {
            native_setCardRevisionDate(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCategories(ArrayList<String> arrayList) {
            native_setCategories(this.nativeRef, arrayList);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setChampusEffectiveDate(NativeDate nativeDate) {
            native_setChampusEffectiveDate(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setChampusExpiryDate(NativeDate nativeDate) {
            native_setChampusExpiryDate(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCitizenshipStatus(String str) {
            native_setCitizenshipStatus(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCivilianHealthCareFlagCode(String str) {
            native_setCivilianHealthCareFlagCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCivilianHealthCareFlagDescription(String str) {
            native_setCivilianHealthCareFlagDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCommissaryFlagCode(String str) {
            native_setCommissaryFlagCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCommissaryFlagDescription(String str) {
            native_setCommissaryFlagDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCountryOfBirth(String str) {
            native_setCountryOfBirth(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setCountryOfBirthIso(String str) {
            native_setCountryOfBirthIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDateOfBirth(NativeDate nativeDate) {
            native_setDateOfBirth(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDateOfExpiry(NativeDate nativeDate) {
            native_setDateOfExpiry(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDateOfIssue(NativeDate nativeDate) {
            native_setDateOfIssue(this.nativeRef, nativeDate);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDeersDependentSuffixCode(Integer num) {
            native_setDeersDependentSuffixCode(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDeersDependentSuffixDescription(String str) {
            native_setDeersDependentSuffixDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDictionary(HashMap<String, String> map) {
            native_setDictionary(this.nativeRef, map);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDirectCareFlagCode(String str) {
            native_setDirectCareFlagCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDirectCareFlagDescription(String str) {
            native_setDirectCareFlagDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDocumentCopy(String str) {
            native_setDocumentCopy(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDocumentDiscriminatorNumber(String str) {
            native_setDocumentDiscriminatorNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDocumentNumber(String str) {
            native_setDocumentNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDocumentType(IdCaptureDocumentType idCaptureDocumentType) {
            native_setDocumentType(this.nativeRef, idCaptureDocumentType);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDriverNamePrefix(String str) {
            native_setDriverNamePrefix(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDriverNameSuffix(String str) {
            native_setDriverNameSuffix(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setDriverRestrictionCodes(ArrayList<Integer> arrayList) {
            native_setDriverRestrictionCodes(this.nativeRef, arrayList);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setEdiPersonIdentifier(String str) {
            native_setEdiPersonIdentifier(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setEndorsementsCode(String str) {
            native_setEndorsementsCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setExchangeFlagCode(String str) {
            native_setExchangeFlagCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setExchangeFlagDescription(String str) {
            native_setExchangeFlagDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setEyeColor(String str) {
            native_setEyeColor(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setFamilySequenceNumber(Integer num) {
            native_setFamilySequenceNumber(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setFirstName(String str) {
            native_setFirstName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setFirstNameTruncation(String str) {
            native_setFirstNameTruncation(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setFirstNameWithoutMiddleName(String str) {
            native_setFirstNameWithoutMiddleName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setFormNumber(String str) {
            native_setFormNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setFullName(String str) {
            native_setFullName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setGenevaConventionCategory(String str) {
            native_setGenevaConventionCategory(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setHairColor(String str) {
            native_setHairColor(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setHeightCm(Integer num) {
            native_setHeightCm(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setHeightInch(Integer num) {
            native_setHeightInch(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setIIN(String str) {
            native_setIIN(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setIdentificationType(String str) {
            native_setIdentificationType(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setIsRealId(Boolean bool) {
            native_setIsRealId(this.nativeRef, bool);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setIssuingCountry(IdCaptureRegion idCaptureRegion) {
            native_setIssuingCountry(this.nativeRef, idCaptureRegion);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setIssuingCountryIso(String str) {
            native_setIssuingCountryIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setIssuingJurisdiction(String str) {
            native_setIssuingJurisdiction(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setIssuingJurisdictionIso(String str) {
            native_setIssuingJurisdictionIso(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setJpegData(String str) {
            native_setJpegData(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setJurisdictionVersion(Integer num) {
            native_setJurisdictionVersion(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setLastName(String str) {
            native_setLastName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setLastNameTruncation(String str) {
            native_setLastNameTruncation(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setLicenseCountryOfIssue(String str) {
            native_setLicenseCountryOfIssue(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setMiddleName(String str) {
            native_setMiddleName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setMiddleNameTruncation(String str) {
            native_setMiddleNameTruncation(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setMwrFlagCode(String str) {
            native_setMwrFlagCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setMwrFlagDescription(String str) {
            native_setMwrFlagDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setNationality(String str) {
            native_setNationality(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPayGrade(String str) {
            native_setPayGrade(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPayPlanCode(String str) {
            native_setPayPlanCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPayPlanGradeCode(String str) {
            native_setPayPlanGradeCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPersonDesignatorDocument(Integer num) {
            native_setPersonDesignatorDocument(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPersonDesignatorTypeCode(String str) {
            native_setPersonDesignatorTypeCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPersonMiddleInitial(String str) {
            native_setPersonMiddleInitial(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPersonalIdNumber(String str) {
            native_setPersonalIdNumber(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPersonalIdNumberType(String str) {
            native_setPersonalIdNumberType(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPersonnelCategoryCode(String str) {
            native_setPersonnelCategoryCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPersonnelEntitlementConditionType(String str) {
            native_setPersonnelEntitlementConditionType(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setPlaceOfBirth(String str) {
            native_setPlaceOfBirth(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setProfessionalDrivingPermit(NativeProfessionalDrivingPermit nativeProfessionalDrivingPermit) {
            native_setProfessionalDrivingPermit(this.nativeRef, nativeProfessionalDrivingPermit);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setRace(String str) {
            native_setRace(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setRank(String str) {
            native_setRank(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setRelationshipCode(String str) {
            native_setRelationshipCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setRelationshipDescription(String str) {
            native_setRelationshipDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setRestrictionsCode(String str) {
            native_setRestrictionsCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setSecurityCode(String str) {
            native_setSecurityCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setServiceCode(String str) {
            native_setServiceCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setSex(String str) {
            native_setSex(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setSexType(Sex sex) {
            native_setSexType(this.nativeRef, sex);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setSponsorFlag(String str) {
            native_setSponsorFlag(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setSponsorName(String str) {
            native_setSponsorName(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setSponsorPersonDesignatorIdentifier(Integer num) {
            native_setSponsorPersonDesignatorIdentifier(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setStatusCode(String str) {
            native_setStatusCode(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setStatusCodeDescription(String str) {
            native_setStatusCodeDescription(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setVehicleClass(String str) {
            native_setVehicleClass(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setVehicleRestrictions(ArrayList<NativeVehicleRestriction> arrayList) {
            native_setVehicleRestrictions(this.nativeRef, arrayList);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setVersion(String str) {
            native_setVersion(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setWeightKg(Integer num) {
            native_setWeightKg(this.nativeRef, num);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeBarcodeResult
        public void setWeightLbs(Integer num) {
            native_setWeightLbs(this.nativeRef, num);
        }
    }

    public static native NativeBarcodeResult create();

    public abstract Integer getAamvaVersion();

    public abstract String getAddress();

    public abstract String getAliasFamilyName();

    public abstract String getAliasGivenName();

    public abstract String getAliasSuffixName();

    public abstract String getBloodType();

    public abstract String getBranchOfService();

    public abstract String getCardInstanceIdentifier();

    public abstract NativeDate getCardRevisionDate();

    public abstract ArrayList<String> getCategories();

    public abstract NativeDate getChampusEffectiveDate();

    public abstract NativeDate getChampusExpiryDate();

    public abstract String getCitizenshipStatus();

    public abstract String getCivilianHealthCareFlagCode();

    public abstract String getCivilianHealthCareFlagDescription();

    public abstract String getCommissaryFlagCode();

    public abstract String getCommissaryFlagDescription();

    public abstract String getCountryOfBirth();

    public abstract String getCountryOfBirthIso();

    public abstract NativeDate getDateOfBirth();

    public abstract NativeDate getDateOfExpiry();

    public abstract NativeDate getDateOfIssue();

    public abstract Integer getDeersDependentSuffixCode();

    public abstract String getDeersDependentSuffixDescription();

    public abstract HashMap<String, String> getDictionary();

    public abstract String getDirectCareFlagCode();

    public abstract String getDirectCareFlagDescription();

    public abstract String getDocumentCopy();

    public abstract String getDocumentDiscriminatorNumber();

    public abstract String getDocumentNumber();

    public abstract String getDriverNamePrefix();

    public abstract String getDriverNameSuffix();

    public abstract ArrayList<Integer> getDriverRestrictionCodes();

    public abstract String getEdiPersonIdentifier();

    public abstract String getEndorsementsCode();

    public abstract String getExchangeFlagCode();

    public abstract String getExchangeFlagDescription();

    public abstract String getEyeColor();

    public abstract Integer getFamilySequenceNumber();

    public abstract String getFirstName();

    public abstract String getFirstNameTruncation();

    public abstract String getFirstNameWithoutMiddleName();

    public abstract String getFormNumber();

    public abstract String getFullName();

    public abstract String getGenevaConventionCategory();

    public abstract String getHairColor();

    public abstract Integer getHeightCm();

    public abstract Integer getHeightInch();

    public abstract String getIIN();

    public abstract String getIdentificationType();

    public abstract String getIssuingJurisdiction();

    public abstract String getIssuingJurisdictionIso();

    public abstract String getJpegData();

    public abstract Integer getJurisdictionVersion();

    public abstract String getLastName();

    public abstract String getLastNameTruncation();

    public abstract String getLicenseCountryOfIssue();

    public abstract String getMiddleName();

    public abstract String getMiddleNameTruncation();

    public abstract String getMwrFlagCode();

    public abstract String getMwrFlagDescription();

    public abstract String getNationality();

    public abstract String getPayGrade();

    public abstract String getPayPlanCode();

    public abstract String getPayPlanGradeCode();

    public abstract Integer getPersonDesignatorDocument();

    public abstract String getPersonDesignatorTypeCode();

    public abstract String getPersonMiddleInitial();

    public abstract String getPersonalIdNumber();

    public abstract String getPersonalIdNumberType();

    public abstract String getPersonnelCategoryCode();

    public abstract String getPersonnelEntitlementConditionType();

    public abstract String getPlaceOfBirth();

    public abstract NativeProfessionalDrivingPermit getProfessionalDrivingPermit();

    public abstract String getRace();

    public abstract String getRank();

    public abstract String getRawData();

    public abstract String getRelationshipCode();

    public abstract String getRelationshipDescription();

    public abstract String getRestrictionsCode();

    public abstract String getSecurityCode();

    public abstract String getServiceCode();

    public abstract String getSex();

    public abstract String getSponsorFlag();

    public abstract String getSponsorName();

    public abstract Integer getSponsorPersonDesignatorIdentifier();

    public abstract String getStatusCode();

    public abstract String getStatusCodeDescription();

    public abstract String getVehicleClass();

    public abstract ArrayList<NativeVehicleRestriction> getVehicleRestrictions();

    public abstract String getVersion();

    public abstract Integer getWeightKg();

    public abstract Integer getWeightLbs();

    public abstract Boolean isRealId();

    public abstract void setAamvaVersion(Integer num);

    public abstract void setAddress(String str);

    public abstract void setAliasFamilyName(String str);

    public abstract void setAliasGivenName(String str);

    public abstract void setAliasSuffixName(String str);

    public abstract void setBloodType(String str);

    public abstract void setBranchOfService(String str);

    public abstract void setCardInstanceIdentifier(String str);

    public abstract void setCardRevisionDate(NativeDate nativeDate);

    public abstract void setCategories(ArrayList<String> arrayList);

    public abstract void setChampusEffectiveDate(NativeDate nativeDate);

    public abstract void setChampusExpiryDate(NativeDate nativeDate);

    public abstract void setCitizenshipStatus(String str);

    public abstract void setCivilianHealthCareFlagCode(String str);

    public abstract void setCivilianHealthCareFlagDescription(String str);

    public abstract void setCommissaryFlagCode(String str);

    public abstract void setCommissaryFlagDescription(String str);

    public abstract void setCountryOfBirth(String str);

    public abstract void setCountryOfBirthIso(String str);

    public abstract void setDateOfBirth(NativeDate nativeDate);

    public abstract void setDateOfExpiry(NativeDate nativeDate);

    public abstract void setDateOfIssue(NativeDate nativeDate);

    public abstract void setDeersDependentSuffixCode(Integer num);

    public abstract void setDeersDependentSuffixDescription(String str);

    public abstract void setDictionary(HashMap<String, String> map);

    public abstract void setDirectCareFlagCode(String str);

    public abstract void setDirectCareFlagDescription(String str);

    public abstract void setDocumentCopy(String str);

    public abstract void setDocumentDiscriminatorNumber(String str);

    public abstract void setDocumentNumber(String str);

    public abstract void setDocumentType(IdCaptureDocumentType idCaptureDocumentType);

    public abstract void setDriverNamePrefix(String str);

    public abstract void setDriverNameSuffix(String str);

    public abstract void setDriverRestrictionCodes(ArrayList<Integer> arrayList);

    public abstract void setEdiPersonIdentifier(String str);

    public abstract void setEndorsementsCode(String str);

    public abstract void setExchangeFlagCode(String str);

    public abstract void setExchangeFlagDescription(String str);

    public abstract void setEyeColor(String str);

    public abstract void setFamilySequenceNumber(Integer num);

    public abstract void setFirstName(String str);

    public abstract void setFirstNameTruncation(String str);

    public abstract void setFirstNameWithoutMiddleName(String str);

    public abstract void setFormNumber(String str);

    public abstract void setFullName(String str);

    public abstract void setGenevaConventionCategory(String str);

    public abstract void setHairColor(String str);

    public abstract void setHeightCm(Integer num);

    public abstract void setHeightInch(Integer num);

    public abstract void setIIN(String str);

    public abstract void setIdentificationType(String str);

    public abstract void setIsRealId(Boolean bool);

    public abstract void setIssuingCountry(IdCaptureRegion idCaptureRegion);

    public abstract void setIssuingCountryIso(String str);

    public abstract void setIssuingJurisdiction(String str);

    public abstract void setIssuingJurisdictionIso(String str);

    public abstract void setJpegData(String str);

    public abstract void setJurisdictionVersion(Integer num);

    public abstract void setLastName(String str);

    public abstract void setLastNameTruncation(String str);

    public abstract void setLicenseCountryOfIssue(String str);

    public abstract void setMiddleName(String str);

    public abstract void setMiddleNameTruncation(String str);

    public abstract void setMwrFlagCode(String str);

    public abstract void setMwrFlagDescription(String str);

    public abstract void setNationality(String str);

    public abstract void setPayGrade(String str);

    public abstract void setPayPlanCode(String str);

    public abstract void setPayPlanGradeCode(String str);

    public abstract void setPersonDesignatorDocument(Integer num);

    public abstract void setPersonDesignatorTypeCode(String str);

    public abstract void setPersonMiddleInitial(String str);

    public abstract void setPersonalIdNumber(String str);

    public abstract void setPersonalIdNumberType(String str);

    public abstract void setPersonnelCategoryCode(String str);

    public abstract void setPersonnelEntitlementConditionType(String str);

    public abstract void setPlaceOfBirth(String str);

    public abstract void setProfessionalDrivingPermit(NativeProfessionalDrivingPermit nativeProfessionalDrivingPermit);

    public abstract void setRace(String str);

    public abstract void setRank(String str);

    public abstract void setRelationshipCode(String str);

    public abstract void setRelationshipDescription(String str);

    public abstract void setRestrictionsCode(String str);

    public abstract void setSecurityCode(String str);

    public abstract void setServiceCode(String str);

    public abstract void setSex(String str);

    public abstract void setSexType(Sex sex);

    public abstract void setSponsorFlag(String str);

    public abstract void setSponsorName(String str);

    public abstract void setSponsorPersonDesignatorIdentifier(Integer num);

    public abstract void setStatusCode(String str);

    public abstract void setStatusCodeDescription(String str);

    public abstract void setVehicleClass(String str);

    public abstract void setVehicleRestrictions(ArrayList<NativeVehicleRestriction> arrayList);

    public abstract void setVersion(String str);

    public abstract void setWeightKg(Integer num);

    public abstract void setWeightLbs(Integer num);
}
