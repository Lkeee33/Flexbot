package com.amazon.nav.events;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.location.model.Location;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapTrackingNavigationEvent.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010'\u001a\u00020\u000eHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jr\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 ¨\u00061"}, d2 = {"Lcom/amazon/nav/events/MapTrackingNavigationEvent;", "", "type", "Lcom/amazon/nav/events/MapTrackingNavigationEventType;", "timestampMs", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "", "polyline", "Lcom/amazon/location/model/geofence/LatLng;", "totalEtaSeconds", "", ExecutionEventDaoConstants.COLUMN_IS_ONLINE, "", "location", "Lcom/amazon/location/model/Location;", "sourceLocation", "<init>", "(Lcom/amazon/nav/events/MapTrackingNavigationEventType;JLjava/util/List;Ljava/util/List;Ljava/lang/Double;ZLcom/amazon/location/model/Location;Lcom/amazon/location/model/Location;)V", "getType", "()Lcom/amazon/nav/events/MapTrackingNavigationEventType;", "getTimestampMs", "()J", "getScannableIds", "()Ljava/util/List;", "getPolyline", "getTotalEtaSeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "getLocation", "()Lcom/amazon/location/model/Location;", "getSourceLocation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/amazon/nav/events/MapTrackingNavigationEventType;JLjava/util/List;Ljava/util/List;Ljava/lang/Double;ZLcom/amazon/location/model/Location;Lcom/amazon/location/model/Location;)Lcom/amazon/nav/events/MapTrackingNavigationEvent;", "equals", "other", "hashCode", "", "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapTrackingNavigationEvent {
    private final boolean isOnline;
    private final Location location;
    private final List<LatLng> polyline;
    private final List<String> scannableIds;
    private final Location sourceLocation;
    private final long timestampMs;
    private final Double totalEtaSeconds;
    private final MapTrackingNavigationEventType type;

    public MapTrackingNavigationEvent(MapTrackingNavigationEventType type, long j2, List<String> scannableIds, List<LatLng> list, Double d2, boolean z2, Location location, Location location2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        this.type = type;
        this.timestampMs = j2;
        this.scannableIds = scannableIds;
        this.polyline = list;
        this.totalEtaSeconds = d2;
        this.isOnline = z2;
        this.location = location;
        this.sourceLocation = location2;
    }

    public /* synthetic */ MapTrackingNavigationEvent(MapTrackingNavigationEventType mapTrackingNavigationEventType, long j2, List list, List list2, Double d2, boolean z2, Location location, Location location2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapTrackingNavigationEventType, j2, list, (i2 & 8) != 0 ? null : list2, (i2 & 16) != 0 ? null : d2, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? null : location, (i2 & 128) != 0 ? null : location2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MapTrackingNavigationEvent copy$default(MapTrackingNavigationEvent mapTrackingNavigationEvent, MapTrackingNavigationEventType mapTrackingNavigationEventType, long j2, List list, List list2, Double d2, boolean z2, Location location, Location location2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mapTrackingNavigationEventType = mapTrackingNavigationEvent.type;
        }
        if ((i2 & 2) != 0) {
            j2 = mapTrackingNavigationEvent.timestampMs;
        }
        if ((i2 & 4) != 0) {
            list = mapTrackingNavigationEvent.scannableIds;
        }
        if ((i2 & 8) != 0) {
            list2 = mapTrackingNavigationEvent.polyline;
        }
        if ((i2 & 16) != 0) {
            d2 = mapTrackingNavigationEvent.totalEtaSeconds;
        }
        if ((i2 & 32) != 0) {
            z2 = mapTrackingNavigationEvent.isOnline;
        }
        if ((i2 & 64) != 0) {
            location = mapTrackingNavigationEvent.location;
        }
        if ((i2 & 128) != 0) {
            location2 = mapTrackingNavigationEvent.sourceLocation;
        }
        Location location3 = location;
        Location location4 = location2;
        return mapTrackingNavigationEvent.copy(mapTrackingNavigationEventType, j2, list, list2, d2, z2, location3, location4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MapTrackingNavigationEventType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final List<String> component3() {
        return this.scannableIds;
    }

    public final List<LatLng> component4() {
        return this.polyline;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getTotalEtaSeconds() {
        return this.totalEtaSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOnline() {
        return this.isOnline;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Location getSourceLocation() {
        return this.sourceLocation;
    }

    public final MapTrackingNavigationEvent copy(MapTrackingNavigationEventType type, long timestampMs, List<String> scannableIds, List<LatLng> polyline, Double totalEtaSeconds, boolean isOnline, Location location, Location sourceLocation) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return new MapTrackingNavigationEvent(type, timestampMs, scannableIds, polyline, totalEtaSeconds, isOnline, location, sourceLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapTrackingNavigationEvent)) {
            return false;
        }
        MapTrackingNavigationEvent mapTrackingNavigationEvent = (MapTrackingNavigationEvent) other;
        return this.type == mapTrackingNavigationEvent.type && this.timestampMs == mapTrackingNavigationEvent.timestampMs && Intrinsics.areEqual(this.scannableIds, mapTrackingNavigationEvent.scannableIds) && Intrinsics.areEqual(this.polyline, mapTrackingNavigationEvent.polyline) && Intrinsics.areEqual((Object) this.totalEtaSeconds, (Object) mapTrackingNavigationEvent.totalEtaSeconds) && this.isOnline == mapTrackingNavigationEvent.isOnline && Intrinsics.areEqual(this.location, mapTrackingNavigationEvent.location) && Intrinsics.areEqual(this.sourceLocation, mapTrackingNavigationEvent.sourceLocation);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final List<LatLng> getPolyline() {
        return this.polyline;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final Location getSourceLocation() {
        return this.sourceLocation;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final Double getTotalEtaSeconds() {
        return this.totalEtaSeconds;
    }

    public final MapTrackingNavigationEventType getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(this.type.hashCode() * 31, 31, this.timestampMs), 31, this.scannableIds);
        List<LatLng> list = this.polyline;
        int iHashCode = (iM + (list == null ? 0 : list.hashCode())) * 31;
        Double d2 = this.totalEtaSeconds;
        int iM2 = J$$ExternalSyntheticOutline0.m((iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.isOnline);
        Location location = this.location;
        int iHashCode2 = (iM2 + (location == null ? 0 : location.hashCode())) * 31;
        Location location2 = this.sourceLocation;
        return iHashCode2 + (location2 != null ? location2.hashCode() : 0);
    }

    public final boolean isOnline() {
        return this.isOnline;
    }

    public String toString() {
        return "MapTrackingNavigationEvent(type=" + this.type + ", timestampMs=" + this.timestampMs + ", scannableIds=" + this.scannableIds + ", polyline=" + this.polyline + ", totalEtaSeconds=" + this.totalEtaSeconds + ", isOnline=" + this.isOnline + ", location=" + this.location + ", sourceLocation=" + this.sourceLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
