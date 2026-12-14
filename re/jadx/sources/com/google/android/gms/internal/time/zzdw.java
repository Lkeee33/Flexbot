package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzdw {
    public static final zzdw zzc = new zzdr();
    public static final zzdw zzd = new zzdr();

    public static zzdw zzc(zzdw zzdwVar, zzdw zzdwVar2) {
        zzdw zzdwVar3;
        zzdw zzdwVar4;
        if (zzdwVar == null) {
            return zzdwVar2;
        }
        if (zzdwVar2 == null || zzdwVar == (zzdwVar3 = zzc) || zzdwVar2 == (zzdwVar4 = zzd)) {
            return zzdwVar;
        }
        return (zzdwVar2 == zzdwVar3 || zzdwVar == zzdwVar4) ? zzdwVar2 : new zzds(zzdwVar, zzdwVar2);
    }

    public abstract void zzb();
}
