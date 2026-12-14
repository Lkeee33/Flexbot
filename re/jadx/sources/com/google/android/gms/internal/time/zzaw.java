package com.google.android.gms.internal.time;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.Nullable;
import com.google.android.gms.time.Ticks;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzaw {
    public final zzg zza;
    public final zzi zzb;
    public final Ticks zzc;
    public final zzco zzd;
    public final zzco zze;

    public zzaw(zzg zzgVar, zzi zziVar, Ticks ticks, List list, List list2) {
        Objects.requireNonNull(zzgVar);
        this.zza = zzgVar;
        Objects.requireNonNull(zziVar);
        this.zzb = zziVar;
        Objects.requireNonNull(ticks);
        this.zzc = ticks;
        this.zze = zzco.zzj(list);
        this.zzd = zzco.zzj(list2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaw)) {
            return false;
        }
        zzaw zzawVar = (zzaw) obj;
        return Objects.equals(this.zza, zzawVar.zza) && Objects.equals(this.zzb, zzawVar.zzb) && Objects.equals(this.zzc, zzawVar.zzc) && Objects.equals(this.zzd, zzawVar.zzd) && Objects.equals(this.zze, zzawVar.zze);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        String strValueOf3 = String.valueOf(this.zzc);
        String strValueOf4 = String.valueOf(this.zzd);
        String strValueOf5 = String.valueOf(this.zze);
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("InternalTimeSignal{estimatedError=", strValueOf, ", currentTime=", strValueOf2, ", acquisitionTicks=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, strValueOf3, ", futureUnixEpochClockAdjustments=", strValueOf4, ", pastUnixEpochClockAdjustments=");
        return G$$ExternalSyntheticOutline0.m(sbM, strValueOf5, VectorFormat.DEFAULT_SUFFIX);
    }
}
