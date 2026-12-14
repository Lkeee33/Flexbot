package com.google.android.gms.internal.time;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgs {
    private static final Comparator zza = new zzgl();
    private static final zzgs zzb;
    public final zzgq zzc;

    static {
        List list = Collections.EMPTY_LIST;
        zzb = new zzgs(new zzgq());
    }

    public zzgs(zzgq zzgqVar) {
        this.zzc = zzgqVar;
    }

    public static zzgs zza() {
        return zzb;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgs) && ((zzgs) obj).zzc.equals(this.zzc);
    }

    public final int hashCode() {
        return ~this.zzc.hashCode();
    }

    public final String toString() {
        return this.zzc.toString();
    }
}
