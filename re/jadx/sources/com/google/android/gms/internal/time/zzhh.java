package com.google.android.gms.internal.time;

import java.io.Closeable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzhh implements Closeable {
    private static final ThreadLocal zza = new zzhg();
    public int zzb = 0;

    public static int zza() {
        return zzd().zzb;
    }

    public static zzhh zzc() {
        zzhh zzhhVarZzd = zzd();
        int i2 = zzhhVarZzd.zzb + 1;
        zzhhVarZzd.zzb = i2;
        if (i2 != 0) {
            return zzhhVarZzd;
        }
        throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
    }

    private static zzhh zzd() {
        return (zzhh) zza.get();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2 = this.zzb;
        if (i2 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.zzb = i2 - 1;
    }
}
