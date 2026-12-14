package aws.smithy.kotlin.runtime.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: MutableMultiMap.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface MutableMultiMap<K, V> extends Map<K, List<V>>, KMutableMap {
    static boolean access$contains$jd(MutableMultiMap mutableMultiMap, Object obj, Object obj2) {
        List<V> list = mutableMultiMap.get(obj);
        if (list != null) {
            return list.contains(obj2);
        }
        return false;
    }

    boolean add(Object obj, String str);

    /* JADX WARN: Multi-variable type inference failed */
    default void addAll(Map<K, ? extends List<? extends V>> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Iterator<T> it = other.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            addAll(entry.getKey(), (List) entry.getValue());
        }
    }

    boolean addAll(K k2, Collection<? extends V> collection);

    Sequence<Map.Entry<K, V>> getEntryValues();

    @Override // java.util.Map
    default List<V> put(K k2, V v2) {
        return (List) put((Object) k2, CollectionsKt__CollectionsKt.mutableListOf(v2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    default MultiMap<K, V> toMultiMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(size()));
        Iterator<T> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt___CollectionsKt.toList((List) entry.getValue()));
        }
        return new SimpleMultiMap(MapsKt__MapsKt.toMap(linkedHashMap));
    }
}
