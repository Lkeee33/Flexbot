package com.withpersona.sdk2.inquiry.governmentid.live_hint;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Hint.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/live_hint/LowLightHint;", "Lcom/withpersona/sdk2/inquiry/governmentid/live_hint/Hint;", "<init>", "()V", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LowLightHint implements Hint {
    public static final LowLightHint INSTANCE = new LowLightHint();
    public static final Parcelable.Creator<LowLightHint> CREATOR = new Creator();

    /* JADX INFO: compiled from: Hint.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LowLightHint> {
        @Override // android.os.Parcelable.Creator
        public final LowLightHint createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return LowLightHint.INSTANCE;
        }

        @Override // android.os.Parcelable.Creator
        public final LowLightHint[] newArray(int i2) {
            return new LowLightHint[i2];
        }
    }

    private LowLightHint() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof LowLightHint);
    }

    public final int hashCode() {
        return -18155401;
    }

    public final String toString() {
        return "LowLightHint";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
