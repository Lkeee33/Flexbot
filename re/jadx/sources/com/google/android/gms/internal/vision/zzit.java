package com.google.android.gms.internal.vision;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public final class zzit implements Iterator<String> {
    public Iterator<String> zzaay;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzaay.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zzaay.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
