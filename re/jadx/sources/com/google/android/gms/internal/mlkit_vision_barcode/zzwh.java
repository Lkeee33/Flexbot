package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzwh {
    public static zzwg zzd(String str) {
        zzwb zzwbVar = new zzwb();
        zzwbVar.zza = str;
        zzwbVar.zzb = true;
        byte b2 = (byte) (zzwbVar.zzd | 1);
        zzwbVar.zzc = 1;
        zzwbVar.zzd = (byte) (b2 | 2);
        return zzwbVar;
    }

    public abstract int zza();

    public abstract String zzb();

    public abstract boolean zzc();
}
