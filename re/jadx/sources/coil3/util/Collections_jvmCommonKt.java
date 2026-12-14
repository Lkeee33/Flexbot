package coil3.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: collections.jvmCommon.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Collections_jvmCommonKt {
    public static final <K, V> Map<K, V> LruMutableMap(int i2, float f2) {
        return new LinkedHashMap(i2, f2, true);
    }

    public static /* synthetic */ Map LruMutableMap$default(int i2, float f2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            f2 = 0.75f;
        }
        return LruMutableMap(i2, f2);
    }

    public static final <T> List<T> toImmutableList(List<? extends T> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(CollectionsKt___CollectionsKt.first((List) list));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final <K, V> Map<K, V> toImmutableMap(Map<K, ? extends V> map) {
        int size = map.size();
        if (size == 0) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.first(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
