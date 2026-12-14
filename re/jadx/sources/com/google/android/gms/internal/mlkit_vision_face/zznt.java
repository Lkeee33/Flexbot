package com.google.android.gms.internal.mlkit_vision_face;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zznt {
    public static zzns zzd(String str) {
        zzno zznoVar = new zzno();
        zznoVar.zza = str;
        zznoVar.zzb = true;
        byte b2 = (byte) (zznoVar.zzd | 1);
        zznoVar.zzc = 1;
        zznoVar.zzd = (byte) (b2 | 2);
        return zznoVar;
    }

    public abstract int zza();

    public abstract String zzb();

    public abstract boolean zzc();
}
