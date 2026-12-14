package com.google.android.play.core.splitinstall.testing;

import androidx.annotation.Nullable;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzc extends zzv {
    public final Integer zzb;
    public final Map zzc;

    public /* synthetic */ zzc(Map map, Integer num) {
        this.zzb = num;
        this.zzc = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzv)) {
            return false;
        }
        zzv zzvVar = (zzv) obj;
        Integer num = this.zzb;
        if (num == null) {
            if (zzvVar.zza() != null) {
                return false;
            }
        } else if (!num.equals(zzvVar.zza())) {
            return false;
        }
        return this.zzc.equals(zzvVar.zzb());
    }

    public final int hashCode() {
        Integer num = this.zzb;
        return this.zzc.hashCode() ^ (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.zzb + ", splitInstallErrorCodeByModule=" + String.valueOf(this.zzc) + VectorFormat.DEFAULT_SUFFIX;
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzv
    @Nullable
    public final Integer zza() {
        return this.zzb;
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzv
    public final Map zzb() {
        return this.zzc;
    }
}
