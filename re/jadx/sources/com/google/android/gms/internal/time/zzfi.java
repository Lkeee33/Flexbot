package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfi implements Iterator {
    public final /* synthetic */ zzfj zza;
    public final zzdq zzb;
    public int zzc;
    public int zzd;

    public /* synthetic */ zzfi(zzfj zzfjVar, zzdq zzdqVar, int i2) {
        this.zza = zzfjVar;
        this.zzb = zzdqVar;
        int i3 = i2 & 31;
        this.zzc = i3;
        this.zzd = i2 >>> (i3 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objCast = this.zzb.zzb.cast(zzfj.zzf(this.zza, this.zzc));
        int i2 = this.zzd;
        if (i2 == 0) {
            this.zzc = -1;
            return objCast;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i2) + 1;
        this.zzd >>>= iNumberOfTrailingZeros;
        this.zzc += iNumberOfTrailingZeros;
        return objCast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
