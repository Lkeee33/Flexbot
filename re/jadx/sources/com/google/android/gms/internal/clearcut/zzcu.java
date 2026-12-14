package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzcu<K> implements Iterator<Map.Entry<K, Object>> {
    public final Iterator<Map.Entry<K, Object>> zzlm;

    public zzcu(Iterator<Map.Entry<K, Object>> it) {
        this.zzlm = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzlm.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry<K, Object> next = this.zzlm.next();
        if (!(next.getValue() instanceof zzcr)) {
            return next;
        }
        zzct zzctVar = new zzct();
        zzctVar.zzll = next;
        return zzctVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zzlm.remove();
    }
}
