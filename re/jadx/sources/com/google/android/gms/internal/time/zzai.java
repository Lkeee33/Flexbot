package com.google.android.gms.internal.time;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.time.Ticks;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzai extends zzav {

    @Nullable
    public final Long zza;
    public final int zzb;

    public zzai(int i2, @Nullable Long l2) {
        this.zza = l2;
        this.zzb = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzai) {
            return Objects.equals(this.zza, ((zzai) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza);
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final long millisBetween(Ticks ticks, Ticks ticks2) {
        if (ticks.zza != this) {
            throw new IllegalArgumentException("Ticks (" + ticks + ") must be from this Ticker (" + this + CrashDetailKeys.CLOSED_PARENTHESIS);
        }
        if (ticks2.zza == this) {
            return zzbz.zzc(ticks2.zzb, ticks.zzb);
        }
        throw new IllegalArgumentException("Ticks (" + ticks2 + ") must be from this Ticker (" + this + CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final Ticks ticks() {
        return Ticks.zzb(this, SystemClock.elapsedRealtime());
    }

    public final String toString() {
        return "BasicPhysicalTicker";
    }

    @Override // com.google.android.gms.internal.time.zzav
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.time.zzav
    @Nullable
    public final Long zzb() {
        return this.zza;
    }
}
