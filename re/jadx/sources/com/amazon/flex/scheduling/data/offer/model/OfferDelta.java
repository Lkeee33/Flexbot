package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta;", "Landroid/os/Parcelable;", "<init>", "()V", "AddedDistance", "AddedDuration", "AddedStops", "Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta$AddedDistance;", "Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta$AddedDuration;", "Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta$AddedStops;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfferDelta implements Parcelable {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Offer.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta$AddedDistance;", "Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta;", "distance", "Ljava/math/BigDecimal;", "unit", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceUnit;", "<init>", "(Ljava/math/BigDecimal;Lcom/amazon/flex/scheduling/data/offer/model/DistanceUnit;)V", "getDistance", "()Ljava/math/BigDecimal;", "getUnit", "()Lcom/amazon/flex/scheduling/data/offer/model/DistanceUnit;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddedDistance extends OfferDelta {
        private final BigDecimal distance;
        private final DistanceUnit unit;
        public static final Parcelable.Creator<AddedDistance> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Offer.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AddedDistance> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddedDistance createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AddedDistance((BigDecimal) parcel.readSerializable(), (DistanceUnit) parcel.readParcelable(AddedDistance.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddedDistance[] newArray(int i2) {
                return new AddedDistance[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddedDistance(BigDecimal distance, DistanceUnit unit) {
            super(null);
            Intrinsics.checkNotNullParameter(distance, "distance");
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.distance = distance;
            this.unit = unit;
        }

        public static /* synthetic */ AddedDistance copy$default(AddedDistance addedDistance, BigDecimal bigDecimal, DistanceUnit distanceUnit, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bigDecimal = addedDistance.distance;
            }
            if ((i2 & 2) != 0) {
                distanceUnit = addedDistance.unit;
            }
            return addedDistance.copy(bigDecimal, distanceUnit);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BigDecimal getDistance() {
            return this.distance;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DistanceUnit getUnit() {
            return this.unit;
        }

        public final AddedDistance copy(BigDecimal distance, DistanceUnit unit) {
            Intrinsics.checkNotNullParameter(distance, "distance");
            Intrinsics.checkNotNullParameter(unit, "unit");
            return new AddedDistance(distance, unit);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddedDistance)) {
                return false;
            }
            AddedDistance addedDistance = (AddedDistance) other;
            return Intrinsics.areEqual(this.distance, addedDistance.distance) && Intrinsics.areEqual(this.unit, addedDistance.unit);
        }

        public final BigDecimal getDistance() {
            return this.distance;
        }

        public final DistanceUnit getUnit() {
            return this.unit;
        }

        public int hashCode() {
            return this.unit.hashCode() + (this.distance.hashCode() * 31);
        }

        public String toString() {
            return "AddedDistance(distance=" + this.distance + ", unit=" + this.unit + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.distance);
            dest.writeParcelable(this.unit, flags);
        }
    }

    /* JADX INFO: compiled from: Offer.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta$AddedDuration;", "Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta;", "minutes", "", "<init>", "(I)V", "getMinutes", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddedDuration extends OfferDelta {
        private final int minutes;
        public static final Parcelable.Creator<AddedDuration> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Offer.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AddedDuration> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddedDuration createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AddedDuration(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddedDuration[] newArray(int i2) {
                return new AddedDuration[i2];
            }
        }

        public AddedDuration(int i2) {
            super(null);
            this.minutes = i2;
        }

        public static /* synthetic */ AddedDuration copy$default(AddedDuration addedDuration, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = addedDuration.minutes;
            }
            return addedDuration.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMinutes() {
            return this.minutes;
        }

        public final AddedDuration copy(int minutes) {
            return new AddedDuration(minutes);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddedDuration) && this.minutes == ((AddedDuration) other).minutes;
        }

        public final int getMinutes() {
            return this.minutes;
        }

        public int hashCode() {
            return Integer.hashCode(this.minutes);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.minutes, "AddedDuration(minutes=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.minutes);
        }
    }

    /* JADX INFO: compiled from: Offer.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta$AddedStops;", "Lcom/amazon/flex/scheduling/data/offer/model/OfferDelta;", MagicStopsDaoConstants.TABLE_STOPS, "", "<init>", "(I)V", "getStops", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddedStops extends OfferDelta {
        private final int stops;
        public static final Parcelable.Creator<AddedStops> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Offer.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AddedStops> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddedStops createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AddedStops(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddedStops[] newArray(int i2) {
                return new AddedStops[i2];
            }
        }

        public AddedStops(int i2) {
            super(null);
            this.stops = i2;
        }

        public static /* synthetic */ AddedStops copy$default(AddedStops addedStops, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = addedStops.stops;
            }
            return addedStops.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStops() {
            return this.stops;
        }

        public final AddedStops copy(int stops) {
            return new AddedStops(stops);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddedStops) && this.stops == ((AddedStops) other).stops;
        }

        public final int getStops() {
            return this.stops;
        }

        public int hashCode() {
            return Integer.hashCode(this.stops);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.stops, "AddedStops(stops=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.stops);
        }
    }

    private OfferDelta() {
    }

    public /* synthetic */ OfferDelta(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
