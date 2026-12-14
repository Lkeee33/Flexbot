package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes15.dex */
public class TaskQueue {

    @GuardedBy("lock")
    public boolean zzb;
    public final Object zza = new Object();

    @GuardedBy("lock")
    public final ArrayDeque zzc = new ArrayDeque();
    public final AtomicReference zzd = new AtomicReference();

    public final void submit(@NonNull Runnable runnable, @NonNull Executor executor) {
        synchronized (this.zza) {
            try {
                if (this.zzb) {
                    this.zzc.add(new zzv(runnable, executor));
                } else {
                    this.zzb = true;
                    zzd(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzc() {
        synchronized (this.zza) {
            try {
                if (this.zzc.isEmpty()) {
                    this.zzb = false;
                    return;
                }
                zzv zzvVar = (zzv) this.zzc.remove();
                zzd(zzvVar.zzb, zzvVar.zza);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzd(final Runnable runnable, Executor executor) {
        try {
            executor.execute(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzt
                @Override // java.lang.Runnable
                public final void run() {
                    TaskQueue taskQueue = this.zza;
                    Preconditions.checkState(((Thread) taskQueue.zzd.getAndSet(Thread.currentThread())) == null);
                    try {
                        runnable.run();
                        taskQueue.zzd.set(null);
                        taskQueue.zzc();
                    } catch (Throwable th) {
                        try {
                            taskQueue.zzd.set(null);
                            taskQueue.zzc();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            zzc();
        }
    }
}
