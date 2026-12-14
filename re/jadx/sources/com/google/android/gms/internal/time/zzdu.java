package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzdu {
    private static final zzdk zza = new zzdt();
    public final AtomicBoolean zzb = new AtomicBoolean();
    public final AtomicInteger zzc = new AtomicInteger();

    private zzdu() {
    }

    public /* synthetic */ zzdu(int i2) {
    }

    public static int zza(zzdw zzdwVar, zzdi zzdiVar, zzet zzetVar) {
        zzdu zzduVar = (zzdu) zza.zzb(zzetVar, zzdiVar);
        AtomicInteger atomicInteger = zzduVar.zzc;
        AtomicBoolean atomicBoolean = zzduVar.zzb;
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        if (zzdwVar == zzdw.zzc || !atomicBoolean.compareAndSet(false, true)) {
            return -1;
        }
        try {
            zzdwVar.zzb();
            atomicBoolean.set(false);
            atomicInteger.addAndGet(-iIncrementAndGet);
            return iIncrementAndGet - 1;
        } catch (Throwable th) {
            atomicBoolean.set(false);
            throw th;
        }
    }
}
