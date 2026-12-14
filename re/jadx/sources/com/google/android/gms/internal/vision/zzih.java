package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzih implements Iterator {
    public int pos = -1;
    public Iterator zzaak;
    public final /* synthetic */ zzhz zzaal;
    public boolean zzaap;

    public zzih(zzhz zzhzVar) {
        this.zzaal = zzhzVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.pos + 1;
        zzhz zzhzVar = this.zzaal;
        return i2 < zzhzVar.zzaaf.size() || (!zzhzVar.zzaag.isEmpty() && zzgz().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.zzaap = true;
        int i2 = this.pos + 1;
        this.pos = i2;
        zzhz zzhzVar = this.zzaal;
        return i2 < zzhzVar.zzaaf.size() ? (Map.Entry) zzhzVar.zzaaf.get(this.pos) : (Map.Entry) zzgz().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzaap) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzaap = false;
        zzhz zzhzVar = this.zzaal;
        zzhzVar.zzgx();
        if (this.pos >= zzhzVar.zzaaf.size()) {
            zzgz().remove();
            return;
        }
        int i2 = this.pos;
        this.pos = i2 - 1;
        zzhzVar.zzbq(i2);
    }

    public final Iterator zzgz() {
        if (this.zzaak == null) {
            this.zzaak = this.zzaal.zzaag.entrySet().iterator();
        }
        return this.zzaak;
    }
}
