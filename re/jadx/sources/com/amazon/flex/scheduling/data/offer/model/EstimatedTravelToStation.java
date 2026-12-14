package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u0003J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/EstimatedTravelToStation;", "Landroid/os/Parcelable;", "minDurationInMinutes", "", "maxDurationInMinutes", "<init>", "(II)V", "getMinDurationInMinutes", "()I", "getMaxDurationInMinutes", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EstimatedTravelToStation implements Parcelable {
    private final int maxDurationInMinutes;
    private final int minDurationInMinutes;
    public static final Parcelable.Creator<EstimatedTravelToStation> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EstimatedTravelToStation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EstimatedTravelToStation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EstimatedTravelToStation(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EstimatedTravelToStation[] newArray(int i2) {
            return new EstimatedTravelToStation[i2];
        }
    }

    public EstimatedTravelToStation(int i2, int i3) {
        this.minDurationInMinutes = i2;
        this.maxDurationInMinutes = i3;
    }

    public static /* synthetic */ EstimatedTravelToStation copy$default(EstimatedTravelToStation estimatedTravelToStation, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = estimatedTravelToStation.minDurationInMinutes;
        }
        if ((i4 & 2) != 0) {
            i3 = estimatedTravelToStation.maxDurationInMinutes;
        }
        return estimatedTravelToStation.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinDurationInMinutes() {
        return this.minDurationInMinutes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxDurationInMinutes() {
        return this.maxDurationInMinutes;
    }

    public final EstimatedTravelToStation copy(int minDurationInMinutes, int maxDurationInMinutes) {
        return new EstimatedTravelToStation(minDurationInMinutes, maxDurationInMinutes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimatedTravelToStation)) {
            return false;
        }
        EstimatedTravelToStation estimatedTravelToStation = (EstimatedTravelToStation) other;
        return this.minDurationInMinutes == estimatedTravelToStation.minDurationInMinutes && this.maxDurationInMinutes == estimatedTravelToStation.maxDurationInMinutes;
    }

    public final int getMaxDurationInMinutes() {
        return this.maxDurationInMinutes;
    }

    public final int getMinDurationInMinutes() {
        return this.minDurationInMinutes;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxDurationInMinutes) + (Integer.hashCode(this.minDurationInMinutes) * 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("EstimatedTravelToStation(minDurationInMinutes=", this.minDurationInMinutes, ", maxDurationInMinutes=", this.maxDurationInMinutes, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.minDurationInMinutes);
        dest.writeInt(this.maxDurationInMinutes);
    }
}
