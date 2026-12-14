package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public final class zzfo {
    private static final zzfl<?> zztk = new zzfm();
    private static final zzfl<?> zztl = zzem();

    private static zzfl<?> zzem() {
        try {
            return (zzfl) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static zzfl<?> zzen() {
        return zztk;
    }

    public static zzfl<?> zzeo() {
        zzfl<?> zzflVar = zztl;
        if (zzflVar != null) {
            return zzflVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
