package com.google.android.play.core.splitinstall.testing;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class zzv {
    public static final zzv zza;

    static {
        zzu zzuVarZzc = zzc();
        zzuVarZzc.zzb(Collections.unmodifiableMap(zzuVarZzc.zzd()));
        zza zzaVar = (zza) zzuVarZzc;
        Map map = zzaVar.zzb;
        if (map == null) {
            throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
        }
        zza = new zzc(map, zzaVar.zza);
    }

    public static zzu zzc() {
        zza zzaVar = new zza();
        zzaVar.zzb = new HashMap();
        return zzaVar;
    }

    @Nullable
    public abstract Integer zza();

    public abstract Map zzb();
}
