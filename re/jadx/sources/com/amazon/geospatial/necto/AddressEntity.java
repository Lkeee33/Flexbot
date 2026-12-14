package com.amazon.geospatial.necto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/necto/AddressEntity;", "", "addressID", "", "geofence", "Lcom/amazon/geospatial/necto/NectoGeofence;", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/necto/NectoGeofence;)V", "getAddressID", "()Ljava/lang/String;", "getGeofence", "()Lcom/amazon/geospatial/necto/NectoGeofence;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddressEntity {
    private final String addressID;
    private final NectoGeofence geofence;

    public AddressEntity(String str, NectoGeofence nectoGeofence) {
        this.addressID = str;
        this.geofence = nectoGeofence;
    }

    public static /* synthetic */ AddressEntity copy$default(AddressEntity addressEntity, String str, NectoGeofence nectoGeofence, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressEntity.addressID;
        }
        if ((i2 & 2) != 0) {
            nectoGeofence = addressEntity.geofence;
        }
        return addressEntity.copy(str, nectoGeofence);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressID() {
        return this.addressID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NectoGeofence getGeofence() {
        return this.geofence;
    }

    public final AddressEntity copy(String addressID, NectoGeofence geofence) {
        return new AddressEntity(addressID, geofence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressEntity)) {
            return false;
        }
        AddressEntity addressEntity = (AddressEntity) other;
        return Intrinsics.areEqual(this.addressID, addressEntity.addressID) && Intrinsics.areEqual(this.geofence, addressEntity.geofence);
    }

    public final String getAddressID() {
        return this.addressID;
    }

    public final NectoGeofence getGeofence() {
        return this.geofence;
    }

    public int hashCode() {
        String str = this.addressID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        NectoGeofence nectoGeofence = this.geofence;
        return iHashCode + (nectoGeofence != null ? nectoGeofence.hashCode() : 0);
    }

    public String toString() {
        return "AddressEntity(addressID=" + this.addressID + ", geofence=" + this.geofence + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
