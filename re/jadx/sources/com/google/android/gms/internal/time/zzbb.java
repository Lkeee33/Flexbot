package com.google.android.gms.internal.time;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzbb {

    @GuardedBy("this")
    public final HashSet zza;
    public final Executor zzb;
    public final zzcc zzc;

    @Nullable
    @GuardedBy("this")
    public Object zzd;

    public zzbb(Executor executor, zzcb zzcbVar) {
        Objects.requireNonNull(executor);
        this.zzb = executor;
        this.zza = new HashSet();
        Objects.requireNonNull(zzcbVar);
        this.zzc = zzcd.zza(zzcbVar);
    }

    public final String toString() {
        String str;
        synchronized (this) {
            str = "ListenersManager{@" + System.identityHashCode(this) + " logId=" + ((zzce) this.zzc).zzb() + ", listeners=" + this.zza.toString() + VectorFormat.DEFAULT_SUFFIX;
        }
        return str;
    }

    public abstract void zza(Object obj, Object obj2);

    public final void zzd(final Object obj) {
        synchronized (this) {
            try {
                this.zza.add(obj);
                final Object obj2 = this.zzd;
                if (obj2 != null) {
                    this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.time.zzba
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zza(obj, obj2);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zze() {
        synchronized (this) {
            this.zzd = null;
            this.zza.clear();
        }
    }

    public final void zzf(final Object obj) {
        synchronized (this) {
            try {
                zze zzeVar = zzaj.zza;
                zzeVar.getClass();
                Level level = Level.FINE;
                zzeVar.zza(level).zzo(this.zzc, Integer.valueOf(this.zza.size()), obj);
                if (Objects.equals(this.zzd, obj)) {
                    zzeVar.zza(level).zzn(this.zzc, obj, "[ListenersManager(%s)] Skipping notification for newValue=%s, it is the same as previously notified.");
                    return;
                }
                this.zzd = obj;
                ArrayList arrayList = new ArrayList(this.zza);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    final Object obj2 = arrayList.get(i2);
                    this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.time.zzaz
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zza(obj2, obj);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
