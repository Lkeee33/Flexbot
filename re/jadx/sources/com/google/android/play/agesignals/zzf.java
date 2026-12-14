package com.google.android.play.agesignals;

import com.google.android.gms.internal.playcore_age_signals.zzd;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzf extends IAgeSignalsServiceCallback.Stub {
    public final zzd zza;
    public final TaskCompletionSource zzb;
    public final /* synthetic */ zzg zzc;

    public zzf(zzg zzgVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(zzgVar);
        this.zzc = zzgVar;
        this.zza = new zzd("OnCheckAgeSignalsCallback");
        this.zzb = taskCompletionSource;
    }
}
