package com.amazon.location.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Distance.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007¨\u0006\u001f"}, d2 = {"Lcom/amazon/location/model/Distance;", "Landroid/os/Parcelable;", "distanceInMeters", "", "<init>", "(D)V", "getDistanceInMeters", "()D", "distanceInMiles", "getDistanceInMiles", "distanceInFeet", "getDistanceInFeet", "distanceInKilometers", "getDistanceInKilometers", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Distance implements Parcelable {
    private final double distanceInMeters;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<Distance> CREATOR = new Creator();
    private static final Distance zero = new Distance(0.0d);

    /* JADX INFO: compiled from: Distance.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/location/model/Distance$Companion;", "", "<init>", "()V", "zero", "Lcom/amazon/location/model/Distance;", "getZero", "()Lcom/amazon/location/model/Distance;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Distance getZero() {
            return Distance.zero;
        }
    }

    /* JADX INFO: compiled from: Distance.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Distance> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Distance createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Distance(parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Distance[] newArray(int i2) {
            return new Distance[i2];
        }
    }

    public Distance(double d2) {
        this.distanceInMeters = d2;
    }

    public static /* synthetic */ Distance copy$default(Distance distance, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = distance.distanceInMeters;
        }
        return distance.copy(d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getDistanceInMeters() {
        return this.distanceInMeters;
    }

    public final Distance copy(double distanceInMeters) {
        return new Distance(distanceInMeters);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Distance) && Double.compare(this.distanceInMeters, ((Distance) other).distanceInMeters) == 0;
    }

    public final double getDistanceInFeet() {
        return this.distanceInMeters * 3.28084d;
    }

    public final double getDistanceInKilometers() {
        return this.distanceInMeters * 0.001d;
    }

    public final double getDistanceInMeters() {
        return this.distanceInMeters;
    }

    public final double getDistanceInMiles() {
        return this.distanceInMeters * 6.21371E-4d;
    }

    public int hashCode() {
        return Double.hashCode(this.distanceInMeters);
    }

    public String toString() {
        return "Distance(distanceInMeters=" + this.distanceInMeters + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.distanceInMeters);
    }
}
