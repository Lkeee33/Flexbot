package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzib implements Iterator {
    public int pos;
    public Iterator zzaak;
    public final /* synthetic */ zzhz zzaal;

    public zzib(zzhz zzhzVar) {
        this.zzaal = zzhzVar;
        this.pos = zzhzVar.zzaaf.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.pos;
        return (i2 > 0 && i2 <= this.zzaal.zzaaf.size()) || zzgz().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (zzgz().hasNext()) {
            return (Map.Entry) zzgz().next();
        }
        List list = this.zzaal.zzaaf;
        int i2 = this.pos - 1;
        this.pos = i2;
        return (Map.Entry) list.get(i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public final Iterator zzgz() {
        if (this.zzaak == null) {
            this.zzaak = this.zzaal.zzaai.entrySet().iterator();
        }
        return this.zzaak;
    }
}
