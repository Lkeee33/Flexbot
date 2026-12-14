package com.google.android.gms.internal.time;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzce implements zzcc {
    public final boolean equals(Object obj) {
        if (obj instanceof zzce) {
            return Objects.equals(zza(), ((zzce) obj).zza());
        }
        return false;
    }

    public final int hashCode() {
        return zza().hashCode();
    }

    public final String toString() {
        return zzb();
    }

    public abstract String zza();

    public abstract String zzb();
}
