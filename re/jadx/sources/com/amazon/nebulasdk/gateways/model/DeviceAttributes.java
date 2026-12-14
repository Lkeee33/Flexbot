package com.amazon.nebulasdk.gateways.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAttributes.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "attributesMap", "", "", "<init>", "(Lcom/amazon/nebulasdk/gateways/model/Location;Ljava/util/Map;)V", "locationId", "getLocationId", "()Ljava/lang/String;", "locationType", "Lcom/amazon/nebulasdk/gateways/model/LocationType;", "getLocationType", "()Lcom/amazon/nebulasdk/gateways/model/LocationType;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceAttributes {
    public final Map<String, String> attributesMap;
    public final Location location;

    public DeviceAttributes(Location location, Map<String, String> attributesMap) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(attributesMap, "attributesMap");
        this.location = location;
        this.attributesMap = attributesMap;
    }

    public final String getLocationId() {
        return this.location.id;
    }

    public final LocationType getLocationType() {
        return this.location.type;
    }
}
