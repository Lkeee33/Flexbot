package com.google.android.gms.internal.clearcut;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzct<K> implements Map.Entry<K, Object> {
    public Map.Entry<K, zzcr> zzll;

    public zzct() {
        throw null;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.zzll.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.zzll.getValue() == null) {
            return null;
        }
        return zzcr.zzbr();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzdo)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        zzcr value = this.zzll.getValue();
        zzdo zzdoVar = value.zzlo;
        value.zzlp = null;
        value.zzlo = (zzdo) obj;
        return zzdoVar;
    }
}
