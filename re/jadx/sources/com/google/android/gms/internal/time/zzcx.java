package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzcx extends zzdw {
    private static final zzdk zza = new zzcv();
    public final AtomicLong zzb = new AtomicLong(-1);

    public static zzdw zza(zzet zzetVar, zzdi zzdiVar, long j2) {
        if (((zzcw) zzetVar.zzc(zzdd.zzd)) == null) {
            return null;
        }
        zzcx zzcxVar = (zzcx) zza.zzb(zzetVar, zzdiVar);
        AtomicLong atomicLong = zzcxVar.zzb;
        zzhf.zzc(j2 >= 0, "timestamp cannot be negative");
        long j3 = atomicLong.get();
        if (j3 >= 0) {
            throw null;
        }
        atomicLong.compareAndSet(j3, -j2);
        return zzcxVar;
    }

    @Override // com.google.android.gms.internal.time.zzdw
    public final void zzb() {
        AtomicLong atomicLong = this.zzb;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
