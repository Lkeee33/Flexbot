package com.google.android.gms.common;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public class zzy {
    private static final zzy zze = new zzy(true);
    public final boolean zza;

    public zzy(boolean z2) {
        this.zza = z2;
    }

    @Deprecated
    public static zzy zzb() {
        return zze;
    }

    public static zzy zzc(@NonNull String str) {
        return new zzy(false);
    }

    public static zzy zzd(@NonNull String str, @NonNull Throwable th) {
        return new zzy(false);
    }

    @VisibleForTesting(otherwise = 3)
    public static zzy zzf(int i2, long j2) {
        return new zzy(true);
    }

    public static zzy zzg(int i2, int i3, @NonNull String str, Throwable th) {
        return new zzy(false);
    }
}
