package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgl<K> implements Iterator<Map.Entry<K, Object>> {
    public final Iterator<Map.Entry<K, Object>> zzyg;

    public zzgl(Iterator<Map.Entry<K, Object>> it) {
        this.zzyg = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzyg.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry<K, Object> next = this.zzyg.next();
        if (!(next.getValue() instanceof zzgi)) {
            return next;
        }
        zzgk zzgkVar = new zzgk();
        zzgkVar.zzyf = next;
        return zzgkVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zzyg.remove();
    }
}
