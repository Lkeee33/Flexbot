package com.amazon.nebulasdk.gateways.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceKeySet.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/nebulasdk/gateways/model/DeviceKeySet;", "", "transporterId", "", "uniqueId", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "mediaKey", "secretKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/nebulasdk/gateways/model/Location;Ljava/lang/String;Ljava/lang/String;)V", "getLocation", "()Lcom/amazon/nebulasdk/gateways/model/Location;", "locationId", "getLocationId", "()Ljava/lang/String;", "locationType", "Lcom/amazon/nebulasdk/gateways/model/LocationType;", "getLocationType", "()Lcom/amazon/nebulasdk/gateways/model/LocationType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceKeySet {
    private final Location location;
    public final String mediaKey;
    public final String secretKey;
    public final String transporterId;
    public final String uniqueId;

    public DeviceKeySet(String transporterId, String uniqueId, Location location, String mediaKey, String secretKey) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        this.transporterId = transporterId;
        this.uniqueId = uniqueId;
        this.location = location;
        this.mediaKey = mediaKey;
        this.secretKey = secretKey;
    }

    public static /* synthetic */ DeviceKeySet copy$default(DeviceKeySet deviceKeySet, String str, String str2, Location location, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceKeySet.transporterId;
        }
        if ((i2 & 2) != 0) {
            str2 = deviceKeySet.uniqueId;
        }
        if ((i2 & 4) != 0) {
            location = deviceKeySet.location;
        }
        if ((i2 & 8) != 0) {
            str3 = deviceKeySet.mediaKey;
        }
        if ((i2 & 16) != 0) {
            str4 = deviceKeySet.secretKey;
        }
        String str5 = str4;
        Location location2 = location;
        return deviceKeySet.copy(str, str2, location2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMediaKey() {
        return this.mediaKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSecretKey() {
        return this.secretKey;
    }

    public final DeviceKeySet copy(String transporterId, String uniqueId, Location location, String mediaKey, String secretKey) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        return new DeviceKeySet(transporterId, uniqueId, location, mediaKey, secretKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceKeySet)) {
            return false;
        }
        DeviceKeySet deviceKeySet = (DeviceKeySet) other;
        return Intrinsics.areEqual(this.transporterId, deviceKeySet.transporterId) && Intrinsics.areEqual(this.uniqueId, deviceKeySet.uniqueId) && Intrinsics.areEqual(this.location, deviceKeySet.location) && Intrinsics.areEqual(this.mediaKey, deviceKeySet.mediaKey) && Intrinsics.areEqual(this.secretKey, deviceKeySet.secretKey);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final String getLocationId() {
        return this.location.id;
    }

    public final LocationType getLocationType() {
        return this.location.type;
    }

    public int hashCode() {
        return this.secretKey.hashCode() + c$$ExternalSyntheticOutline0.m((this.location.hashCode() + c$$ExternalSyntheticOutline0.m(this.transporterId.hashCode() * 31, 31, this.uniqueId)) * 31, 31, this.mediaKey);
    }

    public String toString() {
        String str = this.transporterId;
        String str2 = this.uniqueId;
        Location location = this.location;
        String str3 = this.mediaKey;
        String str4 = this.secretKey;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DeviceKeySet(transporterId=", str, ", uniqueId=", str2, ", location=");
        sbM.append(location);
        sbM.append(", mediaKey=");
        sbM.append(str3);
        sbM.append(", secretKey=");
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
