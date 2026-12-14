package com.google.android.gms.internal.mlkit_vision_text_common;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zztu {
    public static zztt zzd(String str) {
        zzto zztoVar = new zzto();
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        zztoVar.zza = str;
        zztoVar.zzb = true;
        byte b2 = (byte) (zztoVar.zzd | 1);
        zztoVar.zzc = 1;
        zztoVar.zzd = (byte) (b2 | 2);
        return zztoVar;
    }

    public abstract int zza();

    public abstract String zzb();

    public abstract boolean zzc();
}
