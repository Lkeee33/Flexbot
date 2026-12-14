package com.google.android.gms.internal.time;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzdz extends zzdw {
    private static final zzdk zzb = new zzdx();
    private static final ThreadLocal zze = new zzdy();
    public final AtomicInteger zza = new AtomicInteger();

    public static zzdw zza(zzet zzetVar, zzdi zzdiVar) {
        Integer num = (Integer) zzetVar.zzc(zzdd.zzc);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        zzdz zzdzVar = (zzdz) zzb.zzb(zzetVar, zzdiVar);
        AtomicInteger atomicInteger = zzdzVar.zza;
        return (((Random) zze.get()).nextInt(num.intValue()) == 0 ? atomicInteger.incrementAndGet() : atomicInteger.get()) > 0 ? zzdzVar : zzdw.zzc;
    }

    @Override // com.google.android.gms.internal.time.zzdw
    public final void zzb() {
        this.zza.decrementAndGet();
    }
}
