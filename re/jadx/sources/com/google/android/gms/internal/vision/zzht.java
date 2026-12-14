package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public final class zzht<E> extends zzef<E> {
    private static final zzht<Object> zzzz;
    public final ArrayList zzym;

    static {
        zzht<Object> zzhtVar = new zzht<>();
        zzzz = zzhtVar;
        zzhtVar.zzrl = false;
    }

    public zzht() {
        this(new ArrayList(10));
    }

    public zzht(ArrayList arrayList) {
        this.zzym = arrayList;
    }

    public static <E> zzht<E> zzgm() {
        return (zzht<E>) zzzz;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final void add(int i2, E e2) {
        zzcj();
        this.zzym.add(i2, e2);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        return (E) this.zzym.get(i2);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final E remove(int i2) {
        zzcj();
        E e2 = (E) this.zzym.remove(i2);
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final E set(int i2, E e2) {
        zzcj();
        E e3 = (E) this.zzym.set(i2, e2);
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzym.size();
    }

    @Override // com.google.android.gms.internal.vision.zzge
    public final zzge zzah(int i2) {
        ArrayList arrayList = this.zzym;
        if (i2 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i2);
        arrayList2.addAll(arrayList);
        return new zzht(arrayList2);
    }
}
