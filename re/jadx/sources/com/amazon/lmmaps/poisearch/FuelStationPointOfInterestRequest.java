package com.amazon.lmmaps.poisearch;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/lmmaps/poisearch/FuelStationPointOfInterestRequest;", "", "vehicleLocation", "Lcom/amazon/lmmaps/poisearch/Coordinate;", "vehicleVin", "", "destination", "routeSegments", "", "<init>", "(Lcom/amazon/lmmaps/poisearch/Coordinate;Ljava/lang/String;Lcom/amazon/lmmaps/poisearch/Coordinate;Ljava/util/List;)V", "getVehicleLocation", "()Lcom/amazon/lmmaps/poisearch/Coordinate;", "getVehicleVin", "()Ljava/lang/String;", "getDestination", "getRouteSegments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FuelStationPointOfInterestRequest {
    private final Coordinate destination;
    private final List<Coordinate> routeSegments;
    private final Coordinate vehicleLocation;
    private final String vehicleVin;

    public FuelStationPointOfInterestRequest(Coordinate vehicleLocation, String vehicleVin, Coordinate destination, List<Coordinate> routeSegments) {
        Intrinsics.checkNotNullParameter(vehicleLocation, "vehicleLocation");
        Intrinsics.checkNotNullParameter(vehicleVin, "vehicleVin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(routeSegments, "routeSegments");
        this.vehicleLocation = vehicleLocation;
        this.vehicleVin = vehicleVin;
        this.destination = destination;
        this.routeSegments = routeSegments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FuelStationPointOfInterestRequest copy$default(FuelStationPointOfInterestRequest fuelStationPointOfInterestRequest, Coordinate coordinate, String str, Coordinate coordinate2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coordinate = fuelStationPointOfInterestRequest.vehicleLocation;
        }
        if ((i2 & 2) != 0) {
            str = fuelStationPointOfInterestRequest.vehicleVin;
        }
        if ((i2 & 4) != 0) {
            coordinate2 = fuelStationPointOfInterestRequest.destination;
        }
        if ((i2 & 8) != 0) {
            list = fuelStationPointOfInterestRequest.routeSegments;
        }
        return fuelStationPointOfInterestRequest.copy(coordinate, str, coordinate2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Coordinate getVehicleLocation() {
        return this.vehicleLocation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Coordinate getDestination() {
        return this.destination;
    }

    public final List<Coordinate> component4() {
        return this.routeSegments;
    }

    public final FuelStationPointOfInterestRequest copy(Coordinate vehicleLocation, String vehicleVin, Coordinate destination, List<Coordinate> routeSegments) {
        Intrinsics.checkNotNullParameter(vehicleLocation, "vehicleLocation");
        Intrinsics.checkNotNullParameter(vehicleVin, "vehicleVin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(routeSegments, "routeSegments");
        return new FuelStationPointOfInterestRequest(vehicleLocation, vehicleVin, destination, routeSegments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FuelStationPointOfInterestRequest)) {
            return false;
        }
        FuelStationPointOfInterestRequest fuelStationPointOfInterestRequest = (FuelStationPointOfInterestRequest) other;
        return Intrinsics.areEqual(this.vehicleLocation, fuelStationPointOfInterestRequest.vehicleLocation) && Intrinsics.areEqual(this.vehicleVin, fuelStationPointOfInterestRequest.vehicleVin) && Intrinsics.areEqual(this.destination, fuelStationPointOfInterestRequest.destination) && Intrinsics.areEqual(this.routeSegments, fuelStationPointOfInterestRequest.routeSegments);
    }

    public final Coordinate getDestination() {
        return this.destination;
    }

    public final List<Coordinate> getRouteSegments() {
        return this.routeSegments;
    }

    public final Coordinate getVehicleLocation() {
        return this.vehicleLocation;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public int hashCode() {
        return this.routeSegments.hashCode() + ((this.destination.hashCode() + c$$ExternalSyntheticOutline0.m(this.vehicleLocation.hashCode() * 31, 31, this.vehicleVin)) * 31);
    }

    public String toString() {
        return "FuelStationPointOfInterestRequest(vehicleLocation=" + this.vehicleLocation + ", vehicleVin=" + this.vehicleVin + ", destination=" + this.destination + ", routeSegments=" + this.routeSegments + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
