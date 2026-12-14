package com.amazon.rabbit.android.map;

import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.maps.visual.model.DisplayGeofenceOptions;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapModels.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/map/GeofenceAddressPlaceInfo;", "", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "displayGeofenceOptions", "Lcom/amazon/maps/visual/model/DisplayGeofenceOptions;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/GeofenceType;Lcom/amazon/maps/visual/model/DisplayGeofenceOptions;)V", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "getGeofenceType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "getDisplayGeofenceOptions", "()Lcom/amazon/maps/visual/model/DisplayGeofenceOptions;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceAddressPlaceInfo {
    private final String addressId;
    private final DisplayGeofenceOptions displayGeofenceOptions;
    private final GeofenceType geofenceType;
    private final String placeId;

    public GeofenceAddressPlaceInfo(String addressId, String str, GeofenceType geofenceType, DisplayGeofenceOptions displayGeofenceOptions) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
        Intrinsics.checkNotNullParameter(displayGeofenceOptions, "displayGeofenceOptions");
        this.addressId = addressId;
        this.placeId = str;
        this.geofenceType = geofenceType;
        this.displayGeofenceOptions = displayGeofenceOptions;
    }

    public static /* synthetic */ GeofenceAddressPlaceInfo copy$default(GeofenceAddressPlaceInfo geofenceAddressPlaceInfo, String str, String str2, GeofenceType geofenceType, DisplayGeofenceOptions displayGeofenceOptions, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = geofenceAddressPlaceInfo.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = geofenceAddressPlaceInfo.placeId;
        }
        if ((i2 & 4) != 0) {
            geofenceType = geofenceAddressPlaceInfo.geofenceType;
        }
        if ((i2 & 8) != 0) {
            displayGeofenceOptions = geofenceAddressPlaceInfo.displayGeofenceOptions;
        }
        return geofenceAddressPlaceInfo.copy(str, str2, geofenceType, displayGeofenceOptions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeofenceType getGeofenceType() {
        return this.geofenceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DisplayGeofenceOptions getDisplayGeofenceOptions() {
        return this.displayGeofenceOptions;
    }

    public final GeofenceAddressPlaceInfo copy(String addressId, String placeId, GeofenceType geofenceType, DisplayGeofenceOptions displayGeofenceOptions) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
        Intrinsics.checkNotNullParameter(displayGeofenceOptions, "displayGeofenceOptions");
        return new GeofenceAddressPlaceInfo(addressId, placeId, geofenceType, displayGeofenceOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceAddressPlaceInfo)) {
            return false;
        }
        GeofenceAddressPlaceInfo geofenceAddressPlaceInfo = (GeofenceAddressPlaceInfo) other;
        return Intrinsics.areEqual(this.addressId, geofenceAddressPlaceInfo.addressId) && Intrinsics.areEqual(this.placeId, geofenceAddressPlaceInfo.placeId) && this.geofenceType == geofenceAddressPlaceInfo.geofenceType && Intrinsics.areEqual(this.displayGeofenceOptions, geofenceAddressPlaceInfo.displayGeofenceOptions);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final DisplayGeofenceOptions getDisplayGeofenceOptions() {
        return this.displayGeofenceOptions;
    }

    public final GeofenceType getGeofenceType() {
        return this.geofenceType;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public int hashCode() {
        int iHashCode = this.addressId.hashCode() * 31;
        String str = this.placeId;
        return this.displayGeofenceOptions.hashCode() + ((this.geofenceType.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public String toString() {
        String str = this.addressId;
        String str2 = this.placeId;
        GeofenceType geofenceType = this.geofenceType;
        DisplayGeofenceOptions displayGeofenceOptions = this.displayGeofenceOptions;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("GeofenceAddressPlaceInfo(addressId=", str, ", placeId=", str2, ", geofenceType=");
        sbM.append(geofenceType);
        sbM.append(", displayGeofenceOptions=");
        sbM.append(displayGeofenceOptions);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
