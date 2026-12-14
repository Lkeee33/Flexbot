package com.amazon.rabbit.remoteconfig.evaluator;

import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextAliases.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\b\u0003\u001a$\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a(\u0010\u0003\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¨\u0006\b"}, d2 = {"withAliases", "", "", "putIfAbsent", "", "", "key", "value", "appconfig-impl.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContextAliasesKt {
    private static final void putIfAbsent(Map<String, String> map, String str, String str2) {
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, str2);
    }

    public static final Map<String, String> withAliases(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.putAll(map);
        String str = map.get("isoCountryCode");
        if (str != null) {
        }
        String str2 = map.get(ShipperContainerMessagePayload.SERVICE_AREA_ID);
        if (str2 != null) {
            mapCreateMapBuilder.putIfAbsent("stationId", str2);
        }
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }
}
