package com.amazon.rabbit.android.map.brics;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.map.Circle;
import com.amazon.rabbit.android.map.GeofenceAddressPlaceInfo;
import com.amazon.rabbit.android.map.Pin;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapLayer.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/MapLayer;", "", "pins", "", "Lcom/amazon/rabbit/android/map/Pin;", "circles", "Lcom/amazon/rabbit/android/map/Circle;", ExecutionEventDaoConstants.COLUMN_GEOFENCES, "Lcom/amazon/rabbit/android/map/GeofenceAddressPlaceInfo;", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getPins", "()Ljava/util/Set;", "getCircles", "getGeofences", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapLayer {
    private final Set<Circle> circles;
    private final Set<GeofenceAddressPlaceInfo> geofences;
    private final Set<Pin> pins;

    public MapLayer() {
        this(null, null, null, 7, null);
    }

    public MapLayer(Set<Pin> pins, Set<Circle> circles, Set<GeofenceAddressPlaceInfo> geofences) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        Intrinsics.checkNotNullParameter(circles, "circles");
        Intrinsics.checkNotNullParameter(geofences, "geofences");
        this.pins = pins;
        this.circles = circles;
        this.geofences = geofences;
    }

    public /* synthetic */ MapLayer(Set set, Set set2, Set set3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? SetsKt__SetsKt.emptySet() : set, (i2 & 2) != 0 ? SetsKt__SetsKt.emptySet() : set2, (i2 & 4) != 0 ? SetsKt__SetsKt.emptySet() : set3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MapLayer copy$default(MapLayer mapLayer, Set set, Set set2, Set set3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = mapLayer.pins;
        }
        if ((i2 & 2) != 0) {
            set2 = mapLayer.circles;
        }
        if ((i2 & 4) != 0) {
            set3 = mapLayer.geofences;
        }
        return mapLayer.copy(set, set2, set3);
    }

    public final Set<Pin> component1() {
        return this.pins;
    }

    public final Set<Circle> component2() {
        return this.circles;
    }

    public final Set<GeofenceAddressPlaceInfo> component3() {
        return this.geofences;
    }

    public final MapLayer copy(Set<Pin> pins, Set<Circle> circles, Set<GeofenceAddressPlaceInfo> geofences) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        Intrinsics.checkNotNullParameter(circles, "circles");
        Intrinsics.checkNotNullParameter(geofences, "geofences");
        return new MapLayer(pins, circles, geofences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapLayer)) {
            return false;
        }
        MapLayer mapLayer = (MapLayer) other;
        return Intrinsics.areEqual(this.pins, mapLayer.pins) && Intrinsics.areEqual(this.circles, mapLayer.circles) && Intrinsics.areEqual(this.geofences, mapLayer.geofences);
    }

    public final Set<Circle> getCircles() {
        return this.circles;
    }

    public final Set<GeofenceAddressPlaceInfo> getGeofences() {
        return this.geofences;
    }

    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        return this.geofences.hashCode() + FtsTableInfo$$ExternalSyntheticOutline0.m(this.circles, this.pins.hashCode() * 31, 31);
    }

    public String toString() {
        Set<Pin> set = this.pins;
        Set<Circle> set2 = this.circles;
        Set<GeofenceAddressPlaceInfo> set3 = this.geofences;
        StringBuilder sb = new StringBuilder("MapLayer(pins=");
        sb.append(set);
        sb.append(", circles=");
        sb.append(set2);
        sb.append(", geofences=");
        return FtsTableInfo$$ExternalSyntheticOutline1.m(sb, set3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
