package com.withpersona.sdk2.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtractedTexts.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/ExtractedTexts;", "Landroid/os/Parcelable;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExtractedTexts implements Parcelable {
    public static final Parcelable.Creator<ExtractedTexts> CREATOR = new Creator();
    public final Date dateOfBirth;
    public final Date expirationDate;

    /* JADX INFO: compiled from: ExtractedTexts.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtractedTexts> {
        @Override // android.os.Parcelable.Creator
        public final ExtractedTexts createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtractedTexts((Date) parcel.readSerializable(), (Date) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        public final ExtractedTexts[] newArray(int i2) {
            return new ExtractedTexts[i2];
        }
    }

    public ExtractedTexts(Date dateOfBirth, Date expirationDate) {
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        this.dateOfBirth = dateOfBirth;
        this.expirationDate = expirationDate;
    }

    public static ExtractedTexts copy$default(ExtractedTexts extractedTexts, Date dateOfBirth, Date expirationDate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dateOfBirth = extractedTexts.dateOfBirth;
        }
        if ((i2 & 2) != 0) {
            expirationDate = extractedTexts.expirationDate;
        }
        extractedTexts.getClass();
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        return new ExtractedTexts(dateOfBirth, expirationDate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtractedTexts)) {
            return false;
        }
        ExtractedTexts extractedTexts = (ExtractedTexts) obj;
        return Intrinsics.areEqual(this.dateOfBirth, extractedTexts.dateOfBirth) && Intrinsics.areEqual(this.expirationDate, extractedTexts.expirationDate);
    }

    public final int hashCode() {
        return this.expirationDate.hashCode() + (this.dateOfBirth.hashCode() * 31);
    }

    public final String toString() {
        return "ExtractedTexts(dateOfBirth=" + this.dateOfBirth + ", expirationDate=" + this.expirationDate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.dateOfBirth);
        dest.writeSerializable(this.expirationDate);
    }
}
