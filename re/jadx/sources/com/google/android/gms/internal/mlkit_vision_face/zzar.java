package com.google.android.gms.internal.mlkit_vision_face;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzar implements zzca {
    public transient Set zza;
    public transient Map zzb;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzca) {
            return zzp().equals(((zzca) obj).zzp());
        }
        return false;
    }

    public final int hashCode() {
        return zzp().hashCode();
    }

    public final String toString() {
        return ((zzah) zzp()).zza.toString();
    }

    public abstract zzah zzk();

    public abstract zzaj zzl();

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzca
    public final Map zzp() {
        Map map = this.zzb;
        if (map != null) {
            return map;
        }
        zzah zzahVarZzk = zzk();
        this.zzb = zzahVarZzk;
        return zzahVarZzk;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzca
    public final Set zzq() {
        Set set = this.zza;
        if (set != null) {
            return set;
        }
        zzaj zzajVarZzl = zzl();
        this.zza = zzajVarZzl;
        return zzajVarZzl;
    }
}
