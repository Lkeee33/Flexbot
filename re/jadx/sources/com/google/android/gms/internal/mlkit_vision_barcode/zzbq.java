package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public class zzbq extends AbstractCollection implements List {
    public final Object zza;
    public Collection zzb;
    public final zzbq zzc;
    public final Collection zzd;
    public final /* synthetic */ zzbr zze;
    public final /* synthetic */ zzbr zzf;

    public zzbq(zzbr zzbrVar, Object obj, List list, zzbq zzbqVar) {
        this.zzf = zzbrVar;
        this.zze = zzbrVar;
        this.zza = obj;
        this.zzb = list;
        this.zzc = zzbqVar;
        this.zzd = zzbqVar == null ? null : zzbqVar.zzb;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        zzb();
        boolean zIsEmpty = this.zzb.isEmpty();
        ((List) this.zzb).add(i2, obj);
        this.zzf.zzb++;
        if (zIsEmpty) {
            zza();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zzb();
        boolean zIsEmpty = this.zzb.isEmpty();
        boolean zAdd = this.zzb.add(obj);
        if (zAdd) {
            this.zze.zzb++;
            if (zIsEmpty) {
                zza();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.zzb).addAll(i2, collection);
        if (zAddAll) {
            this.zzf.zzb += this.zzb.size() - size;
            if (size == 0) {
                zza();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.zzb.addAll(collection);
        if (zAddAll) {
            this.zze.zzb += this.zzb.size() - size;
            if (size == 0) {
                zza();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.zzb.clear();
        this.zze.zzb -= size;
        zzc();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        zzb();
        return this.zzb.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.zzb.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.zzb.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zzb();
        return ((List) this.zzb).get(i2);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        zzb();
        return this.zzb.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.zzb).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        zzb();
        return new zzbn(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.zzb).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new zzbp(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        zzb();
        return new zzbp(this, i2);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        zzb();
        Object objRemove = ((List) this.zzb).remove(i2);
        this.zzf.zzb--;
        zzc();
        return objRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzb();
        boolean zRemove = this.zzb.remove(obj);
        if (zRemove) {
            this.zze.zzb--;
            zzc();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.zzb.removeAll(collection);
        if (zRemoveAll) {
            this.zze.zzb += this.zzb.size() - size;
            zzc();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.zzb.retainAll(collection);
        if (zRetainAll) {
            this.zze.zzb += this.zzb.size() - size;
            zzc();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        zzb();
        return ((List) this.zzb).set(i2, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        zzb();
        return this.zzb.size();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        zzb();
        List listSubList = ((List) this.zzb).subList(i2, i3);
        zzbq zzbqVar = this.zzc;
        if (zzbqVar == null) {
            zzbqVar = this;
        }
        boolean z2 = listSubList instanceof RandomAccess;
        Object obj = this.zza;
        zzbr zzbrVar = this.zzf;
        return z2 ? new zzbm(zzbrVar, obj, listSubList, zzbqVar) : new zzbq(zzbrVar, obj, listSubList, zzbqVar);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.zzb.toString();
    }

    public final void zza() {
        zzbq zzbqVar = this.zzc;
        if (zzbqVar != null) {
            zzbqVar.zza();
            return;
        }
        this.zze.zza.put(this.zza, this.zzb);
    }

    public final void zzb() {
        zzbq zzbqVar = this.zzc;
        if (zzbqVar != null) {
            zzbqVar.zzb();
            if (zzbqVar.zzb != this.zzd) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.zzb.isEmpty()) {
            Collection collection = (Collection) this.zze.zza.get(this.zza);
            if (collection != null) {
                this.zzb = collection;
            }
        }
    }

    public final void zzc() {
        zzbq zzbqVar = this.zzc;
        if (zzbqVar != null) {
            zzbqVar.zzc();
        } else if (this.zzb.isEmpty()) {
            this.zze.zza.remove(this.zza);
        }
    }
}
