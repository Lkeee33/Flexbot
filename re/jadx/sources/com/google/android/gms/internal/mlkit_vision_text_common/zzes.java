package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzes {
    public final zzou zza;
    public final Boolean zzc;
    public final zzsd zze;

    public /* synthetic */ zzes(zzeq zzeqVar) {
        this.zza = zzeqVar.zza;
        this.zzc = zzeqVar.zzb;
        this.zze = zzeqVar.zzc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzes)) {
            return false;
        }
        zzes zzesVar = (zzes) obj;
        return Objects.equal(this.zza, zzesVar.zza) && Objects.equal(null, null) && Objects.equal(this.zzc, zzesVar.zzc) && Objects.equal(null, null) && Objects.equal(this.zze, zzesVar.zze);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze);
    }
}
