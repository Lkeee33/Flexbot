package aws.smithy.kotlin.runtime.collections;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Entry.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Entry<K, V> implements Map.Entry<K, V>, KMappedMarker {
    public final K key;
    public final V value;

    public Entry(K k2, V v2) {
        this.key = k2;
        this.value = v2;
    }

    public static Entry copy$default(Entry entry, Object obj, Object obj2, int i2, Object obj3) {
        if ((i2 & 1) != 0) {
            obj = entry.key;
        }
        if ((i2 & 2) != 0) {
            obj2 = entry.value;
        }
        entry.getClass();
        return new Entry(obj, obj2);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Entry)) {
            return false;
        }
        Entry entry = (Entry) obj;
        return Intrinsics.areEqual(this.key, entry.key) && Intrinsics.areEqual(this.value, entry.value);
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.key;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.value;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        K k2 = this.key;
        int iHashCode = (k2 == null ? 0 : k2.hashCode()) * 31;
        V v2 = this.value;
        return iHashCode + (v2 != null ? v2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(key=");
        sb.append(this.key);
        sb.append(", value=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.value, ')');
    }
}
