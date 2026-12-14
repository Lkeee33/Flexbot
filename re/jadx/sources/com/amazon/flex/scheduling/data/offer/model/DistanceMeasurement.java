package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;", "Landroid/os/Parcelable;", "value", "", "unit", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceUnit;", "<init>", "(DLcom/amazon/flex/scheduling/data/offer/model/DistanceUnit;)V", "getValue", "()D", "getUnit", "()Lcom/amazon/flex/scheduling/data/offer/model/DistanceUnit;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DistanceMeasurement implements Parcelable {
    private final DistanceUnit unit;
    private final double value;
    public static final Parcelable.Creator<DistanceMeasurement> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DistanceMeasurement> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DistanceMeasurement createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DistanceMeasurement(parcel.readDouble(), (DistanceUnit) parcel.readParcelable(DistanceMeasurement.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DistanceMeasurement[] newArray(int i2) {
            return new DistanceMeasurement[i2];
        }
    }

    public DistanceMeasurement(double d2, DistanceUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.value = d2;
        this.unit = unit;
    }

    public static /* synthetic */ DistanceMeasurement copy$default(DistanceMeasurement distanceMeasurement, double d2, DistanceUnit distanceUnit, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = distanceMeasurement.value;
        }
        if ((i2 & 2) != 0) {
            distanceUnit = distanceMeasurement.unit;
        }
        return distanceMeasurement.copy(d2, distanceUnit);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DistanceUnit getUnit() {
        return this.unit;
    }

    public final DistanceMeasurement copy(double value, DistanceUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new DistanceMeasurement(value, unit);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DistanceMeasurement)) {
            return false;
        }
        DistanceMeasurement distanceMeasurement = (DistanceMeasurement) other;
        return Double.compare(this.value, distanceMeasurement.value) == 0 && Intrinsics.areEqual(this.unit, distanceMeasurement.unit);
    }

    public final DistanceUnit getUnit() {
        return this.unit;
    }

    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.unit.hashCode() + (Double.hashCode(this.value) * 31);
    }

    public String toString() {
        return "DistanceMeasurement(value=" + this.value + ", unit=" + this.unit + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.value);
        dest.writeParcelable(this.unit, flags);
    }
}
