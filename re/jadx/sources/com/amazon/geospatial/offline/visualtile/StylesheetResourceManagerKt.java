package com.amazon.geospatial.offline.visualtile;

import java.util.Map;

/* JADX INFO: compiled from: StylesheetResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\u001a+\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u0002H\u0002H\u0002¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"incrementValue", "", "K", "", "", "key", "(Ljava/util/Map;Ljava/lang/Object;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StylesheetResourceManagerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <K> void incrementValue(Map<K, Integer> map, K k2) {
        map.put(k2, Integer.valueOf(map.getOrDefault(k2, 0).intValue() + 1));
    }
}
