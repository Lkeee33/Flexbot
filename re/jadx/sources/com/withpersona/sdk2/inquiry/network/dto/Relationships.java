package com.withpersona.sdk2.inquiry.network.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquirySessionData.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/Relationships;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Relationships implements Parcelable {
    public static final Parcelable.Creator<Relationships> CREATOR = new Creator();
    public final Relationship device;
    public final Relationship inquiry;

    /* JADX INFO: compiled from: InquirySessionData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Relationships> {
        @Override // android.os.Parcelable.Creator
        public final Relationships createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Relationships(parcel.readInt() == 0 ? null : Relationship.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Relationship.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Relationships[] newArray(int i2) {
            return new Relationships[i2];
        }
    }

    public Relationships(Relationship relationship, Relationship relationship2) {
        this.device = relationship;
        this.inquiry = relationship2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Relationship relationship = this.device;
        if (relationship == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            relationship.writeToParcel(dest, i2);
        }
        Relationship relationship2 = this.inquiry;
        if (relationship2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            relationship2.writeToParcel(dest, i2);
        }
    }
}
