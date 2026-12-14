package aws.smithy.kotlin.runtime.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* JADX INFO: compiled from: MutableMultiMap.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SimpleMutableMultiMap<K, V> implements Map<K, List<V>>, MutableMultiMap<K, V>, KMutableMap {
    public final LinkedHashMap delegate;

    public SimpleMutableMultiMap(LinkedHashMap delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // aws.smithy.kotlin.runtime.collections.MutableMultiMap
    public final boolean add(Object obj, String str) {
        Object arrayList = get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            put((Object) str, arrayList);
        }
        return ((List) arrayList).add(obj);
    }

    @Override // aws.smithy.kotlin.runtime.collections.MutableMultiMap
    public final boolean addAll(K k2, Collection<? extends V> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        Object arrayList = get(k2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            put((Object) k2, arrayList);
        }
        return ((List) arrayList).addAll(values);
    }

    @Override // java.util.Map
    public final void clear() {
        this.delegate.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.delegate.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!TypeIntrinsics.isMutableList(obj)) {
            return false;
        }
        List value = (List) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        return this.delegate.containsValue(value);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, List<V>>> entrySet() {
        return this.delegate.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SimpleMutableMultiMap.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.delegate, ((SimpleMutableMultiMap) obj).delegate);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return (List) this.delegate.get(obj);
    }

    @Override // aws.smithy.kotlin.runtime.collections.MutableMultiMap
    public final Sequence<Map.Entry<K, V>> getEntryValues() {
        return SequencesKt__SequenceBuilderKt.sequence(new SimpleMutableMultiMap$entryValues$1(this, null));
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return this.delegate.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        List value = (List) obj2;
        Intrinsics.checkNotNullParameter(value, "value");
        return (List) this.delegate.put(obj, value);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends List<V>> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.delegate.putAll(from);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return (List) this.delegate.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.delegate.size();
    }

    public final String toString() {
        return this.delegate.toString();
    }

    @Override // java.util.Map
    public final Collection<List<V>> values() {
        return this.delegate.values();
    }
}
