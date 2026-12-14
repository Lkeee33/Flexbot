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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OutboundDistance;", "Landroid/os/Parcelable;", "minDistance", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;", "maxDistance", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;)V", "getMinDistance", "()Lcom/amazon/flex/scheduling/data/offer/model/DistanceMeasurement;", "getMaxDistance", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OutboundDistance implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<OutboundDistance> CREATOR = new Creator();
    private final DistanceMeasurement maxDistance;
    private final DistanceMeasurement minDistance;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OutboundDistance> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OutboundDistance createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Parcelable.Creator<DistanceMeasurement> creator = DistanceMeasurement.CREATOR;
            return new OutboundDistance(creator.createFromParcel(parcel), creator.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OutboundDistance[] newArray(int i2) {
            return new OutboundDistance[i2];
        }
    }

    public OutboundDistance(DistanceMeasurement minDistance, DistanceMeasurement maxDistance) {
        Intrinsics.checkNotNullParameter(minDistance, "minDistance");
        Intrinsics.checkNotNullParameter(maxDistance, "maxDistance");
        this.minDistance = minDistance;
        this.maxDistance = maxDistance;
    }

    public static /* synthetic */ OutboundDistance copy$default(OutboundDistance outboundDistance, DistanceMeasurement distanceMeasurement, DistanceMeasurement distanceMeasurement2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            distanceMeasurement = outboundDistance.minDistance;
        }
        if ((i2 & 2) != 0) {
            distanceMeasurement2 = outboundDistance.maxDistance;
        }
        return outboundDistance.copy(distanceMeasurement, distanceMeasurement2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DistanceMeasurement getMinDistance() {
        return this.minDistance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DistanceMeasurement getMaxDistance() {
        return this.maxDistance;
    }

    public final OutboundDistance copy(DistanceMeasurement minDistance, DistanceMeasurement maxDistance) {
        Intrinsics.checkNotNullParameter(minDistance, "minDistance");
        Intrinsics.checkNotNullParameter(maxDistance, "maxDistance");
        return new OutboundDistance(minDistance, maxDistance);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutboundDistance)) {
            return false;
        }
        OutboundDistance outboundDistance = (OutboundDistance) other;
        return Intrinsics.areEqual(this.minDistance, outboundDistance.minDistance) && Intrinsics.areEqual(this.maxDistance, outboundDistance.maxDistance);
    }

    public final DistanceMeasurement getMaxDistance() {
        return this.maxDistance;
    }

    public final DistanceMeasurement getMinDistance() {
        return this.minDistance;
    }

    public int hashCode() {
        return this.maxDistance.hashCode() + (this.minDistance.hashCode() * 31);
    }

    public String toString() {
        return "OutboundDistance(minDistance=" + this.minDistance + ", maxDistance=" + this.maxDistance + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.minDistance.writeToParcel(dest, flags);
        this.maxDistance.writeToParcel(dest, flags);
    }
}
