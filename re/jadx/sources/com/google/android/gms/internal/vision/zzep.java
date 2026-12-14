package com.google.android.gms.internal.vision;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzep implements Iterator {
    public final int limit;
    public int position = 0;
    public final /* synthetic */ zzeo zzsa;

    public zzep(zzeo zzeoVar) {
        this.zzsa = zzeoVar;
        this.limit = zzeoVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.position < this.limit;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            zzeo zzeoVar = this.zzsa;
            int i2 = this.position;
            this.position = i2 + 1;
            return Byte.valueOf(zzeoVar.zzai(i2));
        } catch (IndexOutOfBoundsException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
