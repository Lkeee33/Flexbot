package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public final class zzhc {
    private static final zzha zzyz = zzgd();
    private static final zzha zzza = new zzhb();

    public static zzha zzgb() {
        return zzyz;
    }

    public static zzha zzgc() {
        return zzza;
    }

    private static zzha zzgd() {
        try {
            return (zzha) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
