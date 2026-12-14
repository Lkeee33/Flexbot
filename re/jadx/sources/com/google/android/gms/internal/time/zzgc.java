package com.google.android.gms.internal.time;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgc implements zzfu {
    public final Level zzb;
    public final Set zzc;
    public final zzfb zzd;

    private zzgc() {
        this(Level.ALL, zzgf.zza, zzgf.zzb);
    }

    public zzgc(Level level, Set set, zzfb zzfbVar) {
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzfbVar;
    }

    @Override // com.google.android.gms.internal.time.zzfu
    public final zzep zza(String str) {
        return new zzgf(str, this.zzb, this.zzc, this.zzd);
    }
}
