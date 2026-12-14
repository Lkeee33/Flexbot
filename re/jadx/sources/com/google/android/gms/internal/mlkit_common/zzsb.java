package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzsb {
    public static zzsa zzd(String str) {
        zzrs zzrsVar = new zzrs();
        zzrsVar.zza = "common";
        zzrsVar.zzb = true;
        byte b2 = (byte) (zzrsVar.zzd | 1);
        zzrsVar.zzc = 1;
        zzrsVar.zzd = (byte) (b2 | 2);
        return zzrsVar;
    }

    public abstract int zza();

    public abstract String zzb();

    public abstract boolean zzc();
}
