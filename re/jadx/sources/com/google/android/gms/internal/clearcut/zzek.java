package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzek implements Iterator {
    public int pos;
    public Iterator zzor;
    public final /* synthetic */ zzei zzos;

    public zzek(zzei zzeiVar) {
        this.zzos = zzeiVar;
        this.pos = zzeiVar.zzom.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.pos;
        return (i2 > 0 && i2 <= this.zzos.zzom.size()) || zzdw().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Object next;
        if (zzdw().hasNext()) {
            next = zzdw().next();
        } else {
            List list = this.zzos.zzom;
            int i2 = this.pos - 1;
            this.pos = i2;
            next = list.get(i2);
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public final Iterator zzdw() {
        if (this.zzor == null) {
            this.zzor = this.zzos.zzop.entrySet().iterator();
        }
        return this.zzor;
    }
}
