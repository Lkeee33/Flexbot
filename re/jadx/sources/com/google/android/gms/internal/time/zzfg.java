package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfg implements Iterator {
    public final /* synthetic */ zzfh zza;
    public int zzb = 0;

    public zzfg(zzfh zzfhVar) {
        this.zza = zzfhVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zza.zza.zzd;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzfj zzfjVar = this.zza.zza;
        int[] iArr = zzfjVar.zzc;
        int i2 = this.zzb;
        this.zzb = i2 + 1;
        return zzfjVar.zzi(iArr[i2] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
