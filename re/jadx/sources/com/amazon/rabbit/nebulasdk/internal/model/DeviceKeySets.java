package com.amazon.rabbit.nebulasdk.internal.model;

import a.c$$ExternalSyntheticOutline0;
import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.nebulasdk.dao.model.KeySetType;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocationType;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceKeySets.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/internal/model/DeviceKeySets;", "", "uniqueId", "", "locationId", "locationType", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "transporterId", "mediaKey", "secretKey", "keySetType", "Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;)V", "getUniqueId", "()Ljava/lang/String;", "getLocationId", "getLocationType", "()Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "getTransporterId", "getMediaKey", "getSecretKey", "getKeySetType", "()Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "nebula-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceKeySets {
    private final KeySetType keySetType;
    private final String locationId;
    private final NebulaLocationType locationType;
    private final String mediaKey;
    private final String secretKey;
    private final String transporterId;
    private final String uniqueId;

    /* JADX INFO: compiled from: DeviceKeySets.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/internal/model/DeviceKeySets$Adapter;", "", "locationTypeAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "", "keySetTypeAdapter", "Lcom/amazon/rabbit/nebulasdk/dao/model/KeySetType;", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getLocationTypeAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getKeySetTypeAdapter", "nebula-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<KeySetType, String> keySetTypeAdapter;
        private final ColumnAdapter<NebulaLocationType, String> locationTypeAdapter;

        public Adapter(ColumnAdapter<NebulaLocationType, String> locationTypeAdapter, ColumnAdapter<KeySetType, String> keySetTypeAdapter) {
            Intrinsics.checkNotNullParameter(locationTypeAdapter, "locationTypeAdapter");
            Intrinsics.checkNotNullParameter(keySetTypeAdapter, "keySetTypeAdapter");
            this.locationTypeAdapter = locationTypeAdapter;
            this.keySetTypeAdapter = keySetTypeAdapter;
        }

        public final ColumnAdapter<KeySetType, String> getKeySetTypeAdapter() {
            return this.keySetTypeAdapter;
        }

        public final ColumnAdapter<NebulaLocationType, String> getLocationTypeAdapter() {
            return this.locationTypeAdapter;
        }
    }

    public DeviceKeySets(String uniqueId, String locationId, NebulaLocationType locationType, String transporterId, String mediaKey, String secretKey, KeySetType keySetType) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(keySetType, "keySetType");
        this.uniqueId = uniqueId;
        this.locationId = locationId;
        this.locationType = locationType;
        this.transporterId = transporterId;
        this.mediaKey = mediaKey;
        this.secretKey = secretKey;
        this.keySetType = keySetType;
    }

    public static /* synthetic */ DeviceKeySets copy$default(DeviceKeySets deviceKeySets, String str, String str2, NebulaLocationType nebulaLocationType, String str3, String str4, String str5, KeySetType keySetType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceKeySets.uniqueId;
        }
        if ((i2 & 2) != 0) {
            str2 = deviceKeySets.locationId;
        }
        if ((i2 & 4) != 0) {
            nebulaLocationType = deviceKeySets.locationType;
        }
        if ((i2 & 8) != 0) {
            str3 = deviceKeySets.transporterId;
        }
        if ((i2 & 16) != 0) {
            str4 = deviceKeySets.mediaKey;
        }
        if ((i2 & 32) != 0) {
            str5 = deviceKeySets.secretKey;
        }
        if ((i2 & 64) != 0) {
            keySetType = deviceKeySets.keySetType;
        }
        String str6 = str5;
        KeySetType keySetType2 = keySetType;
        String str7 = str4;
        NebulaLocationType nebulaLocationType2 = nebulaLocationType;
        return deviceKeySets.copy(str, str2, nebulaLocationType2, str3, str7, str6, keySetType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NebulaLocationType getLocationType() {
        return this.locationType;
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

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final KeySetType getKeySetType() {
        return this.keySetType;
    }

    public final DeviceKeySets copy(String uniqueId, String locationId, NebulaLocationType locationType, String transporterId, String mediaKey, String secretKey, KeySetType keySetType) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(mediaKey, "mediaKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(keySetType, "keySetType");
        return new DeviceKeySets(uniqueId, locationId, locationType, transporterId, mediaKey, secretKey, keySetType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceKeySets)) {
            return false;
        }
        DeviceKeySets deviceKeySets = (DeviceKeySets) other;
        return Intrinsics.areEqual(this.uniqueId, deviceKeySets.uniqueId) && Intrinsics.areEqual(this.locationId, deviceKeySets.locationId) && this.locationType == deviceKeySets.locationType && Intrinsics.areEqual(this.transporterId, deviceKeySets.transporterId) && Intrinsics.areEqual(this.mediaKey, deviceKeySets.mediaKey) && Intrinsics.areEqual(this.secretKey, deviceKeySets.secretKey) && this.keySetType == deviceKeySets.keySetType;
    }

    public final KeySetType getKeySetType() {
        return this.keySetType;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final NebulaLocationType getLocationType() {
        return this.locationType;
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
        return this.keySetType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.locationType.hashCode() + c$$ExternalSyntheticOutline0.m(this.uniqueId.hashCode() * 31, 31, this.locationId)) * 31, 31, this.transporterId), 31, this.mediaKey), 31, this.secretKey);
    }

    public String toString() {
        String str = this.uniqueId;
        String str2 = this.locationId;
        NebulaLocationType nebulaLocationType = this.locationType;
        String str3 = this.transporterId;
        String str4 = this.mediaKey;
        String str5 = this.secretKey;
        KeySetType keySetType = this.keySetType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DeviceKeySets(uniqueId=", str, ", locationId=", str2, ", locationType=");
        sbM.append(nebulaLocationType);
        sbM.append(", transporterId=");
        sbM.append(str3);
        sbM.append(", mediaKey=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", secretKey=", str5, ", keySetType=");
        sbM.append(keySetType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
