package com.scandit.datacapture.id.data;

import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.internal.module.DateExtensionsKt;
import com.scandit.datacapture.id.internal.module.data.NativeMrzResult;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MrzResult.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class MrzResult {
    public static final Companion Companion = new Companion(0);
    public final NativeMrzResult nativeImpl;

    /* JADX INFO: compiled from: MrzResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/data/MrzResult$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MrzResult(NativeMrzResult nativeMrzResult) {
        this.nativeImpl = nativeMrzResult;
    }

    @Deprecated
    public static /* synthetic */ void getOptional$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getOptional1$annotations() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MrzResult)) {
            return false;
        }
        NativeMrzResult nativeMrzResult = this.nativeImpl;
        String documentCode = nativeMrzResult.getDocumentCode();
        Intrinsics.checkNotNullExpressionValue(documentCode, "getDocumentCode(...)");
        NativeMrzResult nativeMrzResult2 = ((MrzResult) obj).nativeImpl;
        String documentCode2 = nativeMrzResult2.getDocumentCode();
        Intrinsics.checkNotNullExpressionValue(documentCode2, "getDocumentCode(...)");
        if (!Intrinsics.areEqual(documentCode, documentCode2) || nativeMrzResult.getNamesAreTruncated() != nativeMrzResult2.getNamesAreTruncated() || !Intrinsics.areEqual(nativeMrzResult.getOptional(), nativeMrzResult2.getOptional()) || !Intrinsics.areEqual(nativeMrzResult.getOptional1(), nativeMrzResult2.getOptional1()) || !Intrinsics.areEqual(nativeMrzResult.getOptionalDataInLine1(), nativeMrzResult2.getOptionalDataInLine1()) || !Intrinsics.areEqual(nativeMrzResult.getOptionalDataInLine2(), nativeMrzResult2.getOptionalDataInLine2())) {
            return false;
        }
        String capturedMrz = nativeMrzResult.getCapturedMrz();
        Intrinsics.checkNotNullExpressionValue(capturedMrz, "getCapturedMrz(...)");
        String capturedMrz2 = nativeMrzResult2.getCapturedMrz();
        Intrinsics.checkNotNullExpressionValue(capturedMrz2, "getCapturedMrz(...)");
        if (!Intrinsics.areEqual(capturedMrz, capturedMrz2) || !Intrinsics.areEqual(nativeMrzResult.getPassportIssuerIso(), nativeMrzResult2.getPassportIssuerIso()) || !Intrinsics.areEqual(nativeMrzResult.getPassportNumber(), nativeMrzResult2.getPassportNumber())) {
            return false;
        }
        NativeDate passportDateOfExpiry = nativeMrzResult.getPassportDateOfExpiry();
        DateResult dateResult = passportDateOfExpiry != null ? DateExtensionsKt.toDateResult(passportDateOfExpiry) : null;
        NativeDate passportDateOfExpiry2 = nativeMrzResult2.getPassportDateOfExpiry();
        if (!Intrinsics.areEqual(dateResult, passportDateOfExpiry2 != null ? DateExtensionsKt.toDateResult(passportDateOfExpiry2) : null) || !Intrinsics.areEqual(nativeMrzResult.getPersonalIdNumber(), nativeMrzResult2.getPersonalIdNumber()) || !Intrinsics.areEqual(nativeMrzResult.getRenewalTimes(), nativeMrzResult2.getRenewalTimes()) || !Intrinsics.areEqual(nativeMrzResult.getFullNameSimplifiedChinese(), nativeMrzResult2.getFullNameSimplifiedChinese()) || !Intrinsics.areEqual(nativeMrzResult.getOmittedCharacterCountInGbkName(), nativeMrzResult2.getOmittedCharacterCountInGbkName()) || !Intrinsics.areEqual(nativeMrzResult.getOmittedNameCount(), nativeMrzResult2.getOmittedNameCount()) || !Intrinsics.areEqual(nativeMrzResult.getIssuingAuthorityCode(), nativeMrzResult2.getIssuingAuthorityCode()) || !Intrinsics.areEqual(nativeMrzResult.getFirstName(), nativeMrzResult2.getFirstName()) || !Intrinsics.areEqual(nativeMrzResult.getLastName(), nativeMrzResult2.getLastName())) {
            return false;
        }
        String fullName = nativeMrzResult.getFullName();
        Intrinsics.checkNotNullExpressionValue(fullName, "getFullName(...)");
        String fullName2 = nativeMrzResult2.getFullName();
        Intrinsics.checkNotNullExpressionValue(fullName2, "getFullName(...)");
        if (!Intrinsics.areEqual(fullName, fullName2) || !Intrinsics.areEqual(nativeMrzResult.getSex(), nativeMrzResult2.getSex())) {
            return false;
        }
        NativeDate dateOfBirth = nativeMrzResult.getDateOfBirth();
        DateResult dateResult2 = dateOfBirth != null ? DateExtensionsKt.toDateResult(dateOfBirth) : null;
        NativeDate dateOfBirth2 = nativeMrzResult2.getDateOfBirth();
        if (!Intrinsics.areEqual(dateResult2, dateOfBirth2 != null ? DateExtensionsKt.toDateResult(dateOfBirth2) : null) || !Intrinsics.areEqual(nativeMrzResult.getNationality(), nativeMrzResult2.getNationality()) || !Intrinsics.areEqual(nativeMrzResult.getAddress(), nativeMrzResult2.getAddress()) || !Intrinsics.areEqual(nativeMrzResult.getDocumentNumber(), nativeMrzResult2.getDocumentNumber())) {
            return false;
        }
        NativeDate dateOfExpiry = nativeMrzResult.getDateOfExpiry();
        DateResult dateResult3 = dateOfExpiry != null ? DateExtensionsKt.toDateResult(dateOfExpiry) : null;
        NativeDate dateOfExpiry2 = nativeMrzResult2.getDateOfExpiry();
        if (!Intrinsics.areEqual(dateResult3, dateOfExpiry2 != null ? DateExtensionsKt.toDateResult(dateOfExpiry2) : null)) {
            return false;
        }
        NativeDate dateOfIssue = nativeMrzResult.getDateOfIssue();
        DateResult dateResult4 = dateOfIssue != null ? DateExtensionsKt.toDateResult(dateOfIssue) : null;
        NativeDate dateOfIssue2 = nativeMrzResult2.getDateOfIssue();
        return Intrinsics.areEqual(dateResult4, dateOfIssue2 != null ? DateExtensionsKt.toDateResult(dateOfIssue2) : null);
    }

    public final int hashCode() {
        NativeMrzResult nativeMrzResult = this.nativeImpl;
        String documentCode = nativeMrzResult.getDocumentCode();
        Intrinsics.checkNotNullExpressionValue(documentCode, "getDocumentCode(...)");
        int iHashCode = (Boolean.hashCode(nativeMrzResult.getNamesAreTruncated()) + ((documentCode.hashCode() + ErrorCode.SYNC_EES) * 31)) * 31;
        String optional = nativeMrzResult.getOptional();
        int iHashCode2 = (iHashCode + (optional != null ? optional.hashCode() : 0)) * 31;
        String optional1 = nativeMrzResult.getOptional1();
        int iHashCode3 = (iHashCode2 + (optional1 != null ? optional1.hashCode() : 0)) * 31;
        String optionalDataInLine1 = nativeMrzResult.getOptionalDataInLine1();
        int iHashCode4 = (iHashCode3 + (optionalDataInLine1 != null ? optionalDataInLine1.hashCode() : 0)) * 31;
        String optionalDataInLine2 = nativeMrzResult.getOptionalDataInLine2();
        int iHashCode5 = (iHashCode4 + (optionalDataInLine2 != null ? optionalDataInLine2.hashCode() : 0)) * 31;
        String capturedMrz = nativeMrzResult.getCapturedMrz();
        Intrinsics.checkNotNullExpressionValue(capturedMrz, "getCapturedMrz(...)");
        int iHashCode6 = (capturedMrz.hashCode() + iHashCode5) * 31;
        String passportIssuerIso = nativeMrzResult.getPassportIssuerIso();
        int iHashCode7 = (iHashCode6 + (passportIssuerIso != null ? passportIssuerIso.hashCode() : 0)) * 31;
        String passportNumber = nativeMrzResult.getPassportNumber();
        int iHashCode8 = (iHashCode7 + (passportNumber != null ? passportNumber.hashCode() : 0)) * 31;
        NativeDate passportDateOfExpiry = nativeMrzResult.getPassportDateOfExpiry();
        DateResult dateResult = passportDateOfExpiry != null ? DateExtensionsKt.toDateResult(passportDateOfExpiry) : null;
        int iHashCode9 = (iHashCode8 + (dateResult != null ? dateResult.hashCode() : 0)) * 31;
        String personalIdNumber = nativeMrzResult.getPersonalIdNumber();
        int iHashCode10 = (iHashCode9 + (personalIdNumber != null ? personalIdNumber.hashCode() : 0)) * 31;
        Integer renewalTimes = nativeMrzResult.getRenewalTimes();
        int iHashCode11 = (iHashCode10 + (renewalTimes != null ? renewalTimes.hashCode() : 0)) * 31;
        String fullNameSimplifiedChinese = nativeMrzResult.getFullNameSimplifiedChinese();
        int iHashCode12 = (iHashCode11 + (fullNameSimplifiedChinese != null ? fullNameSimplifiedChinese.hashCode() : 0)) * 31;
        Integer omittedCharacterCountInGbkName = nativeMrzResult.getOmittedCharacterCountInGbkName();
        int iHashCode13 = (iHashCode12 + (omittedCharacterCountInGbkName != null ? omittedCharacterCountInGbkName.hashCode() : 0)) * 31;
        Integer omittedNameCount = nativeMrzResult.getOmittedNameCount();
        int iHashCode14 = (iHashCode13 + (omittedNameCount != null ? omittedNameCount.hashCode() : 0)) * 31;
        String issuingAuthorityCode = nativeMrzResult.getIssuingAuthorityCode();
        int iHashCode15 = (iHashCode14 + (issuingAuthorityCode != null ? issuingAuthorityCode.hashCode() : 0)) * 31;
        String firstName = nativeMrzResult.getFirstName();
        int iHashCode16 = (iHashCode15 + (firstName != null ? firstName.hashCode() : 0)) * 31;
        String lastName = nativeMrzResult.getLastName();
        int iHashCode17 = (iHashCode16 + (lastName != null ? lastName.hashCode() : 0)) * 31;
        String fullName = nativeMrzResult.getFullName();
        Intrinsics.checkNotNullExpressionValue(fullName, "getFullName(...)");
        int iHashCode18 = (fullName.hashCode() + iHashCode17) * 31;
        String sex = nativeMrzResult.getSex();
        int iHashCode19 = (iHashCode18 + (sex != null ? sex.hashCode() : 0)) * 31;
        NativeDate dateOfBirth = nativeMrzResult.getDateOfBirth();
        DateResult dateResult2 = dateOfBirth != null ? DateExtensionsKt.toDateResult(dateOfBirth) : null;
        int iHashCode20 = (iHashCode19 + (dateResult2 != null ? dateResult2.hashCode() : 0)) * 31;
        String nationality = nativeMrzResult.getNationality();
        int iHashCode21 = (iHashCode20 + (nationality != null ? nationality.hashCode() : 0)) * 31;
        String address = nativeMrzResult.getAddress();
        int iHashCode22 = (iHashCode21 + (address != null ? address.hashCode() : 0)) * 31;
        String documentNumber = nativeMrzResult.getDocumentNumber();
        int iHashCode23 = (iHashCode22 + (documentNumber != null ? documentNumber.hashCode() : 0)) * 31;
        NativeDate dateOfExpiry = nativeMrzResult.getDateOfExpiry();
        DateResult dateResult3 = dateOfExpiry != null ? DateExtensionsKt.toDateResult(dateOfExpiry) : null;
        int iHashCode24 = (iHashCode23 + (dateResult3 != null ? dateResult3.hashCode() : 0)) * 31;
        NativeDate dateOfIssue = nativeMrzResult.getDateOfIssue();
        DateResult dateResult4 = dateOfIssue != null ? DateExtensionsKt.toDateResult(dateOfIssue) : null;
        return iHashCode24 + (dateResult4 != null ? dateResult4.hashCode() : 0);
    }
}
