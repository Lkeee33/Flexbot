package com.amazon.rabbit.android.data.swa;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupTransportRequestInformation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/data/swa/ShipperPickupTransportRequestInformation;", "", "shipperPickupIdentifier", "", "pickupType", "Lcom/amazon/rabbit/android/data/swa/PickupType;", EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, "sellerFriendlyName", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/swa/PickupType;Ljava/lang/String;Ljava/lang/String;)V", "getShipperPickupIdentifier", "()Ljava/lang/String;", "getPickupType", "()Lcom/amazon/rabbit/android/data/swa/PickupType;", "getStationCode", "getSellerFriendlyName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShipperPickupTransportRequestInformation {
    private final PickupType pickupType;
    private final String sellerFriendlyName;
    private final String shipperPickupIdentifier;
    private final String stationCode;

    public ShipperPickupTransportRequestInformation() {
        this(null, null, null, null, 15, null);
    }

    public ShipperPickupTransportRequestInformation(String str, PickupType pickupType, String str2, String str3) {
        this.shipperPickupIdentifier = str;
        this.pickupType = pickupType;
        this.stationCode = str2;
        this.sellerFriendlyName = str3;
    }

    public /* synthetic */ ShipperPickupTransportRequestInformation(String str, PickupType pickupType, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : pickupType, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ ShipperPickupTransportRequestInformation copy$default(ShipperPickupTransportRequestInformation shipperPickupTransportRequestInformation, String str, PickupType pickupType, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shipperPickupTransportRequestInformation.shipperPickupIdentifier;
        }
        if ((i2 & 2) != 0) {
            pickupType = shipperPickupTransportRequestInformation.pickupType;
        }
        if ((i2 & 4) != 0) {
            str2 = shipperPickupTransportRequestInformation.stationCode;
        }
        if ((i2 & 8) != 0) {
            str3 = shipperPickupTransportRequestInformation.sellerFriendlyName;
        }
        return shipperPickupTransportRequestInformation.copy(str, pickupType, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShipperPickupIdentifier() {
        return this.shipperPickupIdentifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PickupType getPickupType() {
        return this.pickupType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStationCode() {
        return this.stationCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSellerFriendlyName() {
        return this.sellerFriendlyName;
    }

    public final ShipperPickupTransportRequestInformation copy(String shipperPickupIdentifier, PickupType pickupType, String stationCode, String sellerFriendlyName) {
        return new ShipperPickupTransportRequestInformation(shipperPickupIdentifier, pickupType, stationCode, sellerFriendlyName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipperPickupTransportRequestInformation)) {
            return false;
        }
        ShipperPickupTransportRequestInformation shipperPickupTransportRequestInformation = (ShipperPickupTransportRequestInformation) other;
        return Intrinsics.areEqual(this.shipperPickupIdentifier, shipperPickupTransportRequestInformation.shipperPickupIdentifier) && Intrinsics.areEqual(this.pickupType, shipperPickupTransportRequestInformation.pickupType) && Intrinsics.areEqual(this.stationCode, shipperPickupTransportRequestInformation.stationCode) && Intrinsics.areEqual(this.sellerFriendlyName, shipperPickupTransportRequestInformation.sellerFriendlyName);
    }

    public final PickupType getPickupType() {
        return this.pickupType;
    }

    public final String getSellerFriendlyName() {
        return this.sellerFriendlyName;
    }

    public final String getShipperPickupIdentifier() {
        return this.shipperPickupIdentifier;
    }

    public final String getStationCode() {
        return this.stationCode;
    }

    public int hashCode() {
        String str = this.shipperPickupIdentifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PickupType pickupType = this.pickupType;
        int iHashCode2 = (iHashCode + (pickupType == null ? 0 : pickupType.hashCode())) * 31;
        String str2 = this.stationCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sellerFriendlyName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.shipperPickupIdentifier;
        PickupType pickupType = this.pickupType;
        String str2 = this.stationCode;
        String str3 = this.sellerFriendlyName;
        StringBuilder sb = new StringBuilder("ShipperPickupTransportRequestInformation(shipperPickupIdentifier=");
        sb.append(str);
        sb.append(", pickupType=");
        sb.append(pickupType);
        sb.append(", stationCode=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", sellerFriendlyName=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
