package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgn extends zzef<String> implements zzgo, RandomAccess {
    private static final zzgn zzyk;
    private static final zzgo zzyl;
    public final ArrayList zzym;

    static {
        zzgn zzgnVar = new zzgn();
        zzyk = zzgnVar;
        zzgnVar.zzrl = false;
        zzyl = zzgnVar;
    }

    public zzgn() {
        this(10);
    }

    public zzgn(int i2) {
        this((ArrayList<Object>) new ArrayList(i2));
    }

    public zzgn(ArrayList<Object> arrayList) {
        this.zzym = arrayList;
    }

    private static String zzh(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof zzeo)) {
            return zzga.zzj((byte[]) obj);
        }
        zzeo zzeoVar = (zzeo) obj;
        return zzeoVar.size() == 0 ? "" : zzeoVar.zza(zzga.UTF_8);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        zzcj();
        this.zzym.add(i2, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection<? extends String> collection) {
        zzcj();
        if (collection instanceof zzgo) {
            collection = ((zzgo) collection).zzft();
        }
        boolean zAddAll = this.zzym.addAll(i2, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.zzym.size(), collection);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zzcj();
        this.zzym.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        ArrayList arrayList = this.zzym;
        Object obj = arrayList.get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzeo) {
            zzeo zzeoVar = (zzeo) obj;
            String strZza = zzeoVar.size() == 0 ? "" : zzeoVar.zza(zzga.UTF_8);
            if (zzeoVar.zzdl()) {
                arrayList.set(i2, strZza);
            }
            return strZza;
        }
        byte[] bArr = (byte[]) obj;
        String strZzj = zzga.zzj(bArr);
        if (zzga.zzi(bArr)) {
            arrayList.set(i2, strZzj);
        }
        return strZzj;
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final Object getRaw(int i2) {
        return this.zzym.get(i2);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zzcj();
        Object objRemove = this.zzym.remove(i2);
        ((AbstractList) this).modCount++;
        return zzh(objRemove);
    }

    @Override // com.google.android.gms.internal.vision.zzef, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        zzcj();
        return zzh(this.zzym.set(i2, (String) obj));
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
        return new zzgn((ArrayList<Object>) arrayList2);
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final void zzc(zzeo zzeoVar) {
        zzcj();
        this.zzym.add(zzeoVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final List<?> zzft() {
        return Collections.unmodifiableList(this.zzym);
    }

    @Override // com.google.android.gms.internal.vision.zzgo
    public final zzgo zzfu() {
        return this.zzrl ? new zzir(this) : this;
    }
}
