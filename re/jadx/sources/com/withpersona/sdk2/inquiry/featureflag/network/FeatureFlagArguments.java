package com.withpersona.sdk2.inquiry.featureflag.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlagArguments.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/featureflag/network/FeatureFlagArguments;", "Landroid/os/Parcelable;", "feature-flag_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FeatureFlagArguments implements Parcelable {
    public static final Parcelable.Creator<FeatureFlagArguments> CREATOR = new Creator();
    public final List<String> gates;

    /* JADX INFO: compiled from: FeatureFlagArguments.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FeatureFlagArguments> {
        @Override // android.os.Parcelable.Creator
        public final FeatureFlagArguments createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureFlagArguments(parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final FeatureFlagArguments[] newArray(int i2) {
            return new FeatureFlagArguments[i2];
        }
    }

    public FeatureFlagArguments(List<String> gates) {
        Intrinsics.checkNotNullParameter(gates, "gates");
        this.gates = gates;
    }

    public static FeatureFlagArguments copy$default(FeatureFlagArguments featureFlagArguments, List gates, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gates = featureFlagArguments.gates;
        }
        featureFlagArguments.getClass();
        Intrinsics.checkNotNullParameter(gates, "gates");
        return new FeatureFlagArguments(gates);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeatureFlagArguments) && Intrinsics.areEqual(this.gates, ((FeatureFlagArguments) obj).gates);
    }

    public final int hashCode() {
        return this.gates.hashCode();
    }

    public final String toString() {
        return j$a$$ExternalSyntheticOutline1.m("FeatureFlagArguments(gates=", CrashDetailKeys.CLOSED_PARENTHESIS, this.gates);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.gates);
    }
}
