package com.amazon.rabbit.nebulasdk.dao.model;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaDeviceKeySet.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaDeviceKeySet;", "", "uniqueId", "", "keySetType", "Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;", "location", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "transporterId", "mediaKey", "secretKey", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUniqueId", "()Ljava/lang/String;", "getKeySetType", "()Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;", "getLocation", "()Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "getTransporterId", "getMediaKey", "getSecretKey", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NebulaDeviceKeySet {
    private final KeySetType keySetType;
    private final NebulaLocation location;
    private final String mediaKey;
    private final String secretKey;
    private final String transporterId;
    private final String uniqueId;

    public NebulaDeviceKeySet(String uniqueId, KeySetType keySetType, NebulaLocation location, String transporterId, String mediaKey, String secretKey) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(keySetType, "keySetType");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        this.uniqueId = uniqueId;
        this.keySetType = keySetType;
        this.location = location;
        this.transporterId = transporterId;
        this.mediaKey = mediaKey;
        this.secretKey = secretKey;
    }

    public static /* synthetic */ NebulaDeviceKeySet copy$default(NebulaDeviceKeySet nebulaDeviceKeySet, String str, KeySetType keySetType, NebulaLocation nebulaLocation, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nebulaDeviceKeySet.uniqueId;
        }
        if ((i2 & 2) != 0) {
            keySetType = nebulaDeviceKeySet.keySetType;
        }
        if ((i2 & 4) != 0) {
            nebulaLocation = nebulaDeviceKeySet.location;
        }
        if ((i2 & 8) != 0) {
            str2 = nebulaDeviceKeySet.transporterId;
        }
        if ((i2 & 16) != 0) {
            str3 = nebulaDeviceKeySet.mediaKey;
        }
        if ((i2 & 32) != 0) {
            str4 = nebulaDeviceKeySet.secretKey;
        }
        String str5 = str3;
        String str6 = str4;
        return nebulaDeviceKeySet.copy(str, keySetType, nebulaLocation, str2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final KeySetType getKeySetType() {
        return this.keySetType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NebulaLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMediaKey() {
        return this.mediaKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSecretKey() {
        return this.secretKey;
    }

    public final NebulaDeviceKeySet copy(String uniqueId, KeySetType keySetType, NebulaLocation location, String transporterId, String mediaKey, String secretKey) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(keySetType, "keySetType");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        return new NebulaDeviceKeySet(uniqueId, keySetType, location, transporterId, mediaKey, secretKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NebulaDeviceKeySet)) {
            return false;
        }
        NebulaDeviceKeySet nebulaDeviceKeySet = (NebulaDeviceKeySet) other;
        return Intrinsics.areEqual(this.uniqueId, nebulaDeviceKeySet.uniqueId) && this.keySetType == nebulaDeviceKeySet.keySetType && Intrinsics.areEqual(this.location, nebulaDeviceKeySet.location) && Intrinsics.areEqual(this.transporterId, nebulaDeviceKeySet.transporterId) && Intrinsics.areEqual(this.mediaKey, nebulaDeviceKeySet.mediaKey) && Intrinsics.areEqual(this.secretKey, nebulaDeviceKeySet.secretKey);
    }

    public final KeySetType getKeySetType() {
        return this.keySetType;
    }

    public final NebulaLocation getLocation() {
        return this.location;
    }

    public final String getMediaKey() {
        return this.mediaKey;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        return this.secretKey.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.location.hashCode() + ((this.keySetType.hashCode() + (this.uniqueId.hashCode() * 31)) * 31)) * 31, 31, this.transporterId), 31, this.mediaKey);
    }

    public String toString() {
        String str = this.uniqueId;
        KeySetType keySetType = this.keySetType;
        NebulaLocation nebulaLocation = this.location;
        String str2 = this.transporterId;
        String str3 = this.mediaKey;
        String str4 = this.secretKey;
        StringBuilder sb = new StringBuilder("NebulaDeviceKeySet(uniqueId=");
        sb.append(str);
        sb.append(", keySetType=");
        sb.append(keySetType);
        sb.append(", location=");
        sb.append(nebulaLocation);
        sb.append(", transporterId=");
        sb.append(str2);
        sb.append(", mediaKey=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str3, ", secretKey=", str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
