package com.amazon.rabbit.nebulasdk.dao.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaDeviceAttributes.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaDeviceAttributes;", "", "location", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "attributesMap", "", "<init>", "(Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;Ljava/lang/String;Ljava/util/Map;)V", "getLocation", "()Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "getAccessPointId", "()Ljava/lang/String;", "getAttributesMap", "()Ljava/util/Map;", "locationId", "getLocationId", "locationType", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "getLocationType", "()Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NebulaDeviceAttributes {
    private final String accessPointId;
    private final Map<String, String> attributesMap;
    private final NebulaLocation location;

    public NebulaDeviceAttributes(NebulaLocation location, String accessPointId, Map<String, String> attributesMap) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(attributesMap, "attributesMap");
        this.location = location;
        this.accessPointId = accessPointId;
        this.attributesMap = attributesMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NebulaDeviceAttributes copy$default(NebulaDeviceAttributes nebulaDeviceAttributes, NebulaLocation nebulaLocation, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nebulaLocation = nebulaDeviceAttributes.location;
        }
        if ((i2 & 2) != 0) {
            str = nebulaDeviceAttributes.accessPointId;
        }
        if ((i2 & 4) != 0) {
            map = nebulaDeviceAttributes.attributesMap;
        }
        return nebulaDeviceAttributes.copy(nebulaLocation, str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NebulaLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final Map<String, String> component3() {
        return this.attributesMap;
    }

    public final NebulaDeviceAttributes copy(NebulaLocation location, String accessPointId, Map<String, String> attributesMap) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(attributesMap, "attributesMap");
        return new NebulaDeviceAttributes(location, accessPointId, attributesMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NebulaDeviceAttributes)) {
            return false;
        }
        NebulaDeviceAttributes nebulaDeviceAttributes = (NebulaDeviceAttributes) other;
        return Intrinsics.areEqual(this.location, nebulaDeviceAttributes.location) && Intrinsics.areEqual(this.accessPointId, nebulaDeviceAttributes.accessPointId) && Intrinsics.areEqual(this.attributesMap, nebulaDeviceAttributes.attributesMap);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final Map<String, String> getAttributesMap() {
        return this.attributesMap;
    }

    public final NebulaLocation getLocation() {
        return this.location;
    }

    public final String getLocationId() {
        return this.location.getId();
    }

    public final NebulaLocationType getLocationType() {
        return this.location.getType();
    }

    public int hashCode() {
        return this.attributesMap.hashCode() + c$$ExternalSyntheticOutline0.m(this.location.hashCode() * 31, 31, this.accessPointId);
    }

    public String toString() {
        NebulaLocation nebulaLocation = this.location;
        String str = this.accessPointId;
        Map<String, String> map = this.attributesMap;
        StringBuilder sb = new StringBuilder("NebulaDeviceAttributes(location=");
        sb.append(nebulaLocation);
        sb.append(", accessPointId=");
        sb.append(str);
        sb.append(", attributesMap=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sb);
    }
}
