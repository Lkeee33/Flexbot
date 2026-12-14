package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzca extends AbstractMap {
    public transient Set zza;
    public transient zzby zzb;
    public transient zzbz zzc;

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zza;
        if (set != null) {
            return set;
        }
        zzab zzabVarZza = zza();
        this.zza = zzabVarZza;
        return zzabVarZza;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        zzby zzbyVar = this.zzb;
        if (zzbyVar != null) {
            return zzbyVar;
        }
        zzby zzbyVar2 = new zzby(this);
        this.zzb = zzbyVar2;
        return zzbyVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        zzbz zzbzVar = this.zzc;
        if (zzbzVar != null) {
            return zzbzVar;
        }
        zzbz zzbzVar2 = new zzbz(this);
        this.zzc = zzbzVar2;
        return zzbzVar2;
    }

    public abstract zzab zza();
}
