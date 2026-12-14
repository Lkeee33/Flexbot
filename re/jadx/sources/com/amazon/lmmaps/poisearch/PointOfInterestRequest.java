package com.amazon.lmmaps.poisearch;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0011HÆ\u0003Jb\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\u00020\u00112\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00061"}, d2 = {"Lcom/amazon/lmmaps/poisearch/PointOfInterestRequest;", "", "startLocation", "Lcom/amazon/lmmaps/poisearch/Coordinate;", "boundingCriteria", "Lcom/amazon/lmmaps/poisearch/BoundingCriteria;", "maxPOIs", "", "destinationLocations", "", "Lcom/amazon/lmmaps/poisearch/NavigationDestination;", "utcVisitTimeInMilliseconds", "", "amenities", "", "Lcom/amazon/lmmaps/poisearch/Amenity;", "excludeClosedLocations", "", "<init>", "(Lcom/amazon/lmmaps/poisearch/Coordinate;Lcom/amazon/lmmaps/poisearch/BoundingCriteria;ILjava/util/List;Ljava/lang/Long;Ljava/util/Set;Z)V", "getStartLocation", "()Lcom/amazon/lmmaps/poisearch/Coordinate;", "getBoundingCriteria", "()Lcom/amazon/lmmaps/poisearch/BoundingCriteria;", "getMaxPOIs", "()I", "getDestinationLocations", "()Ljava/util/List;", "getUtcVisitTimeInMilliseconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAmenities", "()Ljava/util/Set;", "getExcludeClosedLocations", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/amazon/lmmaps/poisearch/Coordinate;Lcom/amazon/lmmaps/poisearch/BoundingCriteria;ILjava/util/List;Ljava/lang/Long;Ljava/util/Set;Z)Lcom/amazon/lmmaps/poisearch/PointOfInterestRequest;", "equals", "other", "hashCode", "toString", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PointOfInterestRequest {
    private final Set<Amenity> amenities;
    private final BoundingCriteria boundingCriteria;
    private final List<NavigationDestination> destinationLocations;
    private final boolean excludeClosedLocations;
    private final int maxPOIs;
    private final Coordinate startLocation;
    private final Long utcVisitTimeInMilliseconds;

    /* JADX WARN: Multi-variable type inference failed */
    public PointOfInterestRequest(Coordinate startLocation, BoundingCriteria boundingCriteria, int i2, List<NavigationDestination> destinationLocations, Long l2, Set<? extends Amenity> amenities, boolean z2) {
        Intrinsics.checkNotNullParameter(startLocation, "startLocation");
        Intrinsics.checkNotNullParameter(boundingCriteria, "boundingCriteria");
        Intrinsics.checkNotNullParameter(destinationLocations, "destinationLocations");
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        this.startLocation = startLocation;
        this.boundingCriteria = boundingCriteria;
        this.maxPOIs = i2;
        this.destinationLocations = destinationLocations;
        this.utcVisitTimeInMilliseconds = l2;
        this.amenities = amenities;
        this.excludeClosedLocations = z2;
    }

    public /* synthetic */ PointOfInterestRequest(Coordinate coordinate, BoundingCriteria boundingCriteria, int i2, List list, Long l2, Set set, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(coordinate, boundingCriteria, (i3 & 4) != 0 ? 25 : i2, (i3 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i3 & 16) != 0 ? null : l2, (i3 & 32) != 0 ? SetsKt__SetsKt.emptySet() : set, (i3 & 64) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PointOfInterestRequest copy$default(PointOfInterestRequest pointOfInterestRequest, Coordinate coordinate, BoundingCriteria boundingCriteria, int i2, List list, Long l2, Set set, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            coordinate = pointOfInterestRequest.startLocation;
        }
        if ((i3 & 2) != 0) {
            boundingCriteria = pointOfInterestRequest.boundingCriteria;
        }
        if ((i3 & 4) != 0) {
            i2 = pointOfInterestRequest.maxPOIs;
        }
        if ((i3 & 8) != 0) {
            list = pointOfInterestRequest.destinationLocations;
        }
        if ((i3 & 16) != 0) {
            l2 = pointOfInterestRequest.utcVisitTimeInMilliseconds;
        }
        if ((i3 & 32) != 0) {
            set = pointOfInterestRequest.amenities;
        }
        if ((i3 & 64) != 0) {
            z2 = pointOfInterestRequest.excludeClosedLocations;
        }
        Set set2 = set;
        boolean z3 = z2;
        Long l3 = l2;
        int i4 = i2;
        return pointOfInterestRequest.copy(coordinate, boundingCriteria, i4, list, l3, set2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Coordinate getStartLocation() {
        return this.startLocation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BoundingCriteria getBoundingCriteria() {
        return this.boundingCriteria;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxPOIs() {
        return this.maxPOIs;
    }

    public final List<NavigationDestination> component4() {
        return this.destinationLocations;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getUtcVisitTimeInMilliseconds() {
        return this.utcVisitTimeInMilliseconds;
    }

    public final Set<Amenity> component6() {
        return this.amenities;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getExcludeClosedLocations() {
        return this.excludeClosedLocations;
    }

    public final PointOfInterestRequest copy(Coordinate startLocation, BoundingCriteria boundingCriteria, int maxPOIs, List<NavigationDestination> destinationLocations, Long utcVisitTimeInMilliseconds, Set<? extends Amenity> amenities, boolean excludeClosedLocations) {
        Intrinsics.checkNotNullParameter(startLocation, "startLocation");
        Intrinsics.checkNotNullParameter(boundingCriteria, "boundingCriteria");
        Intrinsics.checkNotNullParameter(destinationLocations, "destinationLocations");
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        return new PointOfInterestRequest(startLocation, boundingCriteria, maxPOIs, destinationLocations, utcVisitTimeInMilliseconds, amenities, excludeClosedLocations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointOfInterestRequest)) {
            return false;
        }
        PointOfInterestRequest pointOfInterestRequest = (PointOfInterestRequest) other;
        return Intrinsics.areEqual(this.startLocation, pointOfInterestRequest.startLocation) && Intrinsics.areEqual(this.boundingCriteria, pointOfInterestRequest.boundingCriteria) && this.maxPOIs == pointOfInterestRequest.maxPOIs && Intrinsics.areEqual(this.destinationLocations, pointOfInterestRequest.destinationLocations) && Intrinsics.areEqual(this.utcVisitTimeInMilliseconds, pointOfInterestRequest.utcVisitTimeInMilliseconds) && Intrinsics.areEqual(this.amenities, pointOfInterestRequest.amenities) && this.excludeClosedLocations == pointOfInterestRequest.excludeClosedLocations;
    }

    public final Set<Amenity> getAmenities() {
        return this.amenities;
    }

    public final BoundingCriteria getBoundingCriteria() {
        return this.boundingCriteria;
    }

    public final List<NavigationDestination> getDestinationLocations() {
        return this.destinationLocations;
    }

    public final boolean getExcludeClosedLocations() {
        return this.excludeClosedLocations;
    }

    public final int getMaxPOIs() {
        return this.maxPOIs;
    }

    public final Coordinate getStartLocation() {
        return this.startLocation;
    }

    public final Long getUtcVisitTimeInMilliseconds() {
        return this.utcVisitTimeInMilliseconds;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.maxPOIs, (this.boundingCriteria.hashCode() + (this.startLocation.hashCode() * 31)) * 31, 31), 31, this.destinationLocations);
        Long l2 = this.utcVisitTimeInMilliseconds;
        return Boolean.hashCode(this.excludeClosedLocations) + FtsTableInfo$$ExternalSyntheticOutline0.m(this.amenities, (iM + (l2 == null ? 0 : l2.hashCode())) * 31, 31);
    }

    public String toString() {
        Coordinate coordinate = this.startLocation;
        BoundingCriteria boundingCriteria = this.boundingCriteria;
        int i2 = this.maxPOIs;
        List<NavigationDestination> list = this.destinationLocations;
        Long l2 = this.utcVisitTimeInMilliseconds;
        Set<Amenity> set = this.amenities;
        boolean z2 = this.excludeClosedLocations;
        StringBuilder sb = new StringBuilder("PointOfInterestRequest(startLocation=");
        sb.append(coordinate);
        sb.append(", boundingCriteria=");
        sb.append(boundingCriteria);
        sb.append(", maxPOIs=");
        sb.append(i2);
        sb.append(", destinationLocations=");
        sb.append(list);
        sb.append(", utcVisitTimeInMilliseconds=");
        sb.append(l2);
        sb.append(", amenities=");
        sb.append(set);
        sb.append(", excludeClosedLocations=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
