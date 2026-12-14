package com.google.android.gms.internal.mlkit_vision_face;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzkd {
    public final zzka zza;
    public final zzjy zzb;
    public final zzkb zzc;
    public final zzjz zzd;
    public final Boolean zze;
    public final Float zzf;

    public /* synthetic */ zzkd(zzjx zzjxVar) {
        this.zza = zzjxVar.zza;
        this.zzb = zzjxVar.zzb;
        this.zzc = zzjxVar.zzc;
        this.zzd = zzjxVar.zzd;
        this.zze = zzjxVar.zze;
        this.zzf = zzjxVar.zzf;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzkd)) {
            return false;
        }
        zzkd zzkdVar = (zzkd) obj;
        return Objects.equal(this.zza, zzkdVar.zza) && Objects.equal(this.zzb, zzkdVar.zzb) && Objects.equal(this.zzc, zzkdVar.zzc) && Objects.equal(this.zzd, zzkdVar.zzd) && Objects.equal(this.zze, zzkdVar.zze) && Objects.equal(this.zzf, zzkdVar.zzf);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
