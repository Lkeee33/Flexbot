package com.google.android.gms.internal.time;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzdk {
    public final ConcurrentHashMap zza = new ConcurrentHashMap();

    public abstract Object zza();

    public final Object zzb(zzet zzetVar, zzdi zzdiVar) {
        ConcurrentHashMap concurrentHashMap = this.zza;
        Object obj = concurrentHashMap.get(zzdiVar);
        if (obj != null) {
            return obj;
        }
        Object objZza = zza();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(zzdiVar, objZza);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iZza = zzetVar.zza();
        zzdj zzdjVar = null;
        for (int i2 = 0; i2 < iZza; i2++) {
            if (zzdd.zzf.equals(zzetVar.zzb(i2))) {
                Object objZzd = zzetVar.zzd(i2);
                if (objZzd instanceof zzdo) {
                    if (zzdjVar == null) {
                        zzdjVar = new zzdj(this, zzdiVar);
                    }
                    ((zzdo) objZzd).zza();
                }
            }
        }
        return objZza;
    }
}
