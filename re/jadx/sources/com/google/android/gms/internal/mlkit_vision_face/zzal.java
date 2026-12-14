package com.google.android.gms.internal.mlkit_vision_face;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public class zzal implements Iterator {
    public final Iterator zza;
    public final Collection zzb;
    public final /* synthetic */ zzao zzc;

    public zzal(zzao zzaoVar) {
        this.zzc = zzaoVar;
        Collection collection = zzaoVar.zzb;
        this.zzb = collection;
        this.zza = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public zzal(zzao zzaoVar, ListIterator listIterator) {
        this.zzc = zzaoVar;
        this.zzb = zzaoVar.zzb;
        this.zza = listIterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        zza();
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
        zzao zzaoVar = this.zzc;
        zzap.zze(zzaoVar.zze);
        zzaoVar.zzc();
    }

    public final void zza() {
        zzao zzaoVar = this.zzc;
        zzaoVar.zzb();
        if (zzaoVar.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }
}
