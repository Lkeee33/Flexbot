package com.amazon.location.model.geofence;

import com.amazon.location.model.geofence.parameters.GeofenceRequestQuery;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceStatusCheckInfo.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/amazon/location/model/geofence/GeofenceStatusCheckInfo;", "", "requestQuery", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "<init>", "(Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;)V", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/GeofenceType;)V", "getRequestQuery", "()Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "getGeofenceType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceStatusCheckInfo {
    private final GeofenceRequestQuery requestQuery;

    public GeofenceStatusCheckInfo(GeofenceRequestQuery requestQuery) {
        Intrinsics.checkNotNullParameter(requestQuery, "requestQuery");
        this.requestQuery = requestQuery;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GeofenceStatusCheckInfo(String addressId, String str, GeofenceType geofenceType) {
        this(GeofenceRequestQuery.Companion.from$default(GeofenceRequestQuery.INSTANCE, addressId, str, geofenceType, null, 8, null));
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
    }

    public static /* synthetic */ GeofenceStatusCheckInfo copy$default(GeofenceStatusCheckInfo geofenceStatusCheckInfo, GeofenceRequestQuery geofenceRequestQuery, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geofenceRequestQuery = geofenceStatusCheckInfo.requestQuery;
        }
        return geofenceStatusCheckInfo.copy(geofenceRequestQuery);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeofenceRequestQuery getRequestQuery() {
        return this.requestQuery;
    }

    public final GeofenceStatusCheckInfo copy(GeofenceRequestQuery requestQuery) {
        Intrinsics.checkNotNullParameter(requestQuery, "requestQuery");
        return new GeofenceStatusCheckInfo(requestQuery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GeofenceStatusCheckInfo) && Intrinsics.areEqual(this.requestQuery, ((GeofenceStatusCheckInfo) other).requestQuery);
    }

    public final String getAddressId() {
        return this.requestQuery.getAddressId();
    }

    public final GeofenceType getGeofenceType() {
        return this.requestQuery.getGeofenceType();
    }

    public final String getPlaceId() {
        return this.requestQuery.getPlaceId();
    }

    public final GeofenceRequestQuery getRequestQuery() {
        return this.requestQuery;
    }

    public int hashCode() {
        return this.requestQuery.hashCode();
    }

    public String toString() {
        return "GeofenceStatusCheckInfo(requestQuery=" + this.requestQuery + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
