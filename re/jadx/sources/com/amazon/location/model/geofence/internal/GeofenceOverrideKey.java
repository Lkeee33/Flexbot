package com.amazon.location.model.geofence.internal;

import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceShapeRetriever.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/location/model/geofence/internal/GeofenceOverrideKey;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "", "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "<init>", "(Ljava/lang/String;Lcom/amazon/location/model/geofence/GeofenceType;)V", "getPlaceId", "()Ljava/lang/String;", "getGeofenceType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class GeofenceOverrideKey {
    private final GeofenceType geofenceType;
    private final String placeId;

    public GeofenceOverrideKey(String placeId, GeofenceType geofenceType) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
        this.placeId = placeId;
        this.geofenceType = geofenceType;
    }

    public static /* synthetic */ GeofenceOverrideKey copy$default(GeofenceOverrideKey geofenceOverrideKey, String str, GeofenceType geofenceType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = geofenceOverrideKey.placeId;
        }
        if ((i2 & 2) != 0) {
            geofenceType = geofenceOverrideKey.geofenceType;
        }
        return geofenceOverrideKey.copy(str, geofenceType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeofenceType getGeofenceType() {
        return this.geofenceType;
    }

    public final GeofenceOverrideKey copy(String placeId, GeofenceType geofenceType) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
        return new GeofenceOverrideKey(placeId, geofenceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceOverrideKey)) {
            return false;
        }
        GeofenceOverrideKey geofenceOverrideKey = (GeofenceOverrideKey) other;
        return Intrinsics.areEqual(this.placeId, geofenceOverrideKey.placeId) && this.geofenceType == geofenceOverrideKey.geofenceType;
    }

    public final GeofenceType getGeofenceType() {
        return this.geofenceType;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public int hashCode() {
        return this.geofenceType.hashCode() + (this.placeId.hashCode() * 31);
    }

    public String toString() {
        return "GeofenceOverrideKey(placeId=" + this.placeId + ", geofenceType=" + this.geofenceType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
