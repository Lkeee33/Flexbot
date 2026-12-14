package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzde extends AbstractMap {
    public transient Set zza;
    public transient zzdc zzb;
    public transient zzdd zzc;

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zza;
        if (set != null) {
            return set;
        }
        zzbg zzbgVarZzb = zzb();
        this.zza = zzbgVarZzb;
        return zzbgVarZzb;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        zzdc zzdcVar = this.zzb;
        if (zzdcVar != null) {
            return zzdcVar;
        }
        zzdc zzdcVar2 = new zzdc(this);
        this.zzb = zzdcVar2;
        return zzdcVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        zzdd zzddVar = this.zzc;
        if (zzddVar != null) {
            return zzddVar;
        }
        zzdd zzddVar2 = new zzdd(this);
        this.zzc = zzddVar2;
        return zzddVar2;
    }

    public abstract zzbg zzb();
}
