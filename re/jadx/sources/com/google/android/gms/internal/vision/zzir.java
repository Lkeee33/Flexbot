package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class zzir extends AbstractList<String> implements zzgo, RandomAccess {
    public final zzgn zzaau;

    public zzir(zzgn zzgnVar) {
        this.zzaau = zzgnVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        return (String) this.zzaau.get(i2);
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final Object getRaw(int i2) {
        return this.zzaau.zzym.get(i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        zzit zzitVar = new zzit();
        zzitVar.zzaay = this.zzaau.iterator();
        return zzitVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i2) {
        zzis zzisVar = new zzis();
        zzisVar.zzaav = this.zzaau.listIterator(i2);
        return zzisVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzaau.size();
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final void zzc(zzeo zzeoVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final List<?> zzft() {
        return Collections.unmodifiableList(this.zzaau.zzym);
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final zzgo zzfu() {
        return this;
    }
}
