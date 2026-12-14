package com.amazon.location.geofence;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressIdPlaceIdKey.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/location/geofence/AddressIdPlaceIdKey;", "", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddressIdPlaceIdKey {
    private final String addressId;
    private final String placeId;

    public AddressIdPlaceIdKey(String addressId, String str) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.addressId = addressId;
        this.placeId = str;
    }

    public static /* synthetic */ AddressIdPlaceIdKey copy$default(AddressIdPlaceIdKey addressIdPlaceIdKey, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressIdPlaceIdKey.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = addressIdPlaceIdKey.placeId;
        }
        return addressIdPlaceIdKey.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    public final AddressIdPlaceIdKey copy(String addressId, String placeId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        return new AddressIdPlaceIdKey(addressId, placeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressIdPlaceIdKey)) {
            return false;
        }
        AddressIdPlaceIdKey addressIdPlaceIdKey = (AddressIdPlaceIdKey) other;
        return Intrinsics.areEqual(this.addressId, addressIdPlaceIdKey.addressId) && Intrinsics.areEqual(this.placeId, addressIdPlaceIdKey.placeId);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public int hashCode() {
        int iHashCode = this.addressId.hashCode() * 31;
        String str = this.placeId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("AddressIdPlaceIdKey(addressId=", this.addressId, ", placeId=", this.placeId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
