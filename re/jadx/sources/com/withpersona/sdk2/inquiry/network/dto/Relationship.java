package com.withpersona.sdk2.inquiry.network.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquirySessionData.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/Relationship;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Relationship implements Parcelable {
    public static final Parcelable.Creator<Relationship> CREATOR = new Creator();
    public final RelationshipData data;

    /* JADX INFO: compiled from: InquirySessionData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Relationship> {
        @Override // android.os.Parcelable.Creator
        public final Relationship createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Relationship(parcel.readInt() == 0 ? null : RelationshipData.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Relationship[] newArray(int i2) {
            return new Relationship[i2];
        }
    }

    public Relationship(RelationshipData relationshipData) {
        this.data = relationshipData;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        RelationshipData relationshipData = this.data;
        if (relationshipData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            relationshipData.writeToParcel(dest, i2);
        }
    }
}
