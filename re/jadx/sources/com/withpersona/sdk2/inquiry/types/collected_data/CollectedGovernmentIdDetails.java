package com.withpersona.sdk2.inquiry.types.collected_data;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepData.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/CollectedGovernmentIdDetails;", "Landroid/os/Parcelable;", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CollectedGovernmentIdDetails implements Parcelable {
    public static final Parcelable.Creator<CollectedGovernmentIdDetails> CREATOR = new Creator();
    public final Date dateOfBirth;
    public final Date expirationDate;

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CollectedGovernmentIdDetails> {
        @Override // android.os.Parcelable.Creator
        public final CollectedGovernmentIdDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CollectedGovernmentIdDetails((Date) parcel.readSerializable(), (Date) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        public final CollectedGovernmentIdDetails[] newArray(int i2) {
            return new CollectedGovernmentIdDetails[i2];
        }
    }

    public CollectedGovernmentIdDetails(Date date, Date date2) {
        this.dateOfBirth = date;
        this.expirationDate = date2;
    }

    public static CollectedGovernmentIdDetails copy$default(CollectedGovernmentIdDetails collectedGovernmentIdDetails, Date date, Date date2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = collectedGovernmentIdDetails.dateOfBirth;
        }
        if ((i2 & 2) != 0) {
            date2 = collectedGovernmentIdDetails.expirationDate;
        }
        collectedGovernmentIdDetails.getClass();
        return new CollectedGovernmentIdDetails(date, date2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectedGovernmentIdDetails)) {
            return false;
        }
        CollectedGovernmentIdDetails collectedGovernmentIdDetails = (CollectedGovernmentIdDetails) obj;
        return Intrinsics.areEqual(this.dateOfBirth, collectedGovernmentIdDetails.dateOfBirth) && Intrinsics.areEqual(this.expirationDate, collectedGovernmentIdDetails.expirationDate);
    }

    public final int hashCode() {
        Date date = this.dateOfBirth;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        Date date2 = this.expirationDate;
        return iHashCode + (date2 != null ? date2.hashCode() : 0);
    }

    public final String toString() {
        return "CollectedGovernmentIdDetails(dateOfBirth=" + this.dateOfBirth + ", expirationDate=" + this.expirationDate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.dateOfBirth);
        dest.writeSerializable(this.expirationDate);
    }
}
