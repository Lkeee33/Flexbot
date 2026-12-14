package com.amazon.lmmaps.poisearch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lmmaps/poisearch/TripOption;", "", "pointOfInterest", "Lcom/amazon/lmmaps/poisearch/PointOfInterest;", "travelDetails", "Lcom/amazon/lmmaps/poisearch/TravelDetails;", "<init>", "(Lcom/amazon/lmmaps/poisearch/PointOfInterest;Lcom/amazon/lmmaps/poisearch/TravelDetails;)V", "getPointOfInterest", "()Lcom/amazon/lmmaps/poisearch/PointOfInterest;", "getTravelDetails", "()Lcom/amazon/lmmaps/poisearch/TravelDetails;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TripOption {
    private final PointOfInterest pointOfInterest;
    private final TravelDetails travelDetails;

    public TripOption(PointOfInterest pointOfInterest, TravelDetails travelDetails) {
        Intrinsics.checkNotNullParameter(pointOfInterest, "pointOfInterest");
        this.pointOfInterest = pointOfInterest;
        this.travelDetails = travelDetails;
    }

    public static /* synthetic */ TripOption copy$default(TripOption tripOption, PointOfInterest pointOfInterest, TravelDetails travelDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pointOfInterest = tripOption.pointOfInterest;
        }
        if ((i2 & 2) != 0) {
            travelDetails = tripOption.travelDetails;
        }
        return tripOption.copy(pointOfInterest, travelDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PointOfInterest getPointOfInterest() {
        return this.pointOfInterest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TravelDetails getTravelDetails() {
        return this.travelDetails;
    }

    public final TripOption copy(PointOfInterest pointOfInterest, TravelDetails travelDetails) {
        Intrinsics.checkNotNullParameter(pointOfInterest, "pointOfInterest");
        return new TripOption(pointOfInterest, travelDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripOption)) {
            return false;
        }
        TripOption tripOption = (TripOption) other;
        return Intrinsics.areEqual(this.pointOfInterest, tripOption.pointOfInterest) && Intrinsics.areEqual(this.travelDetails, tripOption.travelDetails);
    }

    public final PointOfInterest getPointOfInterest() {
        return this.pointOfInterest;
    }

    public final TravelDetails getTravelDetails() {
        return this.travelDetails;
    }

    public int hashCode() {
        int iHashCode = this.pointOfInterest.hashCode() * 31;
        TravelDetails travelDetails = this.travelDetails;
        return iHashCode + (travelDetails == null ? 0 : travelDetails.hashCode());
    }

    public String toString() {
        return "TripOption(pointOfInterest=" + this.pointOfInterest + ", travelDetails=" + this.travelDetails + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
