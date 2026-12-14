package com.google.android.gms.time;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.time.zzav;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class Ticks {
    public final zzav zza;
    public final long zzb;

    public Ticks(zzav zzavVar, long j2) {
        Objects.requireNonNull(zzavVar);
        this.zza = zzavVar;
        this.zzb = j2;
    }

    public static Ticks zzb(zzav zzavVar, long j2) {
        return new Ticks(zzavVar, j2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ticks)) {
            return false;
        }
        Ticks ticks = (Ticks) obj;
        return this.zzb == ticks.zzb && Objects.equals(this.zza, ticks.zza);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Long.valueOf(this.zzb));
    }

    @NonNull
    public final String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.zzb, VectorFormat.DEFAULT_SUFFIX, ActivityResultRegistry$$ExternalSyntheticOutline0.m("Ticks{originalTicker=", String.valueOf(this.zza), ", value="));
    }
}
