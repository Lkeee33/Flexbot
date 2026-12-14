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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/RouteEstimates;", "Landroid/os/Parcelable;", "outboundDistance", "Lcom/amazon/flex/scheduling/data/offer/model/OutboundDistance;", "outboundDuration", "Lcom/amazon/flex/scheduling/data/offer/model/OutboundDuration;", "stopsInformation", "Lcom/amazon/flex/scheduling/data/offer/model/StopsInformation;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/OutboundDistance;Lcom/amazon/flex/scheduling/data/offer/model/OutboundDuration;Lcom/amazon/flex/scheduling/data/offer/model/StopsInformation;)V", "getOutboundDistance", "()Lcom/amazon/flex/scheduling/data/offer/model/OutboundDistance;", "getOutboundDuration", "()Lcom/amazon/flex/scheduling/data/offer/model/OutboundDuration;", "getStopsInformation", "()Lcom/amazon/flex/scheduling/data/offer/model/StopsInformation;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteEstimates implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<RouteEstimates> CREATOR = new Creator();
    private final OutboundDistance outboundDistance;
    private final OutboundDuration outboundDuration;
    private final StopsInformation stopsInformation;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RouteEstimates> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RouteEstimates createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RouteEstimates(parcel.readInt() == 0 ? null : OutboundDistance.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OutboundDuration.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StopsInformation.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RouteEstimates[] newArray(int i2) {
            return new RouteEstimates[i2];
        }
    }

    public RouteEstimates(OutboundDistance outboundDistance, OutboundDuration outboundDuration, StopsInformation stopsInformation) {
        this.outboundDistance = outboundDistance;
        this.outboundDuration = outboundDuration;
        this.stopsInformation = stopsInformation;
    }

    public static /* synthetic */ RouteEstimates copy$default(RouteEstimates routeEstimates, OutboundDistance outboundDistance, OutboundDuration outboundDuration, StopsInformation stopsInformation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            outboundDistance = routeEstimates.outboundDistance;
        }
        if ((i2 & 2) != 0) {
            outboundDuration = routeEstimates.outboundDuration;
        }
        if ((i2 & 4) != 0) {
            stopsInformation = routeEstimates.stopsInformation;
        }
        return routeEstimates.copy(outboundDistance, outboundDuration, stopsInformation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OutboundDistance getOutboundDistance() {
        return this.outboundDistance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OutboundDuration getOutboundDuration() {
        return this.outboundDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StopsInformation getStopsInformation() {
        return this.stopsInformation;
    }

    public final RouteEstimates copy(OutboundDistance outboundDistance, OutboundDuration outboundDuration, StopsInformation stopsInformation) {
        return new RouteEstimates(outboundDistance, outboundDuration, stopsInformation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteEstimates)) {
            return false;
        }
        RouteEstimates routeEstimates = (RouteEstimates) other;
        return Intrinsics.areEqual(this.outboundDistance, routeEstimates.outboundDistance) && Intrinsics.areEqual(this.outboundDuration, routeEstimates.outboundDuration) && Intrinsics.areEqual(this.stopsInformation, routeEstimates.stopsInformation);
    }

    public final OutboundDistance getOutboundDistance() {
        return this.outboundDistance;
    }

    public final OutboundDuration getOutboundDuration() {
        return this.outboundDuration;
    }

    public final StopsInformation getStopsInformation() {
        return this.stopsInformation;
    }

    public int hashCode() {
        OutboundDistance outboundDistance = this.outboundDistance;
        int iHashCode = (outboundDistance == null ? 0 : outboundDistance.hashCode()) * 31;
        OutboundDuration outboundDuration = this.outboundDuration;
        int iHashCode2 = (iHashCode + (outboundDuration == null ? 0 : outboundDuration.hashCode())) * 31;
        StopsInformation stopsInformation = this.stopsInformation;
        return iHashCode2 + (stopsInformation != null ? stopsInformation.hashCode() : 0);
    }

    public String toString() {
        return "RouteEstimates(outboundDistance=" + this.outboundDistance + ", outboundDuration=" + this.outboundDuration + ", stopsInformation=" + this.stopsInformation + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        OutboundDistance outboundDistance = this.outboundDistance;
        if (outboundDistance == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            outboundDistance.writeToParcel(dest, flags);
        }
        OutboundDuration outboundDuration = this.outboundDuration;
        if (outboundDuration == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            outboundDuration.writeToParcel(dest, flags);
        }
        StopsInformation stopsInformation = this.stopsInformation;
        if (stopsInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stopsInformation.writeToParcel(dest, flags);
        }
    }
}
