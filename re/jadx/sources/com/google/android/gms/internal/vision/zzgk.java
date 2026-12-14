package com.google.android.gms.internal.vision;

import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgk<K> implements Map.Entry<K, Object> {
    public Map.Entry<K, zzgi> zzyf;

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.zzyf.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.zzyf.getValue() == null) {
            return null;
        }
        return zzgi.zzfr();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzhf)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        zzgi value = this.zzyf.getValue();
        zzhf zzhfVar = value.zzyi;
        value.zzyj = null;
        value.zzyi = (zzhf) obj;
        return zzhfVar;
    }
}
