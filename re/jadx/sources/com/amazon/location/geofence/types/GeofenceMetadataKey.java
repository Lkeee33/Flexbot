package com.amazon.location.geofence.types;

import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceMetadataKey.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/location/geofence/types/GeofenceMetadataKey;", "", "addressID", "", "placeID", "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/GeofenceType;)V", "getAddressID", "()Ljava/lang/String;", "getPlaceID", "getGeofenceType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceMetadataKey {
    private final String addressID;
    private final GeofenceType geofenceType;
    private final String placeID;

    public GeofenceMetadataKey(String addressID, String str, GeofenceType geofenceType) {
        Intrinsics.checkNotNullParameter(addressID, "addressID");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
        this.addressID = addressID;
        this.placeID = str;
        this.geofenceType = geofenceType;
    }

    public static /* synthetic */ GeofenceMetadataKey copy$default(GeofenceMetadataKey geofenceMetadataKey, String str, String str2, GeofenceType geofenceType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = geofenceMetadataKey.addressID;
        }
        if ((i2 & 2) != 0) {
            str2 = geofenceMetadataKey.placeID;
        }
        if ((i2 & 4) != 0) {
            geofenceType = geofenceMetadataKey.geofenceType;
        }
        return geofenceMetadataKey.copy(str, str2, geofenceType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressID() {
        return this.addressID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlaceID() {
        return this.placeID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeofenceType getGeofenceType() {
        return this.geofenceType;
    }

    public final GeofenceMetadataKey copy(String addressID, String placeID, GeofenceType geofenceType) {
        Intrinsics.checkNotNullParameter(addressID, "addressID");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
        return new GeofenceMetadataKey(addressID, placeID, geofenceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceMetadataKey)) {
            return false;
        }
        GeofenceMetadataKey geofenceMetadataKey = (GeofenceMetadataKey) other;
        return Intrinsics.areEqual(this.addressID, geofenceMetadataKey.addressID) && Intrinsics.areEqual(this.placeID, geofenceMetadataKey.placeID) && this.geofenceType == geofenceMetadataKey.geofenceType;
    }

    public final String getAddressID() {
        return this.addressID;
    }

    public final GeofenceType getGeofenceType() {
        return this.geofenceType;
    }

    public final String getPlaceID() {
        return this.placeID;
    }

    public int hashCode() {
        int iHashCode = this.addressID.hashCode() * 31;
        String str = this.placeID;
        return this.geofenceType.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.addressID;
        String str2 = this.placeID;
        GeofenceType geofenceType = this.geofenceType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("GeofenceMetadataKey(addressID=", str, ", placeID=", str2, ", geofenceType=");
        sbM.append(geofenceType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
