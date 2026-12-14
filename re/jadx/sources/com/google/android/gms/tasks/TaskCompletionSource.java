package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.2 */
/* JADX INFO: loaded from: classes10.dex */
public class TaskCompletionSource<TResult> {
    public final zzw zza = new zzw();

    public TaskCompletionSource() {
    }

    public TaskCompletionSource(@NonNull zzb zzbVar) {
        zzs zzsVar = new zzs(this);
        zzbVar.zza.addOnSuccessListener(TaskExecutors.MAIN_THREAD, new zza(zzsVar));
    }

    public final void setException(@NonNull Exception exc) {
        this.zza.zza(exc);
    }

    public final void setResult(@Nullable TResult tresult) {
        this.zza.zzb(tresult);
    }

    public final boolean trySetException(@NonNull Exception exc) {
        zzw zzwVar = this.zza;
        zzwVar.getClass();
        Preconditions.checkNotNull(exc, "Exception must not be null");
        synchronized (zzwVar.zza) {
            try {
                if (zzwVar.zzc) {
                    return false;
                }
                zzwVar.zzc = true;
                zzwVar.zzf = exc;
                zzwVar.zzb.zzb(zzwVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void trySetResult(@Nullable Object obj) {
        this.zza.zze(obj);
    }
}
