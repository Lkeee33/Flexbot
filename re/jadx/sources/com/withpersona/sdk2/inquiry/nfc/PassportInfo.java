package com.withpersona.sdk2.inquiry.nfc;

import a.c$$ExternalSyntheticOutline0;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PassportNfcReaderOutput.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/nfc/PassportInfo;", "Landroid/os/Parcelable;", "nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PassportInfo implements Parcelable {
    public static final Parcelable.Creator<PassportInfo> CREATOR = new Creator();
    public final Date dob;
    public final Date exp;
    public final String firstName;
    public final String gender;
    public final Uri imagePreview;
    public final String issuingAuthority;
    public final String lastName;
    public final String nationality;
    public final String passportNumber;
    public final String residenceAddress;

    /* JADX INFO: compiled from: PassportNfcReaderOutput.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PassportInfo> {
        @Override // android.os.Parcelable.Creator
        public final PassportInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PassportInfo(parcel.readString(), (Date) parcel.readSerializable(), (Date) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (Uri) parcel.readParcelable(PassportInfo.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final PassportInfo[] newArray(int i2) {
            return new PassportInfo[i2];
        }
    }

    public PassportInfo(String passportNumber, Date date, Date date2, String firstName, String lastName, String str, String issuingAuthority, String nationality, String str2, Uri imagePreview) {
        Intrinsics.checkNotNullParameter(passportNumber, "passportNumber");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(issuingAuthority, "issuingAuthority");
        Intrinsics.checkNotNullParameter(nationality, "nationality");
        Intrinsics.checkNotNullParameter(imagePreview, "imagePreview");
        this.passportNumber = passportNumber;
        this.dob = date;
        this.exp = date2;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = str;
        this.issuingAuthority = issuingAuthority;
        this.nationality = nationality;
        this.residenceAddress = str2;
        this.imagePreview = imagePreview;
    }

    public static PassportInfo copy$default(PassportInfo passportInfo, String passportNumber, Date date, Date date2, String firstName, String lastName, String str, String issuingAuthority, String nationality, String str2, Uri uri, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            passportNumber = passportInfo.passportNumber;
        }
        if ((i2 & 2) != 0) {
            date = passportInfo.dob;
        }
        if ((i2 & 4) != 0) {
            date2 = passportInfo.exp;
        }
        if ((i2 & 8) != 0) {
            firstName = passportInfo.firstName;
        }
        if ((i2 & 16) != 0) {
            lastName = passportInfo.lastName;
        }
        if ((i2 & 32) != 0) {
            str = passportInfo.gender;
        }
        if ((i2 & 64) != 0) {
            issuingAuthority = passportInfo.issuingAuthority;
        }
        if ((i2 & 128) != 0) {
            nationality = passportInfo.nationality;
        }
        if ((i2 & 256) != 0) {
            str2 = passportInfo.residenceAddress;
        }
        if ((i2 & 512) != 0) {
            uri = passportInfo.imagePreview;
        }
        Uri imagePreview = uri;
        passportInfo.getClass();
        Intrinsics.checkNotNullParameter(passportNumber, "passportNumber");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(issuingAuthority, "issuingAuthority");
        Intrinsics.checkNotNullParameter(nationality, "nationality");
        Intrinsics.checkNotNullParameter(imagePreview, "imagePreview");
        String str3 = nationality;
        String str4 = str;
        String str5 = str2;
        String str6 = issuingAuthority;
        String str7 = lastName;
        Date date3 = date2;
        return new PassportInfo(passportNumber, date, date3, firstName, str7, str4, str6, str3, str5, imagePreview);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PassportInfo)) {
            return false;
        }
        PassportInfo passportInfo = (PassportInfo) obj;
        return Intrinsics.areEqual(this.passportNumber, passportInfo.passportNumber) && Intrinsics.areEqual(this.dob, passportInfo.dob) && Intrinsics.areEqual(this.exp, passportInfo.exp) && Intrinsics.areEqual(this.firstName, passportInfo.firstName) && Intrinsics.areEqual(this.lastName, passportInfo.lastName) && Intrinsics.areEqual(this.gender, passportInfo.gender) && Intrinsics.areEqual(this.issuingAuthority, passportInfo.issuingAuthority) && Intrinsics.areEqual(this.nationality, passportInfo.nationality) && Intrinsics.areEqual(this.residenceAddress, passportInfo.residenceAddress) && Intrinsics.areEqual(this.imagePreview, passportInfo.imagePreview);
    }

    public final int hashCode() {
        int iHashCode = this.passportNumber.hashCode() * 31;
        Date date = this.dob;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.exp;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31, 31, this.firstName), 31, this.lastName);
        String str = this.gender;
        int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.issuingAuthority), 31, this.nationality);
        String str2 = this.residenceAddress;
        return this.imagePreview.hashCode() + ((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PassportInfo(passportNumber=");
        sb.append(this.passportNumber);
        sb.append(", dob=");
        sb.append(this.dob);
        sb.append(", exp=");
        sb.append(this.exp);
        sb.append(", firstName=");
        sb.append(this.firstName);
        sb.append(", lastName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.lastName, ", gender=", this.gender, ", issuingAuthority=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.issuingAuthority, ", nationality=", this.nationality, ", residenceAddress=");
        sb.append(this.residenceAddress);
        sb.append(", imagePreview=");
        sb.append(this.imagePreview);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.passportNumber);
        dest.writeSerializable(this.dob);
        dest.writeSerializable(this.exp);
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.gender);
        dest.writeString(this.issuingAuthority);
        dest.writeString(this.nationality);
        dest.writeString(this.residenceAddress);
        dest.writeParcelable(this.imagePreview, i2);
    }
}
