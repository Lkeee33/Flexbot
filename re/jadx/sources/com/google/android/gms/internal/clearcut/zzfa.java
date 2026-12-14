package com.google.android.gms.internal.clearcut;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes8.dex */
public final class zzfa extends AbstractList<String> implements zzcx, RandomAccess {
    public final zzcw zzpb;

    public zzfa(zzcw zzcwVar) {
        this.zzpb = zzcwVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        return (String) this.zzpb.get(i2);
    }

    @Override // com.google.android.gms.internal.clearcut.zzcx
    public final Object getRaw(int i2) {
        return this.zzpb.zzls.get(i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        zzfc zzfcVar = new zzfc();
        zzfcVar.zzpf = this.zzpb.iterator();
        return zzfcVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i2) {
        zzfb zzfbVar = new zzfb();
        zzfbVar.zzpc = this.zzpb.listIterator(i2);
        return zzfbVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzpb.size();
    }

    @Override // com.google.android.gms.internal.clearcut.zzcx
    public final List<?> zzbt() {
        return Collections.unmodifiableList(this.zzpb.zzls);
    }

    @Override // com.google.android.gms.internal.clearcut.zzcx
    public final zzcx zzbu() {
        return this;
    }
}
