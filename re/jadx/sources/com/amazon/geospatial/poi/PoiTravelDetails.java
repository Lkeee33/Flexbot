package com.amazon.geospatial.poi;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiTravelDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/geospatial/poi/PoiTravelDetails;", "", "distanceInMeters", "", "drivingDistanceInMeters", "drivingTimeInSeconds", "", "detourTimeInSeconds", "<init>", "(DLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDistanceInMeters", "()D", "getDrivingDistanceInMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDrivingTimeInSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDetourTimeInSeconds", "component1", "component2", "component3", "component4", "copy", "(DLjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/geospatial/poi/PoiTravelDetails;", "equals", "", "other", "hashCode", "toString", "", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiTravelDetails {
    private final Integer detourTimeInSeconds;
    private final double distanceInMeters;
    private final Double drivingDistanceInMeters;
    private final Integer drivingTimeInSeconds;

    public PoiTravelDetails(double d2, Double d3, Integer num, Integer num2) {
        this.distanceInMeters = d2;
        this.drivingDistanceInMeters = d3;
        this.drivingTimeInSeconds = num;
        this.detourTimeInSeconds = num2;
    }

    public /* synthetic */ PoiTravelDetails(double d2, Double d3, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2, d3, num, (i2 & 8) != 0 ? null : num2);
    }

    public static /* synthetic */ PoiTravelDetails copy$default(PoiTravelDetails poiTravelDetails, double d2, Double d3, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = poiTravelDetails.distanceInMeters;
        }
        double d4 = d2;
        if ((i2 & 2) != 0) {
            d3 = poiTravelDetails.drivingDistanceInMeters;
        }
        Double d5 = d3;
        if ((i2 & 4) != 0) {
            num = poiTravelDetails.drivingTimeInSeconds;
        }
        Integer num3 = num;
        if ((i2 & 8) != 0) {
            num2 = poiTravelDetails.detourTimeInSeconds;
        }
        return poiTravelDetails.copy(d4, d5, num3, num2);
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
    public final Integer getDetourTimeInSeconds() {
        return this.detourTimeInSeconds;
    }

    public final PoiTravelDetails copy(double distanceInMeters, Double drivingDistanceInMeters, Integer drivingTimeInSeconds, Integer detourTimeInSeconds) {
        return new PoiTravelDetails(distanceInMeters, drivingDistanceInMeters, drivingTimeInSeconds, detourTimeInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiTravelDetails)) {
            return false;
        }
        PoiTravelDetails poiTravelDetails = (PoiTravelDetails) other;
        return Double.compare(this.distanceInMeters, poiTravelDetails.distanceInMeters) == 0 && Intrinsics.areEqual((Object) this.drivingDistanceInMeters, (Object) poiTravelDetails.drivingDistanceInMeters) && Intrinsics.areEqual(this.drivingTimeInSeconds, poiTravelDetails.drivingTimeInSeconds) && Intrinsics.areEqual(this.detourTimeInSeconds, poiTravelDetails.detourTimeInSeconds);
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
        Integer num2 = this.detourTimeInSeconds;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PoiTravelDetails(distanceInMeters=" + this.distanceInMeters + ", drivingDistanceInMeters=" + this.drivingDistanceInMeters + ", drivingTimeInSeconds=" + this.drivingTimeInSeconds + ", detourTimeInSeconds=" + this.detourTimeInSeconds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
