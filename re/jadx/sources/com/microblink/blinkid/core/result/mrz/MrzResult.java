package com.microblink.blinkid.core.result.mrz;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.microblink.blinkid.core.a;
import com.microblink.blinkid.core.b;
import com.microblink.blinkid.core.result.DateResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class MrzResult {
    public static final Companion Companion = new Companion(0);
    public final DateResult<String> dateOfBirth;
    public final DateResult<String> dateOfExpiry;
    public final String documentCode;
    public final String documentNumber;
    public final DocumentType documentType;
    public final String gender;
    public final String issuer;
    public final String issuerName;
    public final String nationality;
    public final String nationalityName;
    public final String opt1;
    public final String opt2;
    public final String primaryID;
    public final String rawMRZString;
    public final String sanitizedDocumentCode;
    public final String sanitizedDocumentNumber;
    public final String sanitizedIssuer;
    public final String sanitizedNationality;
    public final String sanitizedOpt1;
    public final String sanitizedOpt2;
    public final String secondaryID;
    public final boolean verified;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\n\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000b\u0010\bJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\bJ\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\r\u0010\bJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000e\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000f\u0010\bJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0010\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0011\u0010\bJ\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0012\u0010\bJ\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0013\u0010\bJ\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0019\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001d\u0010\bJ\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001e\u0010\bJ\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u001f\u0010\bJ\u0018\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b \u0010\bJ\u0018\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b!\u0010\bJ\u0018\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\"\u0010\b¨\u0006#"}, d2 = {"Lcom/microblink/blinkid/core/result/mrz/MrzResult$Companion;", "", "<init>", "()V", "", "nativePointer", "", "nativeGetRawMrzString", "(J)Ljava/lang/String;", "nativeGetDocumentCode", "nativeGetIssuer", "nativeGetDocumentNumber", "nativeGetOpt1", "nativeGetOpt2", "nativeGetGender", "nativeGetNationality", "nativeGetPrimaryID", "nativeGetSecondaryID", "nativeGetIssuerName", "nativeGetNationalityName", "", "nativeGetVerified", "(J)Z", "nativeGetDateOfBirth", "(J)J", "nativeGetDateOfExpiry", "", "nativeGetDocumentType", "(J)I", "nativeGetSanitizedOpt1", "nativeGetSanitizedOpt2", "nativeGetSanitizedNationality", "nativeGetSanitizedIssuer", "nativeGetSanitizedDocumentCode", "nativeGetSanitizedDocumentNumber", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native long nativeGetDateOfBirth(long nativePointer);

        private final native long nativeGetDateOfExpiry(long nativePointer);

        private final native String nativeGetDocumentCode(long nativePointer);

        private final native String nativeGetDocumentNumber(long nativePointer);

        private final native int nativeGetDocumentType(long nativePointer);

        private final native String nativeGetGender(long nativePointer);

        private final native String nativeGetIssuer(long nativePointer);

        private final native String nativeGetIssuerName(long nativePointer);

        private final native String nativeGetNationality(long nativePointer);

        private final native String nativeGetNationalityName(long nativePointer);

        private final native String nativeGetOpt1(long nativePointer);

        private final native String nativeGetOpt2(long nativePointer);

        private final native String nativeGetPrimaryID(long nativePointer);

        private final native String nativeGetRawMrzString(long nativePointer);

        private final native String nativeGetSanitizedDocumentCode(long nativePointer);

        private final native String nativeGetSanitizedDocumentNumber(long nativePointer);

        private final native String nativeGetSanitizedIssuer(long nativePointer);

        private final native String nativeGetSanitizedNationality(long nativePointer);

        private final native String nativeGetSanitizedOpt1(long nativePointer);

        private final native String nativeGetSanitizedOpt2(long nativePointer);

        private final native String nativeGetSecondaryID(long nativePointer);

        private final native boolean nativeGetVerified(long nativePointer);

        public final MrzResult fromMrzResultPointer$blinkid_core_distribute(long j2) {
            String strNativeGetRawMrzString = nativeGetRawMrzString(j2);
            String strNativeGetDocumentCode = nativeGetDocumentCode(j2);
            String strNativeGetIssuer = nativeGetIssuer(j2);
            String strNativeGetDocumentNumber = nativeGetDocumentNumber(j2);
            String strNativeGetOpt1 = nativeGetOpt1(j2);
            String strNativeGetOpt2 = nativeGetOpt2(j2);
            String strNativeGetGender = nativeGetGender(j2);
            String strNativeGetNationality = nativeGetNationality(j2);
            String strNativeGetPrimaryID = nativeGetPrimaryID(j2);
            String strNativeGetSecondaryID = nativeGetSecondaryID(j2);
            String strNativeGetIssuerName = nativeGetIssuerName(j2);
            String strNativeGetNationalityName = nativeGetNationalityName(j2);
            boolean zNativeGetVerified = nativeGetVerified(j2);
            DateResult.Companion companion = DateResult.Companion;
            return new MrzResult(strNativeGetRawMrzString, strNativeGetDocumentCode, strNativeGetIssuer, strNativeGetDocumentNumber, strNativeGetOpt1, strNativeGetOpt2, strNativeGetGender, strNativeGetNationality, strNativeGetPrimaryID, strNativeGetSecondaryID, strNativeGetIssuerName, strNativeGetNationalityName, zNativeGetVerified, companion.fromSimpleStringDateResultPointer$blinkid_core_distribute(nativeGetDateOfBirth(j2)), companion.fromSimpleStringDateResultPointer$blinkid_core_distribute(nativeGetDateOfExpiry(j2)), DocumentType.getEntries().get(nativeGetDocumentType(j2)), nativeGetSanitizedOpt1(j2), nativeGetSanitizedOpt2(j2), nativeGetSanitizedNationality(j2), nativeGetSanitizedIssuer(j2), nativeGetSanitizedDocumentCode(j2), nativeGetSanitizedDocumentNumber(j2));
        }
    }

    public MrzResult(String rawMRZString, String documentCode, String issuer, String documentNumber, String opt1, String opt2, String gender, String nationality, String primaryID, String secondaryID, String issuerName, String nationalityName, boolean z2, DateResult<String> dateOfBirth, DateResult<String> dateOfExpiry, DocumentType documentType, String sanitizedOpt1, String sanitizedOpt2, String sanitizedNationality, String sanitizedIssuer, String sanitizedDocumentCode, String sanitizedDocumentNumber) {
        Intrinsics.checkNotNullParameter(rawMRZString, "rawMRZString");
        Intrinsics.checkNotNullParameter(documentCode, "documentCode");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(documentNumber, "documentNumber");
        Intrinsics.checkNotNullParameter(opt1, "opt1");
        Intrinsics.checkNotNullParameter(opt2, "opt2");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(nationality, "nationality");
        Intrinsics.checkNotNullParameter(primaryID, "primaryID");
        Intrinsics.checkNotNullParameter(secondaryID, "secondaryID");
        Intrinsics.checkNotNullParameter(issuerName, "issuerName");
        Intrinsics.checkNotNullParameter(nationalityName, "nationalityName");
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        Intrinsics.checkNotNullParameter(dateOfExpiry, "dateOfExpiry");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(sanitizedOpt1, "sanitizedOpt1");
        Intrinsics.checkNotNullParameter(sanitizedOpt2, "sanitizedOpt2");
        Intrinsics.checkNotNullParameter(sanitizedNationality, "sanitizedNationality");
        Intrinsics.checkNotNullParameter(sanitizedIssuer, "sanitizedIssuer");
        Intrinsics.checkNotNullParameter(sanitizedDocumentCode, "sanitizedDocumentCode");
        Intrinsics.checkNotNullParameter(sanitizedDocumentNumber, "sanitizedDocumentNumber");
        this.rawMRZString = rawMRZString;
        this.documentCode = documentCode;
        this.issuer = issuer;
        this.documentNumber = documentNumber;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.gender = gender;
        this.nationality = nationality;
        this.primaryID = primaryID;
        this.secondaryID = secondaryID;
        this.issuerName = issuerName;
        this.nationalityName = nationalityName;
        this.verified = z2;
        this.dateOfBirth = dateOfBirth;
        this.dateOfExpiry = dateOfExpiry;
        this.documentType = documentType;
        this.sanitizedOpt1 = sanitizedOpt1;
        this.sanitizedOpt2 = sanitizedOpt2;
        this.sanitizedNationality = sanitizedNationality;
        this.sanitizedIssuer = sanitizedIssuer;
        this.sanitizedDocumentCode = sanitizedDocumentCode;
        this.sanitizedDocumentNumber = sanitizedDocumentNumber;
    }

    public static MrzResult copy$default(MrzResult mrzResult, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z2, DateResult dateResult, DateResult dateResult2, DocumentType documentType, String str13, String str14, String str15, String str16, String str17, String str18, int i2, Object obj) {
        String rawMRZString = (i2 & 1) != 0 ? mrzResult.rawMRZString : str;
        String documentCode = (i2 & 2) != 0 ? mrzResult.documentCode : str2;
        String issuer = (i2 & 4) != 0 ? mrzResult.issuer : str3;
        String documentNumber = (i2 & 8) != 0 ? mrzResult.documentNumber : str4;
        String opt1 = (i2 & 16) != 0 ? mrzResult.opt1 : str5;
        String opt2 = (i2 & 32) != 0 ? mrzResult.opt2 : str6;
        String gender = (i2 & 64) != 0 ? mrzResult.gender : str7;
        String nationality = (i2 & 128) != 0 ? mrzResult.nationality : str8;
        String primaryID = (i2 & 256) != 0 ? mrzResult.primaryID : str9;
        String secondaryID = (i2 & 512) != 0 ? mrzResult.secondaryID : str10;
        String issuerName = (i2 & 1024) != 0 ? mrzResult.issuerName : str11;
        String nationalityName = (i2 & 2048) != 0 ? mrzResult.nationalityName : str12;
        boolean z3 = (i2 & 4096) != 0 ? mrzResult.verified : z2;
        DateResult dateOfBirth = (i2 & 8192) != 0 ? mrzResult.dateOfBirth : dateResult;
        boolean z4 = z3;
        DateResult dateOfExpiry = (i2 & 16384) != 0 ? mrzResult.dateOfExpiry : dateResult2;
        DocumentType documentType2 = (i2 & 32768) != 0 ? mrzResult.documentType : documentType;
        String sanitizedOpt1 = (i2 & 65536) != 0 ? mrzResult.sanitizedOpt1 : str13;
        String sanitizedOpt2 = (i2 & 131072) != 0 ? mrzResult.sanitizedOpt2 : str14;
        String sanitizedNationality = (i2 & 262144) != 0 ? mrzResult.sanitizedNationality : str15;
        String sanitizedIssuer = (i2 & 524288) != 0 ? mrzResult.sanitizedIssuer : str16;
        String sanitizedDocumentCode = (i2 & 1048576) != 0 ? mrzResult.sanitizedDocumentCode : str17;
        String sanitizedDocumentNumber = (i2 & 2097152) != 0 ? mrzResult.sanitizedDocumentNumber : str18;
        mrzResult.getClass();
        Intrinsics.checkNotNullParameter(rawMRZString, "rawMRZString");
        Intrinsics.checkNotNullParameter(documentCode, "documentCode");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(documentNumber, "documentNumber");
        Intrinsics.checkNotNullParameter(opt1, "opt1");
        Intrinsics.checkNotNullParameter(opt2, "opt2");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(nationality, "nationality");
        Intrinsics.checkNotNullParameter(primaryID, "primaryID");
        Intrinsics.checkNotNullParameter(secondaryID, "secondaryID");
        Intrinsics.checkNotNullParameter(issuerName, "issuerName");
        Intrinsics.checkNotNullParameter(nationalityName, "nationalityName");
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        Intrinsics.checkNotNullParameter(dateOfExpiry, "dateOfExpiry");
        Intrinsics.checkNotNullParameter(documentType2, "documentType");
        Intrinsics.checkNotNullParameter(sanitizedOpt1, "sanitizedOpt1");
        Intrinsics.checkNotNullParameter(sanitizedOpt2, "sanitizedOpt2");
        Intrinsics.checkNotNullParameter(sanitizedNationality, "sanitizedNationality");
        Intrinsics.checkNotNullParameter(sanitizedIssuer, "sanitizedIssuer");
        Intrinsics.checkNotNullParameter(sanitizedDocumentCode, "sanitizedDocumentCode");
        Intrinsics.checkNotNullParameter(sanitizedDocumentNumber, "sanitizedDocumentNumber");
        return new MrzResult(rawMRZString, documentCode, issuer, documentNumber, opt1, opt2, gender, nationality, primaryID, secondaryID, issuerName, nationalityName, z4, dateOfBirth, dateOfExpiry, documentType2, sanitizedOpt1, sanitizedOpt2, sanitizedNationality, sanitizedIssuer, sanitizedDocumentCode, sanitizedDocumentNumber);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MrzResult)) {
            return false;
        }
        MrzResult mrzResult = (MrzResult) obj;
        return Intrinsics.areEqual(this.rawMRZString, mrzResult.rawMRZString) && Intrinsics.areEqual(this.documentCode, mrzResult.documentCode) && Intrinsics.areEqual(this.issuer, mrzResult.issuer) && Intrinsics.areEqual(this.documentNumber, mrzResult.documentNumber) && Intrinsics.areEqual(this.opt1, mrzResult.opt1) && Intrinsics.areEqual(this.opt2, mrzResult.opt2) && Intrinsics.areEqual(this.gender, mrzResult.gender) && Intrinsics.areEqual(this.nationality, mrzResult.nationality) && Intrinsics.areEqual(this.primaryID, mrzResult.primaryID) && Intrinsics.areEqual(this.secondaryID, mrzResult.secondaryID) && Intrinsics.areEqual(this.issuerName, mrzResult.issuerName) && Intrinsics.areEqual(this.nationalityName, mrzResult.nationalityName) && this.verified == mrzResult.verified && Intrinsics.areEqual(this.dateOfBirth, mrzResult.dateOfBirth) && Intrinsics.areEqual(this.dateOfExpiry, mrzResult.dateOfExpiry) && this.documentType == mrzResult.documentType && Intrinsics.areEqual(this.sanitizedOpt1, mrzResult.sanitizedOpt1) && Intrinsics.areEqual(this.sanitizedOpt2, mrzResult.sanitizedOpt2) && Intrinsics.areEqual(this.sanitizedNationality, mrzResult.sanitizedNationality) && Intrinsics.areEqual(this.sanitizedIssuer, mrzResult.sanitizedIssuer) && Intrinsics.areEqual(this.sanitizedDocumentCode, mrzResult.sanitizedDocumentCode) && Intrinsics.areEqual(this.sanitizedDocumentNumber, mrzResult.sanitizedDocumentNumber);
    }

    public final int hashCode() {
        return this.sanitizedDocumentNumber.hashCode() + a.a(this.sanitizedDocumentCode, a.a(this.sanitizedIssuer, a.a(this.sanitizedNationality, a.a(this.sanitizedOpt2, a.a(this.sanitizedOpt1, (this.documentType.hashCode() + ((this.dateOfExpiry.hashCode() + ((this.dateOfBirth.hashCode() + b.a(this.verified, a.a(this.nationalityName, a.a(this.issuerName, a.a(this.secondaryID, a.a(this.primaryID, a.a(this.nationality, a.a(this.gender, a.a(this.opt2, a.a(this.opt1, a.a(this.documentNumber, a.a(this.issuer, a.a(this.documentCode, this.rawMRZString.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MrzResult(rawMRZString=");
        sb.append(this.rawMRZString);
        sb.append(", documentCode=");
        sb.append(this.documentCode);
        sb.append(", issuer=");
        sb.append(this.issuer);
        sb.append(", documentNumber=");
        sb.append(this.documentNumber);
        sb.append(", opt1=");
        sb.append(this.opt1);
        sb.append(", opt2=");
        sb.append(this.opt2);
        sb.append(", gender=");
        sb.append(this.gender);
        sb.append(", nationality=");
        sb.append(this.nationality);
        sb.append(", primaryID=");
        sb.append(this.primaryID);
        sb.append(", secondaryID=");
        sb.append(this.secondaryID);
        sb.append(", issuerName=");
        sb.append(this.issuerName);
        sb.append(", nationalityName=");
        sb.append(this.nationalityName);
        sb.append(", verified=");
        sb.append(this.verified);
        sb.append(", dateOfBirth=");
        sb.append(this.dateOfBirth);
        sb.append(", dateOfExpiry=");
        sb.append(this.dateOfExpiry);
        sb.append(", documentType=");
        sb.append(this.documentType);
        sb.append(", sanitizedOpt1=");
        sb.append(this.sanitizedOpt1);
        sb.append(", sanitizedOpt2=");
        sb.append(this.sanitizedOpt2);
        sb.append(", sanitizedNationality=");
        sb.append(this.sanitizedNationality);
        sb.append(", sanitizedIssuer=");
        sb.append(this.sanitizedIssuer);
        sb.append(", sanitizedDocumentCode=");
        sb.append(this.sanitizedDocumentCode);
        sb.append(", sanitizedDocumentNumber=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.sanitizedDocumentNumber, sb);
    }
}
