package com.google.android.gms.internal.time;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbj {
    public static final /* synthetic */ int zza = 0;
    private static final zzbj zzb = new zzbj(new Object() { // from class: com.google.android.gms.internal.time.zzbd
    });
    public final Object zzc = new Object();

    @Nullable
    @GuardedBy("lock")
    public Task zzd;

    @GuardedBy("lock")
    public int zze;
    public final zzbd zzf;

    @VisibleForTesting
    public zzbj(zzbd zzbdVar) {
        this.zzf = zzbdVar;
    }

    public static Task zza(zzbj zzbjVar, zzao zzaoVar, Task task) {
        if (task.isSuccessful()) {
            return Tasks.forResult(new zzbi(zzbjVar, (zzax) task.getResult(), new zzau(zzhl.zza(), zzcb.zza("ShareableTimeSignalSupplierAdapter"))));
        }
        zzaoVar.zzb();
        synchronized (zzbjVar.zzc) {
            zzbjVar.zzd = null;
            zzbjVar.zze = 0;
        }
        return zzca.zza(task);
    }

    public static zzbj zzc() {
        return zzb;
    }

    public static /* bridge */ /* synthetic */ boolean zze(zzbj zzbjVar) {
        synchronized (zzbjVar.zzc) {
            try {
                int i2 = zzbjVar.zze - 1;
                zzbjVar.zze = i2;
                if (i2 != 0) {
                    return false;
                }
                zzbjVar.zzd = null;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this.zzc) {
            str = "ShareableTimeSignalSupplierManager{shareableSimpleClientInitializerFactory=" + String.valueOf(this.zzf) + ", createShareableTimeSignalSupplierAdapterTask=" + String.valueOf(this.zzd) + ", usageCount=" + this.zze + VectorFormat.DEFAULT_SUFFIX;
        }
        return str;
    }

    public final Task zzb(Context context) {
        synchronized (this.zzc) {
            try {
                Task task = this.zzd;
                if (task != null) {
                    this.zze++;
                    return task.continueWithTask(zzhl.zza(), new Continuation() { // from class: com.google.android.gms.internal.time.zzbe
                        @Override // com.google.android.gms.tasks.Continuation
                        public final Object then(Task task2) {
                            int i2 = zzbj.zza;
                            return task2.isSuccessful() ? Tasks.forResult((zzbi) task2.getResult()) : zzca.zza(task2);
                        }
                    });
                }
                final zzah zzahVar = new zzah(context.getApplicationContext(), zzah.zza);
                this.zze = 1;
                Task taskContinueWithTask = zzahVar.zzc().continueWithTask(zzhl.zza(), new Continuation() { // from class: com.google.android.gms.internal.time.zzbf
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task2) {
                        return zzbj.zza(this.zza, zzahVar, task2);
                    }
                });
                this.zzd = taskContinueWithTask;
                return taskContinueWithTask.continueWithTask(zzhl.zza(), new Continuation() { // from class: com.google.android.gms.internal.time.zzbg
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task2) {
                        int i2 = zzbj.zza;
                        return task2.isSuccessful() ? Tasks.forResult((zzbi) task2.getResult()) : zzca.zza(task2);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
