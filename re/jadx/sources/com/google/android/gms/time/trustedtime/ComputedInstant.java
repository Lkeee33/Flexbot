package com.google.android.gms.time.trustedtime;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.time.Ticks;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class ComputedInstant {
    public final TimeSignal zza;
    public final long zzb;

    @Nullable
    public final Long zzc;
    public final Ticks zzd;

    public ComputedInstant(@NonNull TimeSignal timeSignal, long j2, @Nullable Long l2, @NonNull Ticks ticks) {
        this.zza = timeSignal;
        this.zzb = j2;
        this.zzc = l2;
        Objects.requireNonNull(ticks);
        this.zzd = ticks;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComputedInstant)) {
            return false;
        }
        ComputedInstant computedInstant = (ComputedInstant) obj;
        return this.zzb == computedInstant.zzb && Objects.equals(this.zzc, computedInstant.zzc) && this.zza.equals(computedInstant.zza) && this.zzd.equals(computedInstant.zzd);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Long.valueOf(this.zzb), this.zzc, this.zzd);
    }

    @NonNull
    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzd);
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("ComputedInstant{originalTimeSignal=", strValueOf, ", instantUnixMillis=");
        sbM.append(this.zzb);
        sbM.append(", estimatedErrorUnixMillis=");
        sbM.append(this.zzc);
        sbM.append(", ticks=");
        sbM.append(strValueOf2);
        sbM.append(VectorFormat.DEFAULT_SUFFIX);
        return sbM.toString();
    }
}
