package com.microblink.blinkid.core.result.viz;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.microblink.blinkid.core.b;
import com.microblink.blinkid.core.result.DateResult;
import com.microblink.blinkid.core.result.DependentInfo;
import com.microblink.blinkid.core.result.DriverLicenseDetailedInfo;
import com.microblink.blinkid.core.result.StringResult;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class VizResult {
    public static final Companion Companion = new Companion(0);
    public final StringResult additionalAddressInformation;
    public final StringResult additionalNameInformation;
    public final StringResult additionalOptionalAddressInformation;
    public final StringResult additionalPersonalIdNumber;
    public final StringResult address;
    public final StringResult bloodType;
    public final StringResult certificateNumber;
    public final StringResult countryCode;
    public final DateResult<StringResult> dateOfBirth;
    public final DateResult<StringResult> dateOfExpiry;
    public final boolean dateOfExpiryPermanent;
    public final DateResult<StringResult> dateOfIssue;
    public final DependentInfo[] dependentsInfo;
    public final StringResult documentAdditionalNumber;
    public final StringResult documentNumber;
    public final StringResult documentOptionalAdditionalNumber;
    public final StringResult documentSubtype;
    public final DriverLicenseDetailedInfo<StringResult> driverLicenseDetailedInfo;
    public final StringResult eligibilityCategory;
    public final StringResult employer;
    public final StringResult fathersName;
    public final StringResult firstName;
    public final StringResult fullName;
    public final StringResult issuingAuthority;
    public final StringResult lastName;
    public final StringResult localizedName;
    public final StringResult manufacturingYear;
    public final StringResult maritalStatus;
    public final StringResult mothersName;
    public final StringResult nationalInsuranceNumber;
    public final StringResult nationality;
    public final StringResult personalIdNumber;
    public final StringResult placeOfBirth;
    public final StringResult profession;
    public final StringResult race;
    public final StringResult religion;
    public final StringResult remarks;
    public final StringResult residencePermitType;
    public final StringResult residentialStatus;
    public final StringResult sex;
    public final StringResult specificDocumentValidity;
    public final StringResult sponsor;
    public final StringResult vehicleOwner;
    public final StringResult vehicleType;
    public final StringResult visaType;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0016\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\b\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\n\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000b\u0010\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\u0007J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\r\u0010\u0007J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000e\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000f\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0010\u0010\u0007J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0011\u0010\u0007J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0007J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0013\u0010\u0007J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0014\u0010\u0007J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0015\u0010\u0007J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0016\u0010\u0007J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0017\u0010\u0007J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0018\u0010\u0007J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0019\u0010\u0007J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001a\u0010\u0007J\u0018\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001b\u0010\u0007J\u0018\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001c\u0010\u0007J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001d\u0010\u0007J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001e\u0010\u0007J\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\"\u0010\u0007J\u0018\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b#\u0010\u0007J\u0018\u0010$\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b$\u0010\u0007J\u0018\u0010%\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b%\u0010\u0007J\u0018\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b&\u0010\u0007J\u0018\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b'\u0010\u0007J\u0018\u0010(\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b(\u0010\u0007J\u0018\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b)\u0010\u0007J\u0018\u0010*\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b*\u0010\u0007J\u0018\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b+\u0010\u0007J\u0018\u0010,\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b,\u0010\u0007J\u0018\u0010-\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b-\u0010\u0007J\u0018\u0010.\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b.\u0010\u0007J\u0018\u0010/\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b/\u0010\u0007J\u0018\u00100\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b0\u0010\u0007J\u0018\u00101\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b1\u0010\u0007J\u001a\u00103\u001a\u0004\u0018\u0001022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b5\u0010\u0007J\u0018\u00106\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b6\u0010\u0007J\u0018\u00107\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b7\u0010\u0007¨\u00068"}, d2 = {"Lcom/microblink/blinkid/core/result/viz/VizResult$Companion;", "", "<init>", "()V", "", "nativePointer", "nativeGetFirstName", "(J)J", "nativeGetLastName", "nativeGetFullName", "nativeGetAdditionalNameInformation", "nativeGetLocalizedName", "nativeGetFathersName", "nativeGetMothersName", "nativeGetAddress", "nativeGetAdditionalAddressInformation", "nativeGetAdditionalOptionalAddressInformation", "nativeGetPlaceOfBirth", "nativeGetNationality", "nativeGetRace", "nativeGetReligion", "nativeGetProfession", "nativeGetMaritalStatus", "nativeGetResidentialStatus", "nativeGetEmployer", "nativeGetSex", "nativeGetSponsor", "nativeGetBloodType", "nativeGetDateOfBirth", "nativeGetDateOfIssue", "nativeGetDateOfExpiry", "", "nativeGetDateOfExpiryPermanent", "(J)Z", "nativeGetDocumentNumber", "nativeGetPersonalIdNumber", "nativeGetDocumentAdditionalNumber", "nativeGetDocumentOptionalAdditionalNumber", "nativeGetAdditionalPersonalIdNumber", "nativeGetIssuingAuthority", "nativeGetVisaType", "nativeGetDriverLicenseDetailedInfo", "nativeGetDocumentSubtype", "nativeGetRemarks", "nativeGetResidencePermitType", "nativeGetManufacturingYear", "nativeGetVehicleType", "nativeGetVehicleOwner", "nativeGetEligibilityCategory", "nativeGetSpecificDocumentValidity", "", "nativeGetDependentsInfo", "(J)[J", "nativeGetCountryCode", "nativeGetCertificateNumber", "nativeGetNationalInsuranceNumber", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native long nativeGetAdditionalAddressInformation(long nativePointer);

        private final native long nativeGetAdditionalNameInformation(long nativePointer);

        private final native long nativeGetAdditionalOptionalAddressInformation(long nativePointer);

        private final native long nativeGetAdditionalPersonalIdNumber(long nativePointer);

        private final native long nativeGetAddress(long nativePointer);

        private final native long nativeGetBloodType(long nativePointer);

        private final native long nativeGetCertificateNumber(long nativePointer);

        private final native long nativeGetCountryCode(long nativePointer);

        private final native long nativeGetDateOfBirth(long nativePointer);

        private final native long nativeGetDateOfExpiry(long nativePointer);

        private final native boolean nativeGetDateOfExpiryPermanent(long nativePointer);

        private final native long nativeGetDateOfIssue(long nativePointer);

        private final native long[] nativeGetDependentsInfo(long nativePointer);

        private final native long nativeGetDocumentAdditionalNumber(long nativePointer);

        private final native long nativeGetDocumentNumber(long nativePointer);

        private final native long nativeGetDocumentOptionalAdditionalNumber(long nativePointer);

        private final native long nativeGetDocumentSubtype(long nativePointer);

        private final native long nativeGetDriverLicenseDetailedInfo(long nativePointer);

        private final native long nativeGetEligibilityCategory(long nativePointer);

        private final native long nativeGetEmployer(long nativePointer);

        private final native long nativeGetFathersName(long nativePointer);

        private final native long nativeGetFirstName(long nativePointer);

        private final native long nativeGetFullName(long nativePointer);

        private final native long nativeGetIssuingAuthority(long nativePointer);

        private final native long nativeGetLastName(long nativePointer);

        private final native long nativeGetLocalizedName(long nativePointer);

        private final native long nativeGetManufacturingYear(long nativePointer);

        private final native long nativeGetMaritalStatus(long nativePointer);

        private final native long nativeGetMothersName(long nativePointer);

        private final native long nativeGetNationalInsuranceNumber(long nativePointer);

        private final native long nativeGetNationality(long nativePointer);

        private final native long nativeGetPersonalIdNumber(long nativePointer);

        private final native long nativeGetPlaceOfBirth(long nativePointer);

        private final native long nativeGetProfession(long nativePointer);

        private final native long nativeGetRace(long nativePointer);

        private final native long nativeGetReligion(long nativePointer);

        private final native long nativeGetRemarks(long nativePointer);

        private final native long nativeGetResidencePermitType(long nativePointer);

        private final native long nativeGetResidentialStatus(long nativePointer);

        private final native long nativeGetSex(long nativePointer);

        private final native long nativeGetSpecificDocumentValidity(long nativePointer);

        private final native long nativeGetSponsor(long nativePointer);

        private final native long nativeGetVehicleOwner(long nativePointer);

        private final native long nativeGetVehicleType(long nativePointer);

        private final native long nativeGetVisaType(long nativePointer);

        public final VizResult fromVizResultPointer$blinkid_core_distribute(long j2) {
            DependentInfo[] dependentInfoArr;
            long[] jArrNativeGetDependentsInfo = nativeGetDependentsInfo(j2);
            if (jArrNativeGetDependentsInfo != null) {
                ArrayList arrayList = new ArrayList(jArrNativeGetDependentsInfo.length);
                for (long j3 : jArrNativeGetDependentsInfo) {
                    arrayList.add(DependentInfo.Companion.fromDependentInfoPointer$blinkid_core_distribute(j3));
                }
                dependentInfoArr = (DependentInfo[]) arrayList.toArray(new DependentInfo[0]);
            } else {
                dependentInfoArr = null;
            }
            DependentInfo[] dependentInfoArr2 = dependentInfoArr;
            StringResult.Companion companion = StringResult.Companion;
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetFirstName(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute2 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetLastName(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute3 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetFullName(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute4 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetAdditionalNameInformation(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute5 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetLocalizedName(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute6 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetFathersName(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute7 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetMothersName(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute8 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetAddress(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute9 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetAdditionalAddressInformation(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute10 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetAdditionalOptionalAddressInformation(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute11 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetPlaceOfBirth(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute12 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetNationality(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute13 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetRace(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute14 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetReligion(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute15 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetProfession(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute16 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetMaritalStatus(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute17 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetResidentialStatus(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute18 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetEmployer(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute19 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetSex(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute20 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetSponsor(j2));
            StringResult stringResultFromStringResultPointer$blinkid_core_distribute21 = companion.fromStringResultPointer$blinkid_core_distribute(nativeGetBloodType(j2));
            DateResult.Companion companion2 = DateResult.Companion;
            return new VizResult(stringResultFromStringResultPointer$blinkid_core_distribute, stringResultFromStringResultPointer$blinkid_core_distribute2, stringResultFromStringResultPointer$blinkid_core_distribute3, stringResultFromStringResultPointer$blinkid_core_distribute4, stringResultFromStringResultPointer$blinkid_core_distribute5, stringResultFromStringResultPointer$blinkid_core_distribute6, stringResultFromStringResultPointer$blinkid_core_distribute7, stringResultFromStringResultPointer$blinkid_core_distribute8, stringResultFromStringResultPointer$blinkid_core_distribute9, stringResultFromStringResultPointer$blinkid_core_distribute10, stringResultFromStringResultPointer$blinkid_core_distribute11, stringResultFromStringResultPointer$blinkid_core_distribute12, stringResultFromStringResultPointer$blinkid_core_distribute13, stringResultFromStringResultPointer$blinkid_core_distribute14, stringResultFromStringResultPointer$blinkid_core_distribute15, stringResultFromStringResultPointer$blinkid_core_distribute16, stringResultFromStringResultPointer$blinkid_core_distribute17, stringResultFromStringResultPointer$blinkid_core_distribute18, stringResultFromStringResultPointer$blinkid_core_distribute19, stringResultFromStringResultPointer$blinkid_core_distribute20, stringResultFromStringResultPointer$blinkid_core_distribute21, companion2.fromDateResultPointer$blinkid_core_distribute(nativeGetDateOfBirth(j2)), companion2.fromDateResultPointer$blinkid_core_distribute(nativeGetDateOfIssue(j2)), companion2.fromDateResultPointer$blinkid_core_distribute(nativeGetDateOfExpiry(j2)), nativeGetDateOfExpiryPermanent(j2), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetDocumentNumber(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetPersonalIdNumber(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetDocumentAdditionalNumber(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetDocumentOptionalAdditionalNumber(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetAdditionalPersonalIdNumber(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetIssuingAuthority(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetVisaType(j2)), DriverLicenseDetailedInfo.Companion.fromDriverLicenseDetailedInfoPointer(nativeGetDriverLicenseDetailedInfo(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetDocumentSubtype(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetRemarks(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetResidencePermitType(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetManufacturingYear(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetVehicleType(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetVehicleOwner(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetEligibilityCategory(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetSpecificDocumentValidity(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetCountryCode(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetCertificateNumber(j2)), companion.fromStringResultPointer$blinkid_core_distribute(nativeGetNationalInsuranceNumber(j2)), dependentInfoArr2);
        }
    }

    public VizResult(StringResult stringResult, StringResult stringResult2, StringResult stringResult3, StringResult stringResult4, StringResult stringResult5, StringResult stringResult6, StringResult stringResult7, StringResult stringResult8, StringResult stringResult9, StringResult stringResult10, StringResult stringResult11, StringResult stringResult12, StringResult stringResult13, StringResult stringResult14, StringResult stringResult15, StringResult stringResult16, StringResult stringResult17, StringResult stringResult18, StringResult stringResult19, StringResult stringResult20, StringResult stringResult21, DateResult<StringResult> dateResult, DateResult<StringResult> dateResult2, DateResult<StringResult> dateResult3, boolean z2, StringResult stringResult22, StringResult stringResult23, StringResult stringResult24, StringResult stringResult25, StringResult stringResult26, StringResult stringResult27, StringResult stringResult28, DriverLicenseDetailedInfo<StringResult> driverLicenseDetailedInfo, StringResult stringResult29, StringResult stringResult30, StringResult stringResult31, StringResult stringResult32, StringResult stringResult33, StringResult stringResult34, StringResult stringResult35, StringResult stringResult36, StringResult stringResult37, StringResult stringResult38, StringResult stringResult39, DependentInfo[] dependentInfoArr) {
        this.firstName = stringResult;
        this.lastName = stringResult2;
        this.fullName = stringResult3;
        this.additionalNameInformation = stringResult4;
        this.localizedName = stringResult5;
        this.fathersName = stringResult6;
        this.mothersName = stringResult7;
        this.address = stringResult8;
        this.additionalAddressInformation = stringResult9;
        this.additionalOptionalAddressInformation = stringResult10;
        this.placeOfBirth = stringResult11;
        this.nationality = stringResult12;
        this.race = stringResult13;
        this.religion = stringResult14;
        this.profession = stringResult15;
        this.maritalStatus = stringResult16;
        this.residentialStatus = stringResult17;
        this.employer = stringResult18;
        this.sex = stringResult19;
        this.sponsor = stringResult20;
        this.bloodType = stringResult21;
        this.dateOfBirth = dateResult;
        this.dateOfIssue = dateResult2;
        this.dateOfExpiry = dateResult3;
        this.dateOfExpiryPermanent = z2;
        this.documentNumber = stringResult22;
        this.personalIdNumber = stringResult23;
        this.documentAdditionalNumber = stringResult24;
        this.documentOptionalAdditionalNumber = stringResult25;
        this.additionalPersonalIdNumber = stringResult26;
        this.issuingAuthority = stringResult27;
        this.visaType = stringResult28;
        this.driverLicenseDetailedInfo = driverLicenseDetailedInfo;
        this.documentSubtype = stringResult29;
        this.remarks = stringResult30;
        this.residencePermitType = stringResult31;
        this.manufacturingYear = stringResult32;
        this.vehicleType = stringResult33;
        this.vehicleOwner = stringResult34;
        this.eligibilityCategory = stringResult35;
        this.specificDocumentValidity = stringResult36;
        this.countryCode = stringResult37;
        this.certificateNumber = stringResult38;
        this.nationalInsuranceNumber = stringResult39;
        this.dependentsInfo = dependentInfoArr;
    }

    public static VizResult copy$default(VizResult vizResult, StringResult stringResult, StringResult stringResult2, StringResult stringResult3, StringResult stringResult4, StringResult stringResult5, StringResult stringResult6, StringResult stringResult7, StringResult stringResult8, StringResult stringResult9, StringResult stringResult10, StringResult stringResult11, StringResult stringResult12, StringResult stringResult13, StringResult stringResult14, StringResult stringResult15, StringResult stringResult16, StringResult stringResult17, StringResult stringResult18, StringResult stringResult19, StringResult stringResult20, StringResult stringResult21, DateResult dateResult, DateResult dateResult2, DateResult dateResult3, boolean z2, StringResult stringResult22, StringResult stringResult23, StringResult stringResult24, StringResult stringResult25, StringResult stringResult26, StringResult stringResult27, StringResult stringResult28, DriverLicenseDetailedInfo driverLicenseDetailedInfo, StringResult stringResult29, StringResult stringResult30, StringResult stringResult31, StringResult stringResult32, StringResult stringResult33, StringResult stringResult34, StringResult stringResult35, StringResult stringResult36, StringResult stringResult37, StringResult stringResult38, StringResult stringResult39, DependentInfo[] dependentInfoArr, int i2, int i3, Object obj) {
        StringResult stringResult40 = (i2 & 1) != 0 ? vizResult.firstName : stringResult;
        StringResult stringResult41 = (i2 & 2) != 0 ? vizResult.lastName : stringResult2;
        StringResult stringResult42 = (i2 & 4) != 0 ? vizResult.fullName : stringResult3;
        StringResult stringResult43 = (i2 & 8) != 0 ? vizResult.additionalNameInformation : stringResult4;
        StringResult stringResult44 = (i2 & 16) != 0 ? vizResult.localizedName : stringResult5;
        StringResult stringResult45 = (i2 & 32) != 0 ? vizResult.fathersName : stringResult6;
        StringResult stringResult46 = (i2 & 64) != 0 ? vizResult.mothersName : stringResult7;
        StringResult stringResult47 = (i2 & 128) != 0 ? vizResult.address : stringResult8;
        StringResult stringResult48 = (i2 & 256) != 0 ? vizResult.additionalAddressInformation : stringResult9;
        StringResult stringResult49 = (i2 & 512) != 0 ? vizResult.additionalOptionalAddressInformation : stringResult10;
        StringResult stringResult50 = (i2 & 1024) != 0 ? vizResult.placeOfBirth : stringResult11;
        StringResult stringResult51 = (i2 & 2048) != 0 ? vizResult.nationality : stringResult12;
        StringResult stringResult52 = (i2 & 4096) != 0 ? vizResult.race : stringResult13;
        StringResult stringResult53 = stringResult40;
        StringResult stringResult54 = (i2 & 8192) != 0 ? vizResult.religion : stringResult14;
        StringResult stringResult55 = (i2 & 16384) != 0 ? vizResult.profession : stringResult15;
        StringResult stringResult56 = (i2 & 32768) != 0 ? vizResult.maritalStatus : stringResult16;
        StringResult stringResult57 = (i2 & 65536) != 0 ? vizResult.residentialStatus : stringResult17;
        StringResult stringResult58 = (i2 & 131072) != 0 ? vizResult.employer : stringResult18;
        StringResult stringResult59 = (i2 & 262144) != 0 ? vizResult.sex : stringResult19;
        StringResult stringResult60 = (i2 & 524288) != 0 ? vizResult.sponsor : stringResult20;
        StringResult stringResult61 = (i2 & 1048576) != 0 ? vizResult.bloodType : stringResult21;
        DateResult dateResult4 = (i2 & 2097152) != 0 ? vizResult.dateOfBirth : dateResult;
        DateResult dateResult5 = (i2 & 4194304) != 0 ? vizResult.dateOfIssue : dateResult2;
        DateResult dateResult6 = (i2 & 8388608) != 0 ? vizResult.dateOfExpiry : dateResult3;
        boolean z3 = (i2 & 16777216) != 0 ? vizResult.dateOfExpiryPermanent : z2;
        StringResult stringResult62 = (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? vizResult.documentNumber : stringResult22;
        StringResult stringResult63 = (i2 & 67108864) != 0 ? vizResult.personalIdNumber : stringResult23;
        StringResult stringResult64 = (i2 & 134217728) != 0 ? vizResult.documentAdditionalNumber : stringResult24;
        StringResult stringResult65 = (i2 & 268435456) != 0 ? vizResult.documentOptionalAdditionalNumber : stringResult25;
        StringResult stringResult66 = (i2 & 536870912) != 0 ? vizResult.additionalPersonalIdNumber : stringResult26;
        StringResult stringResult67 = (i2 & 1073741824) != 0 ? vizResult.issuingAuthority : stringResult27;
        StringResult stringResult68 = (i2 & Integer.MIN_VALUE) != 0 ? vizResult.visaType : stringResult28;
        DriverLicenseDetailedInfo driverLicenseDetailedInfo2 = (i3 & 1) != 0 ? vizResult.driverLicenseDetailedInfo : driverLicenseDetailedInfo;
        StringResult stringResult69 = (i3 & 2) != 0 ? vizResult.documentSubtype : stringResult29;
        StringResult stringResult70 = (i3 & 4) != 0 ? vizResult.remarks : stringResult30;
        StringResult stringResult71 = (i3 & 8) != 0 ? vizResult.residencePermitType : stringResult31;
        StringResult stringResult72 = (i3 & 16) != 0 ? vizResult.manufacturingYear : stringResult32;
        StringResult stringResult73 = (i3 & 32) != 0 ? vizResult.vehicleType : stringResult33;
        StringResult stringResult74 = (i3 & 64) != 0 ? vizResult.vehicleOwner : stringResult34;
        StringResult stringResult75 = (i3 & 128) != 0 ? vizResult.eligibilityCategory : stringResult35;
        StringResult stringResult76 = (i3 & 256) != 0 ? vizResult.specificDocumentValidity : stringResult36;
        StringResult stringResult77 = (i3 & 512) != 0 ? vizResult.countryCode : stringResult37;
        StringResult stringResult78 = (i3 & 1024) != 0 ? vizResult.certificateNumber : stringResult38;
        StringResult stringResult79 = (i3 & 2048) != 0 ? vizResult.nationalInsuranceNumber : stringResult39;
        DependentInfo[] dependentInfoArr2 = (i3 & 4096) != 0 ? vizResult.dependentsInfo : dependentInfoArr;
        vizResult.getClass();
        return new VizResult(stringResult53, stringResult41, stringResult42, stringResult43, stringResult44, stringResult45, stringResult46, stringResult47, stringResult48, stringResult49, stringResult50, stringResult51, stringResult52, stringResult54, stringResult55, stringResult56, stringResult57, stringResult58, stringResult59, stringResult60, stringResult61, dateResult4, dateResult5, dateResult6, z3, stringResult62, stringResult63, stringResult64, stringResult65, stringResult66, stringResult67, stringResult68, driverLicenseDetailedInfo2, stringResult69, stringResult70, stringResult71, stringResult72, stringResult73, stringResult74, stringResult75, stringResult76, stringResult77, stringResult78, stringResult79, dependentInfoArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VizResult)) {
            return false;
        }
        VizResult vizResult = (VizResult) obj;
        return Intrinsics.areEqual(this.firstName, vizResult.firstName) && Intrinsics.areEqual(this.lastName, vizResult.lastName) && Intrinsics.areEqual(this.fullName, vizResult.fullName) && Intrinsics.areEqual(this.additionalNameInformation, vizResult.additionalNameInformation) && Intrinsics.areEqual(this.localizedName, vizResult.localizedName) && Intrinsics.areEqual(this.fathersName, vizResult.fathersName) && Intrinsics.areEqual(this.mothersName, vizResult.mothersName) && Intrinsics.areEqual(this.address, vizResult.address) && Intrinsics.areEqual(this.additionalAddressInformation, vizResult.additionalAddressInformation) && Intrinsics.areEqual(this.additionalOptionalAddressInformation, vizResult.additionalOptionalAddressInformation) && Intrinsics.areEqual(this.placeOfBirth, vizResult.placeOfBirth) && Intrinsics.areEqual(this.nationality, vizResult.nationality) && Intrinsics.areEqual(this.race, vizResult.race) && Intrinsics.areEqual(this.religion, vizResult.religion) && Intrinsics.areEqual(this.profession, vizResult.profession) && Intrinsics.areEqual(this.maritalStatus, vizResult.maritalStatus) && Intrinsics.areEqual(this.residentialStatus, vizResult.residentialStatus) && Intrinsics.areEqual(this.employer, vizResult.employer) && Intrinsics.areEqual(this.sex, vizResult.sex) && Intrinsics.areEqual(this.sponsor, vizResult.sponsor) && Intrinsics.areEqual(this.bloodType, vizResult.bloodType) && Intrinsics.areEqual(this.dateOfBirth, vizResult.dateOfBirth) && Intrinsics.areEqual(this.dateOfIssue, vizResult.dateOfIssue) && Intrinsics.areEqual(this.dateOfExpiry, vizResult.dateOfExpiry) && this.dateOfExpiryPermanent == vizResult.dateOfExpiryPermanent && Intrinsics.areEqual(this.documentNumber, vizResult.documentNumber) && Intrinsics.areEqual(this.personalIdNumber, vizResult.personalIdNumber) && Intrinsics.areEqual(this.documentAdditionalNumber, vizResult.documentAdditionalNumber) && Intrinsics.areEqual(this.documentOptionalAdditionalNumber, vizResult.documentOptionalAdditionalNumber) && Intrinsics.areEqual(this.additionalPersonalIdNumber, vizResult.additionalPersonalIdNumber) && Intrinsics.areEqual(this.issuingAuthority, vizResult.issuingAuthority) && Intrinsics.areEqual(this.visaType, vizResult.visaType) && Intrinsics.areEqual(this.driverLicenseDetailedInfo, vizResult.driverLicenseDetailedInfo) && Intrinsics.areEqual(this.documentSubtype, vizResult.documentSubtype) && Intrinsics.areEqual(this.remarks, vizResult.remarks) && Intrinsics.areEqual(this.residencePermitType, vizResult.residencePermitType) && Intrinsics.areEqual(this.manufacturingYear, vizResult.manufacturingYear) && Intrinsics.areEqual(this.vehicleType, vizResult.vehicleType) && Intrinsics.areEqual(this.vehicleOwner, vizResult.vehicleOwner) && Intrinsics.areEqual(this.eligibilityCategory, vizResult.eligibilityCategory) && Intrinsics.areEqual(this.specificDocumentValidity, vizResult.specificDocumentValidity) && Intrinsics.areEqual(this.countryCode, vizResult.countryCode) && Intrinsics.areEqual(this.certificateNumber, vizResult.certificateNumber) && Intrinsics.areEqual(this.nationalInsuranceNumber, vizResult.nationalInsuranceNumber) && Intrinsics.areEqual(this.dependentsInfo, vizResult.dependentsInfo);
    }

    public final int hashCode() {
        StringResult stringResult = this.firstName;
        int iHashCode = (stringResult == null ? 0 : stringResult.hashCode()) * 31;
        StringResult stringResult2 = this.lastName;
        int iHashCode2 = (iHashCode + (stringResult2 == null ? 0 : stringResult2.hashCode())) * 31;
        StringResult stringResult3 = this.fullName;
        int iHashCode3 = (iHashCode2 + (stringResult3 == null ? 0 : stringResult3.hashCode())) * 31;
        StringResult stringResult4 = this.additionalNameInformation;
        int iHashCode4 = (iHashCode3 + (stringResult4 == null ? 0 : stringResult4.hashCode())) * 31;
        StringResult stringResult5 = this.localizedName;
        int iHashCode5 = (iHashCode4 + (stringResult5 == null ? 0 : stringResult5.hashCode())) * 31;
        StringResult stringResult6 = this.fathersName;
        int iHashCode6 = (iHashCode5 + (stringResult6 == null ? 0 : stringResult6.hashCode())) * 31;
        StringResult stringResult7 = this.mothersName;
        int iHashCode7 = (iHashCode6 + (stringResult7 == null ? 0 : stringResult7.hashCode())) * 31;
        StringResult stringResult8 = this.address;
        int iHashCode8 = (iHashCode7 + (stringResult8 == null ? 0 : stringResult8.hashCode())) * 31;
        StringResult stringResult9 = this.additionalAddressInformation;
        int iHashCode9 = (iHashCode8 + (stringResult9 == null ? 0 : stringResult9.hashCode())) * 31;
        StringResult stringResult10 = this.additionalOptionalAddressInformation;
        int iHashCode10 = (iHashCode9 + (stringResult10 == null ? 0 : stringResult10.hashCode())) * 31;
        StringResult stringResult11 = this.placeOfBirth;
        int iHashCode11 = (iHashCode10 + (stringResult11 == null ? 0 : stringResult11.hashCode())) * 31;
        StringResult stringResult12 = this.nationality;
        int iHashCode12 = (iHashCode11 + (stringResult12 == null ? 0 : stringResult12.hashCode())) * 31;
        StringResult stringResult13 = this.race;
        int iHashCode13 = (iHashCode12 + (stringResult13 == null ? 0 : stringResult13.hashCode())) * 31;
        StringResult stringResult14 = this.religion;
        int iHashCode14 = (iHashCode13 + (stringResult14 == null ? 0 : stringResult14.hashCode())) * 31;
        StringResult stringResult15 = this.profession;
        int iHashCode15 = (iHashCode14 + (stringResult15 == null ? 0 : stringResult15.hashCode())) * 31;
        StringResult stringResult16 = this.maritalStatus;
        int iHashCode16 = (iHashCode15 + (stringResult16 == null ? 0 : stringResult16.hashCode())) * 31;
        StringResult stringResult17 = this.residentialStatus;
        int iHashCode17 = (iHashCode16 + (stringResult17 == null ? 0 : stringResult17.hashCode())) * 31;
        StringResult stringResult18 = this.employer;
        int iHashCode18 = (iHashCode17 + (stringResult18 == null ? 0 : stringResult18.hashCode())) * 31;
        StringResult stringResult19 = this.sex;
        int iHashCode19 = (iHashCode18 + (stringResult19 == null ? 0 : stringResult19.hashCode())) * 31;
        StringResult stringResult20 = this.sponsor;
        int iHashCode20 = (iHashCode19 + (stringResult20 == null ? 0 : stringResult20.hashCode())) * 31;
        StringResult stringResult21 = this.bloodType;
        int iHashCode21 = (iHashCode20 + (stringResult21 == null ? 0 : stringResult21.hashCode())) * 31;
        DateResult<StringResult> dateResult = this.dateOfBirth;
        int iHashCode22 = (iHashCode21 + (dateResult == null ? 0 : dateResult.hashCode())) * 31;
        DateResult<StringResult> dateResult2 = this.dateOfIssue;
        int iHashCode23 = (iHashCode22 + (dateResult2 == null ? 0 : dateResult2.hashCode())) * 31;
        DateResult<StringResult> dateResult3 = this.dateOfExpiry;
        int iA = b.a(this.dateOfExpiryPermanent, (iHashCode23 + (dateResult3 == null ? 0 : dateResult3.hashCode())) * 31, 31);
        StringResult stringResult22 = this.documentNumber;
        int iHashCode24 = (iA + (stringResult22 == null ? 0 : stringResult22.hashCode())) * 31;
        StringResult stringResult23 = this.personalIdNumber;
        int iHashCode25 = (iHashCode24 + (stringResult23 == null ? 0 : stringResult23.hashCode())) * 31;
        StringResult stringResult24 = this.documentAdditionalNumber;
        int iHashCode26 = (iHashCode25 + (stringResult24 == null ? 0 : stringResult24.hashCode())) * 31;
        StringResult stringResult25 = this.documentOptionalAdditionalNumber;
        int iHashCode27 = (iHashCode26 + (stringResult25 == null ? 0 : stringResult25.hashCode())) * 31;
        StringResult stringResult26 = this.additionalPersonalIdNumber;
        int iHashCode28 = (iHashCode27 + (stringResult26 == null ? 0 : stringResult26.hashCode())) * 31;
        StringResult stringResult27 = this.issuingAuthority;
        int iHashCode29 = (iHashCode28 + (stringResult27 == null ? 0 : stringResult27.hashCode())) * 31;
        StringResult stringResult28 = this.visaType;
        int iHashCode30 = (iHashCode29 + (stringResult28 == null ? 0 : stringResult28.hashCode())) * 31;
        DriverLicenseDetailedInfo<StringResult> driverLicenseDetailedInfo = this.driverLicenseDetailedInfo;
        int iHashCode31 = (iHashCode30 + (driverLicenseDetailedInfo == null ? 0 : driverLicenseDetailedInfo.hashCode())) * 31;
        StringResult stringResult29 = this.documentSubtype;
        int iHashCode32 = (iHashCode31 + (stringResult29 == null ? 0 : stringResult29.hashCode())) * 31;
        StringResult stringResult30 = this.remarks;
        int iHashCode33 = (iHashCode32 + (stringResult30 == null ? 0 : stringResult30.hashCode())) * 31;
        StringResult stringResult31 = this.residencePermitType;
        int iHashCode34 = (iHashCode33 + (stringResult31 == null ? 0 : stringResult31.hashCode())) * 31;
        StringResult stringResult32 = this.manufacturingYear;
        int iHashCode35 = (iHashCode34 + (stringResult32 == null ? 0 : stringResult32.hashCode())) * 31;
        StringResult stringResult33 = this.vehicleType;
        int iHashCode36 = (iHashCode35 + (stringResult33 == null ? 0 : stringResult33.hashCode())) * 31;
        StringResult stringResult34 = this.vehicleOwner;
        int iHashCode37 = (iHashCode36 + (stringResult34 == null ? 0 : stringResult34.hashCode())) * 31;
        StringResult stringResult35 = this.eligibilityCategory;
        int iHashCode38 = (iHashCode37 + (stringResult35 == null ? 0 : stringResult35.hashCode())) * 31;
        StringResult stringResult36 = this.specificDocumentValidity;
        int iHashCode39 = (iHashCode38 + (stringResult36 == null ? 0 : stringResult36.hashCode())) * 31;
        StringResult stringResult37 = this.countryCode;
        int iHashCode40 = (iHashCode39 + (stringResult37 == null ? 0 : stringResult37.hashCode())) * 31;
        StringResult stringResult38 = this.certificateNumber;
        int iHashCode41 = (iHashCode40 + (stringResult38 == null ? 0 : stringResult38.hashCode())) * 31;
        StringResult stringResult39 = this.nationalInsuranceNumber;
        int iHashCode42 = (iHashCode41 + (stringResult39 == null ? 0 : stringResult39.hashCode())) * 31;
        DependentInfo[] dependentInfoArr = this.dependentsInfo;
        return iHashCode42 + (dependentInfoArr != null ? Arrays.hashCode(dependentInfoArr) : 0);
    }

    public final String toString() {
        return "VizResult(firstName=" + this.firstName + ", lastName=" + this.lastName + ", fullName=" + this.fullName + ", additionalNameInformation=" + this.additionalNameInformation + ", localizedName=" + this.localizedName + ", fathersName=" + this.fathersName + ", mothersName=" + this.mothersName + ", address=" + this.address + ", additionalAddressInformation=" + this.additionalAddressInformation + ", additionalOptionalAddressInformation=" + this.additionalOptionalAddressInformation + ", placeOfBirth=" + this.placeOfBirth + ", nationality=" + this.nationality + ", race=" + this.race + ", religion=" + this.religion + ", profession=" + this.profession + ", maritalStatus=" + this.maritalStatus + ", residentialStatus=" + this.residentialStatus + ", employer=" + this.employer + ", sex=" + this.sex + ", sponsor=" + this.sponsor + ", bloodType=" + this.bloodType + ", dateOfBirth=" + this.dateOfBirth + ", dateOfIssue=" + this.dateOfIssue + ", dateOfExpiry=" + this.dateOfExpiry + ", dateOfExpiryPermanent=" + this.dateOfExpiryPermanent + ", documentNumber=" + this.documentNumber + ", personalIdNumber=" + this.personalIdNumber + ", documentAdditionalNumber=" + this.documentAdditionalNumber + ", documentOptionalAdditionalNumber=" + this.documentOptionalAdditionalNumber + ", additionalPersonalIdNumber=" + this.additionalPersonalIdNumber + ", issuingAuthority=" + this.issuingAuthority + ", visaType=" + this.visaType + ", driverLicenseDetailedInfo=" + this.driverLicenseDetailedInfo + ", documentSubtype=" + this.documentSubtype + ", remarks=" + this.remarks + ", residencePermitType=" + this.residencePermitType + ", manufacturingYear=" + this.manufacturingYear + ", vehicleType=" + this.vehicleType + ", vehicleOwner=" + this.vehicleOwner + ", eligibilityCategory=" + this.eligibilityCategory + ", specificDocumentValidity=" + this.specificDocumentValidity + ", countryCode=" + this.countryCode + ", certificateNumber=" + this.certificateNumber + ", nationalInsuranceNumber=" + this.nationalInsuranceNumber + ", dependentsInfo=" + Arrays.toString(this.dependentsInfo) + ')';
    }
}
