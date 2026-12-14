package com.google.android.gms.internal.playcore_age_signals;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zze implements Runnable {

    @Nullable
    public final TaskCompletionSource zza;

    public zze() {
        this.zza = null;
    }

    public zze(@Nullable TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzb();
        } catch (Exception e2) {
            zza(e2);
        }
    }

    public void zza(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.zza;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void zzb();
}
