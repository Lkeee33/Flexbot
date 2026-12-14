package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/TravelDistanceInfo;", "Landroid/os/Parcelable;", "lowerRangeDistance", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;", "upperRangeDistance", "maxDistance", "routeType", "Lcom/amazon/flex/scheduling/data/offer/model/RouteType;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;Lcom/amazon/flex/scheduling/data/offer/model/RouteType;)V", "getLowerRangeDistance", "()Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;", "getUpperRangeDistance", "getMaxDistance", "getRouteType", "()Lcom/amazon/flex/scheduling/data/offer/model/RouteType;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TravelDistanceInfo implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<TravelDistanceInfo> CREATOR = new Creator();
    private final DistanceMeasurement lowerRangeDistance;
    private final DistanceMeasurement maxDistance;
    private final RouteType routeType;
    private final DistanceMeasurement upperRangeDistance;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TravelDistanceInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelDistanceInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TravelDistanceInfo(parcel.readInt() == 0 ? null : DistanceMeasurement.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : DistanceMeasurement.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? DistanceMeasurement.CREATOR.createFromParcel(parcel) : null, RouteType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelDistanceInfo[] newArray(int i2) {
            return new TravelDistanceInfo[i2];
        }
    }

    public TravelDistanceInfo(DistanceMeasurement distanceMeasurement, DistanceMeasurement distanceMeasurement2, DistanceMeasurement distanceMeasurement3, RouteType routeType) {
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        this.lowerRangeDistance = distanceMeasurement;
        this.upperRangeDistance = distanceMeasurement2;
        this.maxDistance = distanceMeasurement3;
        this.routeType = routeType;
    }

    public /* synthetic */ TravelDistanceInfo(DistanceMeasurement distanceMeasurement, DistanceMeasurement distanceMeasurement2, DistanceMeasurement distanceMeasurement3, RouteType routeType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(distanceMeasurement, distanceMeasurement2, (i2 & 4) != 0 ? null : distanceMeasurement3, routeType);
    }

    public static /* synthetic */ TravelDistanceInfo copy$default(TravelDistanceInfo travelDistanceInfo, DistanceMeasurement distanceMeasurement, DistanceMeasurement distanceMeasurement2, DistanceMeasurement distanceMeasurement3, RouteType routeType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            distanceMeasurement = travelDistanceInfo.lowerRangeDistance;
        }
        if ((i2 & 2) != 0) {
            distanceMeasurement2 = travelDistanceInfo.upperRangeDistance;
        }
        if ((i2 & 4) != 0) {
            distanceMeasurement3 = travelDistanceInfo.maxDistance;
        }
        if ((i2 & 8) != 0) {
            routeType = travelDistanceInfo.routeType;
        }
        return travelDistanceInfo.copy(distanceMeasurement, distanceMeasurement2, distanceMeasurement3, routeType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DistanceMeasurement getLowerRangeDistance() {
        return this.lowerRangeDistance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DistanceMeasurement getUpperRangeDistance() {
        return this.upperRangeDistance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DistanceMeasurement getMaxDistance() {
        return this.maxDistance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RouteType getRouteType() {
        return this.routeType;
    }

    public final TravelDistanceInfo copy(DistanceMeasurement lowerRangeDistance, DistanceMeasurement upperRangeDistance, DistanceMeasurement maxDistance, RouteType routeType) {
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        return new TravelDistanceInfo(lowerRangeDistance, upperRangeDistance, maxDistance, routeType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelDistanceInfo)) {
            return false;
        }
        TravelDistanceInfo travelDistanceInfo = (TravelDistanceInfo) other;
        return Intrinsics.areEqual(this.lowerRangeDistance, travelDistanceInfo.lowerRangeDistance) && Intrinsics.areEqual(this.upperRangeDistance, travelDistanceInfo.upperRangeDistance) && Intrinsics.areEqual(this.maxDistance, travelDistanceInfo.maxDistance) && this.routeType == travelDistanceInfo.routeType;
    }

    public final DistanceMeasurement getLowerRangeDistance() {
        return this.lowerRangeDistance;
    }

    public final DistanceMeasurement getMaxDistance() {
        return this.maxDistance;
    }

    public final RouteType getRouteType() {
        return this.routeType;
    }

    public final DistanceMeasurement getUpperRangeDistance() {
        return this.upperRangeDistance;
    }

    public int hashCode() {
        DistanceMeasurement distanceMeasurement = this.lowerRangeDistance;
        int iHashCode = (distanceMeasurement == null ? 0 : distanceMeasurement.hashCode()) * 31;
        DistanceMeasurement distanceMeasurement2 = this.upperRangeDistance;
        int iHashCode2 = (iHashCode + (distanceMeasurement2 == null ? 0 : distanceMeasurement2.hashCode())) * 31;
        DistanceMeasurement distanceMeasurement3 = this.maxDistance;
        return this.routeType.hashCode() + ((iHashCode2 + (distanceMeasurement3 != null ? distanceMeasurement3.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "TravelDistanceInfo(lowerRangeDistance=" + this.lowerRangeDistance + ", upperRangeDistance=" + this.upperRangeDistance + ", maxDistance=" + this.maxDistance + ", routeType=" + this.routeType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        DistanceMeasurement distanceMeasurement = this.lowerRangeDistance;
        if (distanceMeasurement == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            distanceMeasurement.writeToParcel(dest, flags);
        }
        DistanceMeasurement distanceMeasurement2 = this.upperRangeDistance;
        if (distanceMeasurement2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            distanceMeasurement2.writeToParcel(dest, flags);
        }
        DistanceMeasurement distanceMeasurement3 = this.maxDistance;
        if (distanceMeasurement3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            distanceMeasurement3.writeToParcel(dest, flags);
        }
        dest.writeString(this.routeType.name());
    }
}
