package com.withpersona.sdk2.inquiry.permissions;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFeatureState.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/permissions/DeviceFeatureState;", "Landroid/os/Parcelable;", "permissions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeviceFeatureState implements Parcelable {
    public static final Parcelable.Creator<DeviceFeatureState> CREATOR = new Creator();
    public final Feature feature;
    public final FeatureRequestResult result;

    /* JADX INFO: compiled from: DeviceFeatureState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DeviceFeatureState> {
        @Override // android.os.Parcelable.Creator
        public final DeviceFeatureState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DeviceFeatureState(Feature.valueOf(parcel.readString()), FeatureRequestResult.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final DeviceFeatureState[] newArray(int i2) {
            return new DeviceFeatureState[i2];
        }
    }

    public DeviceFeatureState(Feature feature, FeatureRequestResult result) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(result, "result");
        this.feature = feature;
        this.result = result;
    }

    public static DeviceFeatureState copy$default(DeviceFeatureState deviceFeatureState, Feature feature, FeatureRequestResult result, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            feature = deviceFeatureState.feature;
        }
        if ((i2 & 2) != 0) {
            result = deviceFeatureState.result;
        }
        deviceFeatureState.getClass();
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(result, "result");
        return new DeviceFeatureState(feature, result);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFeatureState)) {
            return false;
        }
        DeviceFeatureState deviceFeatureState = (DeviceFeatureState) obj;
        return this.feature == deviceFeatureState.feature && this.result == deviceFeatureState.result;
    }

    public final int hashCode() {
        return this.result.hashCode() + (this.feature.hashCode() * 31);
    }

    public final String toString() {
        return "DeviceFeatureState(feature=" + this.feature + ", result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.feature.name());
        dest.writeString(this.result.name());
    }
}
