package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/PackageInfo;", "Landroid/os/Parcelable;", "estimatedMaxWeight", "Lcom/amazon/flex/scheduling/data/offer/model/WeightMeasurement;", "estimatedMaxDimension", "Lcom/amazon/flex/scheduling/data/offer/model/DimensionMeasurement;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/WeightMeasurement;Lcom/amazon/flex/scheduling/data/offer/model/DimensionMeasurement;)V", "getEstimatedMaxWeight", "()Lcom/amazon/flex/scheduling/data/offer/model/WeightMeasurement;", "getEstimatedMaxDimension", "()Lcom/amazon/flex/scheduling/data/offer/model/DimensionMeasurement;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageInfo implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<PackageInfo> CREATOR = new Creator();
    private final DimensionMeasurement estimatedMaxDimension;
    private final WeightMeasurement estimatedMaxWeight;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PackageInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PackageInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PackageInfo(parcel.readInt() == 0 ? null : WeightMeasurement.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? DimensionMeasurement.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PackageInfo[] newArray(int i2) {
            return new PackageInfo[i2];
        }
    }

    public PackageInfo(WeightMeasurement weightMeasurement, DimensionMeasurement dimensionMeasurement) {
        this.estimatedMaxWeight = weightMeasurement;
        this.estimatedMaxDimension = dimensionMeasurement;
    }

    public static /* synthetic */ PackageInfo copy$default(PackageInfo packageInfo, WeightMeasurement weightMeasurement, DimensionMeasurement dimensionMeasurement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            weightMeasurement = packageInfo.estimatedMaxWeight;
        }
        if ((i2 & 2) != 0) {
            dimensionMeasurement = packageInfo.estimatedMaxDimension;
        }
        return packageInfo.copy(weightMeasurement, dimensionMeasurement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WeightMeasurement getEstimatedMaxWeight() {
        return this.estimatedMaxWeight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DimensionMeasurement getEstimatedMaxDimension() {
        return this.estimatedMaxDimension;
    }

    public final PackageInfo copy(WeightMeasurement estimatedMaxWeight, DimensionMeasurement estimatedMaxDimension) {
        return new PackageInfo(estimatedMaxWeight, estimatedMaxDimension);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageInfo)) {
            return false;
        }
        PackageInfo packageInfo = (PackageInfo) other;
        return Intrinsics.areEqual(this.estimatedMaxWeight, packageInfo.estimatedMaxWeight) && Intrinsics.areEqual(this.estimatedMaxDimension, packageInfo.estimatedMaxDimension);
    }

    public final DimensionMeasurement getEstimatedMaxDimension() {
        return this.estimatedMaxDimension;
    }

    public final WeightMeasurement getEstimatedMaxWeight() {
        return this.estimatedMaxWeight;
    }

    public int hashCode() {
        WeightMeasurement weightMeasurement = this.estimatedMaxWeight;
        int iHashCode = (weightMeasurement == null ? 0 : weightMeasurement.hashCode()) * 31;
        DimensionMeasurement dimensionMeasurement = this.estimatedMaxDimension;
        return iHashCode + (dimensionMeasurement != null ? dimensionMeasurement.hashCode() : 0);
    }

    public String toString() {
        return "PackageInfo(estimatedMaxWeight=" + this.estimatedMaxWeight + ", estimatedMaxDimension=" + this.estimatedMaxDimension + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        WeightMeasurement weightMeasurement = this.estimatedMaxWeight;
        if (weightMeasurement == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            weightMeasurement.writeToParcel(dest, flags);
        }
        DimensionMeasurement dimensionMeasurement = this.estimatedMaxDimension;
        if (dimensionMeasurement == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dimensionMeasurement.writeToParcel(dest, flags);
        }
    }
}
