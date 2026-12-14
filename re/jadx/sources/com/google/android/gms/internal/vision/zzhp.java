package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public final class zzhp {
    private static final zzhn zzzu = zzgk();
    private static final zzhn zzzv = new zzho();

    public static zzhn zzgi() {
        return zzzu;
    }

    public static zzhn zzgj() {
        return zzzv;
    }

    private static zzhn zzgk() {
        try {
            return (zzhn) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
