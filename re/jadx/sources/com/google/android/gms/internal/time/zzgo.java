package com.google.android.gms.internal.time;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgo implements Iterator {
    public final /* synthetic */ zzgp zza;
    public int zzb = 0;

    public zzgo(zzgp zzgpVar) {
        this.zza = zzgpVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.zzb;
        zzgp zzgpVar = this.zza;
        return i2 < zzgpVar.zza() - zzgpVar.zzb();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.zzb;
        zzgp zzgpVar = this.zza;
        if (i2 >= zzgpVar.zza() - zzgpVar.zzb()) {
            throw new NoSuchElementException();
        }
        Object obj = zzgpVar.zzb.zzb[zzgpVar.zzb() + i2];
        this.zzb = i2 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
