package org.apache.commons.math3.util;

import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes20.dex */
public final class Pair<K, V> {
    public final K key;
    public final V value;

    public Pair(K k2, V v2) {
        this.key = k2;
        this.value = v2;
    }

    public static <K, V> Pair<K, V> create(K k2, V v2) {
        return new Pair<>(k2, v2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        V v2 = pair.value;
        K k2 = pair.key;
        K k3 = this.key;
        if (k3 != null ? k3.equals(k2) : k2 == null) {
            V v3 = this.value;
            if (v3 != null ? v3.equals(v2) : v2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        K k2 = this.key;
        int iHashCode = k2 == null ? 0 : k2.hashCode();
        V v2 = this.value;
        int iHashCode2 = v2 != null ? v2.hashCode() : 0;
        return (iHashCode2 >>> 16) ^ ((iHashCode * 37) + iHashCode2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.key);
        sb.append(", ");
        return AutoValue_Config_Option$$ExternalSyntheticOutline0.m(sb, this.value, "]");
    }
}
