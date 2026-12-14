package com.google.android.gms.internal.clearcut;

import java.util.AbstractList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class zzeb<E> extends zzav<E> {
    private static final zzeb<Object> zznf;
    public final ArrayList zzls;

    static {
        zzeb<Object> zzebVar = new zzeb<>();
        zznf = zzebVar;
        zzebVar.zzfa = false;
    }

    public zzeb() {
        this(new ArrayList(10));
    }

    public zzeb(ArrayList arrayList) {
        this.zzls = arrayList;
    }

    public static <E> zzeb<E> zzcn() {
        return (zzeb<E>) zznf;
    }

    @Override // com.google.android.gms.internal.clearcut.zzav, java.util.AbstractList, java.util.List
    public final void add(int i2, E e2) {
        zzw();
        this.zzls.add(i2, e2);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        return (E) this.zzls.get(i2);
    }

    @Override // com.google.android.gms.internal.clearcut.zzav, java.util.AbstractList, java.util.List
    public final E remove(int i2) {
        zzw();
        E e2 = (E) this.zzls.remove(i2);
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // com.google.android.gms.internal.clearcut.zzav, java.util.AbstractList, java.util.List
    public final E set(int i2, E e2) {
        zzw();
        E e3 = (E) this.zzls.set(i2, e2);
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzls.size();
    }

    @Override // com.google.android.gms.internal.clearcut.zzcn
    public final zzcn zzi(int i2) {
        ArrayList arrayList = this.zzls;
        if (i2 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i2);
        arrayList2.addAll(arrayList);
        return new zzeb(arrayList2);
    }
}
