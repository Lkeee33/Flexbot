package com.google.android.gms.internal.time;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgp extends AbstractSet {
    public final int zza;
    public final /* synthetic */ zzgq zzb;

    public zzgp(zzgq zzgqVar, int i2) {
        this.zzb = zzgqVar;
        this.zza = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.zzb.zzb, zzb(), zza(), obj, this.zza == -1 ? zzgq.zza : zzgs.zza) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzgo(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return zza() - zzb();
    }

    public final int zza() {
        return this.zzb.zzc[this.zza + 1];
    }

    public final int zzb() {
        int i2 = this.zza;
        if (i2 == -1) {
            return 0;
        }
        return this.zzb.zzc[i2];
    }

    public final Object zzc(int i2) {
        return this.zzb.zzb[zzb() + i2];
    }
}
