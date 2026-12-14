package com.google.android.play.agesignals;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.playcore_age_signals.zzd;
import com.google.android.gms.internal.playcore_age_signals.zzo;
import com.google.android.gms.internal.playcore_age_signals.zzr;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzg {
    private static final zzd zzb = new zzd("AgeSignalsService");

    @VisibleForTesting
    public final zzo zza;
    public final Context zzc;

    public zzg(Context context) {
        this.zzc = context;
        if (zzr.zzb(context)) {
            this.zza = new zzo(context, zzb, zza.zza);
        } else {
            this.zza = null;
        }
    }

    private static Task zzd(int i2) {
        zzb.zza(Integer.valueOf(i2));
        return Tasks.forException(new AgeSignalsException(i2));
    }

    public final Task zzb(AgeSignalsRequest ageSignalsRequest) {
        zzo zzoVar = this.zza;
        if (zzoVar == null) {
            return zzd(-2);
        }
        if (zzr.zza(this.zzc) < 82380000) {
            return zzd(-6);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzoVar.zzc().post(new com.google.android.gms.internal.playcore_age_signals.zzh(zzoVar, taskCompletionSource, taskCompletionSource, new zze(this, taskCompletionSource, taskCompletionSource, ageSignalsRequest)));
        return taskCompletionSource.zza;
    }
}
