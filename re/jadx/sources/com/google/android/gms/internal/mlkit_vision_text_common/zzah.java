package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public class zzah implements Iterator {
    public final Iterator zza;
    public final Collection zzb;
    public final /* synthetic */ zzak zzc;

    public zzah(zzak zzakVar) {
        this.zzc = zzakVar;
        Collection collection = zzakVar.zzb;
        this.zzb = collection;
        this.zza = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public zzah(zzak zzakVar, ListIterator listIterator) {
        this.zzc = zzakVar;
        this.zzb = zzakVar.zzb;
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
        zzak zzakVar = this.zzc;
        zzakVar.zze.zzb--;
        zzakVar.zzc();
    }

    public final void zza() {
        zzak zzakVar = this.zzc;
        zzakVar.zzb();
        if (zzakVar.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }
}
