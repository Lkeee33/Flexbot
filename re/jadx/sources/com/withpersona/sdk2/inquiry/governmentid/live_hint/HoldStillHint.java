package com.withpersona.sdk2.inquiry.governmentid.live_hint;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Hint.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/live_hint/HoldStillHint;", "Lcom/withpersona/sdk2/inquiry/governmentid/live_hint/Hint;", "<init>", "()V", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HoldStillHint implements Hint {
    public static final HoldStillHint INSTANCE = new HoldStillHint();
    public static final Parcelable.Creator<HoldStillHint> CREATOR = new Creator();

    /* JADX INFO: compiled from: Hint.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HoldStillHint> {
        @Override // android.os.Parcelable.Creator
        public final HoldStillHint createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return HoldStillHint.INSTANCE;
        }

        @Override // android.os.Parcelable.Creator
        public final HoldStillHint[] newArray(int i2) {
            return new HoldStillHint[i2];
        }
    }

    private HoldStillHint() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof HoldStillHint);
    }

    public final int hashCode() {
        return 1462785890;
    }

    public final String toString() {
        return "HoldStillHint";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
