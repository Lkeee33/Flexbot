package com.google.android.gms.internal.time;

import a.Q$$ExternalSyntheticOutline0;
import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.time.TrustedTimeClient;
import com.google.android.gms.time.trustedtime.OnNewTimeSignalAvailableListener;
import com.google.android.gms.time.trustedtime.TimeSignal;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbm implements TrustedTimeClient {
    public final zzbt zza;
    public final zzbw zzb;
    public final Object zzc = new Object();

    @GuardedBy("latestTelemetryTimeSignalLock")
    public zzbk zzd;

    public zzbm(zzbt zzbtVar, zzbw zzbwVar) {
        this.zza = zzbtVar;
        Objects.requireNonNull(zzbwVar);
        this.zzb = zzbwVar;
    }

    public static zzbk zza(zzbm zzbmVar, TimeSignal timeSignal) {
        zzbk zzbkVar;
        synchronized (zzbmVar.zzc) {
            try {
                zzbk zzbkVar2 = zzbmVar.zzd;
                if (zzbkVar2 == null || !timeSignal.equals(zzbkVar2.zza)) {
                    zzbmVar.zzd = new zzbk(timeSignal, zzbmVar.zzb);
                }
                zzbkVar = zzbmVar.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbkVar;
    }

    @Override // com.google.android.gms.time.TrustedTimeClient
    public final void addTimeSignalListener(OnNewTimeSignalAvailableListener onNewTimeSignalAvailableListener) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.zza.addTimeSignalListener(new zzbl(this, onNewTimeSignalAvailableListener));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.zzb.zzc(29805, 3, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis2);
    }

    @Override // com.google.android.gms.time.TrustedTimeClient
    @Nullable
    public final Long computeCurrentUnixEpochMillis() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lComputeCurrentUnixEpochMillis = this.zza.computeCurrentUnixEpochMillis();
        this.zzb.zzc(29814, lComputeCurrentUnixEpochMillis != null ? 2 : 1, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, System.currentTimeMillis());
        return lComputeCurrentUnixEpochMillis;
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("TelemetryTrustedTimeClientImpl{delegate=", String.valueOf(this.zza), ", trustedTimeTelemetryLogger=", String.valueOf(this.zzb), VectorFormat.DEFAULT_SUFFIX);
    }
}
