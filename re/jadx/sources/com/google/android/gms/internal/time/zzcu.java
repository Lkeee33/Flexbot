package com.google.android.gms.internal.time;

import androidx.collection.SieveCacheKt;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzcu extends zzdw {
    private static final zzdk zza = new zzct();
    public final AtomicLong zzb = new AtomicLong(SieveCacheKt.NodeLinkMask);

    public static zzdw zza(zzet zzetVar, zzdi zzdiVar) {
        Integer num = (Integer) zzetVar.zzc(zzdd.zzb);
        if (num == null) {
            return null;
        }
        zzcu zzcuVar = (zzcu) zza.zzb(zzetVar, zzdiVar);
        return zzcuVar.zzb.incrementAndGet() >= ((long) num.intValue()) ? zzcuVar : zzdw.zzc;
    }

    @Override // com.google.android.gms.internal.time.zzdw
    public final void zzb() {
        this.zzb.set(0L);
    }
}
