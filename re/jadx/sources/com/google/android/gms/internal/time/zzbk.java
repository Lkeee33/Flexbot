package com.google.android.gms.internal.time;

import a.Q$$ExternalSyntheticOutline0;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.gms.time.trustedtime.ComputedInstant;
import com.google.android.gms.time.trustedtime.TimeSignal;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbk implements TimeSignal {
    public final TimeSignal zza;
    public final zzbw zzb;

    public zzbk(TimeSignal timeSignal, zzbw zzbwVar) {
        Objects.requireNonNull(timeSignal);
        this.zza = timeSignal;
        Objects.requireNonNull(zzbwVar);
        this.zzb = zzbwVar;
    }

    @Override // com.google.android.gms.time.trustedtime.TimeSignal
    @Nullable
    public final ComputedInstant computeCurrentInstant() {
        zzbk zzbkVar;
        ComputedInstant computedInstant;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ComputedInstant computedInstantComputeCurrentInstant = this.zza.computeCurrentInstant();
        if (computedInstantComputeCurrentInstant != null) {
            zzbkVar = this;
            computedInstant = new ComputedInstant(zzbkVar, computedInstantComputeCurrentInstant.zzb, computedInstantComputeCurrentInstant.zzc, computedInstantComputeCurrentInstant.zzd);
        } else {
            zzbkVar = this;
            computedInstant = null;
        }
        ComputedInstant computedInstant2 = computedInstant;
        zzbk zzbkVar2 = zzbkVar;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        zzbkVar2.zzb.zzc(29817, 2, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis2);
        return computedInstant2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbk) {
            return Objects.equals(this.zza, ((zzbk) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("TelemetryTimeSignal{delegate=", String.valueOf(this.zza), ", trustedTimeTelemetryLogger=", String.valueOf(this.zzb), VectorFormat.DEFAULT_SUFFIX);
    }
}
