package com.google.android.gms.internal.vision;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgz<K, V> extends LinkedHashMap<K, V> {
    private static final zzgz zzyy;
    public boolean zzrl = true;

    static {
        zzgz zzgzVar = new zzgz();
        zzyy = zzgzVar;
        zzgzVar.zzrl = false;
    }

    private zzgz() {
    }

    public static <K, V> zzgz<K, V> zzfy() {
        return zzyy;
    }

    private static int zzi(Object obj) {
        if (obj instanceof byte[]) {
            return zzga.hashCode((byte[]) obj);
        }
        if (obj instanceof zzgb) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzga();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean z2;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this == map) {
                z2 = true;
            } else {
                if (size() == map.size()) {
                    Iterator<Map.Entry<K, V>> it = entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry<K, V> next = it.next();
                            if (map.containsKey(next.getKey())) {
                                V value = next.getValue();
                                Object obj2 = map.get(next.getKey());
                                if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                                }
                            }
                        } else {
                            z2 = true;
                        }
                    }
                }
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iZzi = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iZzi += zzi(entry.getValue()) ^ zzi(entry.getKey());
        }
        return iZzi;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k2, V v2) {
        zzga();
        zzga.checkNotNull(k2);
        zzga.checkNotNull(v2);
        return (V) super.put(k2, v2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        zzga();
        for (K k2 : map.keySet()) {
            zzga.checkNotNull(k2);
            zzga.checkNotNull(map.get(k2));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        zzga();
        return (V) super.remove(obj);
    }

    public final zzgz<K, V> zzfz() {
        if (isEmpty()) {
            return new zzgz<>();
        }
        zzgz<K, V> zzgzVar = new zzgz<>(this);
        zzgzVar.zzrl = true;
        return zzgzVar;
    }

    public final void zzga() {
        if (!this.zzrl) {
            throw new UnsupportedOperationException();
        }
    }
}
