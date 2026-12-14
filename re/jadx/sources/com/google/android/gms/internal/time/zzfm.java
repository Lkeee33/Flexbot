package com.google.android.gms.internal.time;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzfm {
    private static final zzfm zza = new zzff();

    public static zzfm zzh(zzet zzetVar, zzet zzetVar2) {
        int iZza = zzetVar2.zza();
        if (iZza == 0) {
            return zza;
        }
        return iZza <= 28 ? new zzfj(zzetVar, zzetVar2) : new zzfk(zzetVar, zzetVar2);
    }

    public abstract int zza();

    public abstract Set zzb();

    public abstract void zzc(zzfb zzfbVar, zzem zzemVar);
}
