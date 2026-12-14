package com.google.android.gms.internal.time;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzcb {
    public final String zza;

    public zzcb(String str) {
        this.zza = str;
    }

    public static zzcb zza(String str) {
        return new zzcb(str);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzcb) {
            return this.zza.equals(((zzcb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
