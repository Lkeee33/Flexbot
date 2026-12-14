package com.amazon.lmmaps.poisearch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011JH\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011¨\u0006\""}, d2 = {"Lcom/amazon/lmmaps/poisearch/TravelDetails;", "", "distanceInMeters", "", "drivingDistanceInMeters", "drivingTimeInSeconds", "", "detourDistanceInMeters", "detourTimeInSeconds", "<init>", "(DLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;)V", "getDistanceInMeters", "()D", "getDrivingDistanceInMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDrivingTimeInSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDetourDistanceInMeters", "getDetourTimeInSeconds", "component1", "component2", "component3", "component4", "component5", "copy", "(DLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;)Lcom/amazon/lmmaps/poisearch/TravelDetails;", "equals", "", "other", "hashCode", "toString", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TravelDetails {
    private final Double detourDistanceInMeters;
    private final Integer detourTimeInSeconds;
    private final double distanceInMeters;
    private final Double drivingDistanceInMeters;
    private final Integer drivingTimeInSeconds;

    public TravelDetails(double d2, Double d3, Integer num, Double d4, Integer num2) {
        this.distanceInMeters = d2;
        this.drivingDistanceInMeters = d3;
        this.drivingTimeInSeconds = num;
        this.detourDistanceInMeters = d4;
        this.detourTimeInSeconds = num2;
    }

    public /* synthetic */ TravelDetails(double d2, Double d3, Integer num, Double d4, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2, d3, num, (i2 & 8) != 0 ? null : d4, (i2 & 16) != 0 ? null : num2);
    }

    public static /* synthetic */ TravelDetails copy$default(TravelDetails travelDetails, double d2, Double d3, Integer num, Double d4, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = travelDetails.distanceInMeters;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = travelDetails.drivingDistanceInMeters;
        }
        Double d6 = d3;
        if ((i2 & 4) != 0) {
            num = travelDetails.drivingTimeInSeconds;
        }
        Integer num3 = num;
        if ((i2 & 8) != 0) {
            d4 = travelDetails.detourDistanceInMeters;
        }
        Double d7 = d4;
        if ((i2 & 16) != 0) {
            num2 = travelDetails.detourTimeInSeconds;
        }
        return travelDetails.copy(d5, d6, num3, d7, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getDistanceInMeters() {
        return this.distanceInMeters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getDrivingDistanceInMeters() {
        return this.drivingDistanceInMeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDrivingTimeInSeconds() {
        return this.drivingTimeInSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getDetourDistanceInMeters() {
        return this.detourDistanceInMeters;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDetourTimeInSeconds() {
        return this.detourTimeInSeconds;
    }

    public final TravelDetails copy(double distanceInMeters, Double drivingDistanceInMeters, Integer drivingTimeInSeconds, Double detourDistanceInMeters, Integer detourTimeInSeconds) {
        return new TravelDetails(distanceInMeters, drivingDistanceInMeters, drivingTimeInSeconds, detourDistanceInMeters, detourTimeInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelDetails)) {
            return false;
        }
        TravelDetails travelDetails = (TravelDetails) other;
        return Double.compare(this.distanceInMeters, travelDetails.distanceInMeters) == 0 && Intrinsics.areEqual((Object) this.drivingDistanceInMeters, (Object) travelDetails.drivingDistanceInMeters) && Intrinsics.areEqual(this.drivingTimeInSeconds, travelDetails.drivingTimeInSeconds) && Intrinsics.areEqual((Object) this.detourDistanceInMeters, (Object) travelDetails.detourDistanceInMeters) && Intrinsics.areEqual(this.detourTimeInSeconds, travelDetails.detourTimeInSeconds);
    }

    public final Double getDetourDistanceInMeters() {
        return this.detourDistanceInMeters;
    }

    public final Integer getDetourTimeInSeconds() {
        return this.detourTimeInSeconds;
    }

    public final double getDistanceInMeters() {
        return this.distanceInMeters;
    }

    public final Double getDrivingDistanceInMeters() {
        return this.drivingDistanceInMeters;
    }

    public final Integer getDrivingTimeInSeconds() {
        return this.drivingTimeInSeconds;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.distanceInMeters) * 31;
        Double d2 = this.drivingDistanceInMeters;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num = this.drivingTimeInSeconds;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d3 = this.detourDistanceInMeters;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num2 = this.detourTimeInSeconds;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "TravelDetails(distanceInMeters=" + this.distanceInMeters + ", drivingDistanceInMeters=" + this.drivingDistanceInMeters + ", drivingTimeInSeconds=" + this.drivingTimeInSeconds + ", detourDistanceInMeters=" + this.detourDistanceInMeters + ", detourTimeInSeconds=" + this.detourTimeInSeconds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
