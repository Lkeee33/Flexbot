package com.amazon.location.model.geofence;

import com.amazon.location.interfaces.geofence.GeofenceListener;
import com.amazon.location.interfaces.geofence.GeofenceStatusListener;
import com.amazon.location.model.geofence.parameters.GeofenceRequestQuery;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscribeGeofenceInfo.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB;\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u000bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006%"}, d2 = {"Lcom/amazon/location/model/geofence/SubscribeGeofenceInfo;", "", "requestQuery", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "listener", "Lcom/amazon/location/interfaces/geofence/GeofenceListener;", "geofenceStatusListener", "Lcom/amazon/location/interfaces/geofence/GeofenceStatusListener;", "<init>", "(Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;Lcom/amazon/location/interfaces/geofence/GeofenceListener;Lcom/amazon/location/interfaces/geofence/GeofenceStatusListener;)V", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/interfaces/geofence/GeofenceListener;Lcom/amazon/location/model/geofence/GeofenceType;Lcom/amazon/location/interfaces/geofence/GeofenceStatusListener;)V", "getRequestQuery", "()Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "getListener", "()Lcom/amazon/location/interfaces/geofence/GeofenceListener;", "getGeofenceStatusListener", "()Lcom/amazon/location/interfaces/geofence/GeofenceStatusListener;", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "getGeofenceType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscribeGeofenceInfo {
    private final GeofenceStatusListener geofenceStatusListener;
    private final GeofenceListener listener;
    private final GeofenceRequestQuery requestQuery;

    public SubscribeGeofenceInfo(GeofenceRequestQuery requestQuery, GeofenceListener geofenceListener, GeofenceStatusListener geofenceStatusListener) {
        Intrinsics.checkNotNullParameter(requestQuery, "requestQuery");
        this.requestQuery = requestQuery;
        this.listener = geofenceListener;
        this.geofenceStatusListener = geofenceStatusListener;
    }

    public /* synthetic */ SubscribeGeofenceInfo(GeofenceRequestQuery geofenceRequestQuery, GeofenceListener geofenceListener, GeofenceStatusListener geofenceStatusListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(geofenceRequestQuery, (i2 & 2) != 0 ? null : geofenceListener, (i2 & 4) != 0 ? null : geofenceStatusListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubscribeGeofenceInfo(String addressId, String str, GeofenceListener geofenceListener, GeofenceType geofenceType, GeofenceStatusListener geofenceStatusListener) {
        this(GeofenceRequestQuery.Companion.from$default(GeofenceRequestQuery.INSTANCE, addressId, str, geofenceType, null, 8, null), geofenceListener, geofenceStatusListener);
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
    }

    public /* synthetic */ SubscribeGeofenceInfo(String str, String str2, GeofenceListener geofenceListener, GeofenceType geofenceType, GeofenceStatusListener geofenceStatusListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : geofenceListener, geofenceType, (i2 & 16) != 0 ? null : geofenceStatusListener);
    }

    public static /* synthetic */ SubscribeGeofenceInfo copy$default(SubscribeGeofenceInfo subscribeGeofenceInfo, GeofenceRequestQuery geofenceRequestQuery, GeofenceListener geofenceListener, GeofenceStatusListener geofenceStatusListener, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geofenceRequestQuery = subscribeGeofenceInfo.requestQuery;
        }
        if ((i2 & 2) != 0) {
            geofenceListener = subscribeGeofenceInfo.listener;
        }
        if ((i2 & 4) != 0) {
            geofenceStatusListener = subscribeGeofenceInfo.geofenceStatusListener;
        }
        return subscribeGeofenceInfo.copy(geofenceRequestQuery, geofenceListener, geofenceStatusListener);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeofenceRequestQuery getRequestQuery() {
        return this.requestQuery;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeofenceListener getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeofenceStatusListener getGeofenceStatusListener() {
        return this.geofenceStatusListener;
    }

    public final SubscribeGeofenceInfo copy(GeofenceRequestQuery requestQuery, GeofenceListener listener, GeofenceStatusListener geofenceStatusListener) {
        Intrinsics.checkNotNullParameter(requestQuery, "requestQuery");
        return new SubscribeGeofenceInfo(requestQuery, listener, geofenceStatusListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscribeGeofenceInfo)) {
            return false;
        }
        SubscribeGeofenceInfo subscribeGeofenceInfo = (SubscribeGeofenceInfo) other;
        return Intrinsics.areEqual(this.requestQuery, subscribeGeofenceInfo.requestQuery) && Intrinsics.areEqual(this.listener, subscribeGeofenceInfo.listener) && Intrinsics.areEqual(this.geofenceStatusListener, subscribeGeofenceInfo.geofenceStatusListener);
    }

    public final String getAddressId() {
        return this.requestQuery.getAddressId();
    }

    public final GeofenceStatusListener getGeofenceStatusListener() {
        return this.geofenceStatusListener;
    }

    public final GeofenceType getGeofenceType() {
        return this.requestQuery.getGeofenceType();
    }

    public final GeofenceListener getListener() {
        return this.listener;
    }

    public final String getPlaceId() {
        return this.requestQuery.getPlaceId();
    }

    public final GeofenceRequestQuery getRequestQuery() {
        return this.requestQuery;
    }

    public int hashCode() {
        int iHashCode = this.requestQuery.hashCode() * 31;
        GeofenceListener geofenceListener = this.listener;
        int iHashCode2 = (iHashCode + (geofenceListener == null ? 0 : geofenceListener.hashCode())) * 31;
        GeofenceStatusListener geofenceStatusListener = this.geofenceStatusListener;
        return iHashCode2 + (geofenceStatusListener != null ? geofenceStatusListener.hashCode() : 0);
    }

    public String toString() {
        return "SubscribeGeofenceInfo(requestQuery=" + this.requestQuery + ", listener=" + this.listener + ", geofenceStatusListener=" + this.geofenceStatusListener + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
