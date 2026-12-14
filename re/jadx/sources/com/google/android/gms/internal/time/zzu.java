package com.google.android.gms.internal.time;

import a.C0738d;
import android.content.Context;
import androidx.annotation.GuardedBy;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.time.Ticks;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzu implements zzax {
    public final zzao zza;
    public final zzbr zzb;
    public final C0738d zzc;
    public final Object zzd;

    @GuardedBy("lock")
    public final zzau zze;

    @GuardedBy("lock")
    public boolean zzf;

    public zzu(Context context, zzao zzaoVar, zzk zzkVar, Executor executor) {
        zzbr zzbrVar = new zzbr(context, zzkVar);
        C0738d c0738d = new C0738d(zzkVar);
        zzau zzauVar = new zzau(executor, zzcb.zza("BasicInternalTimeSignalSupplier"));
        this.zzd = new Object();
        this.zzb = zzbrVar;
        this.zza = zzaoVar;
        this.zzc = c0738d;
        this.zze = zzauVar;
    }

    public final String toString() {
        String str;
        synchronized (this.zzd) {
            str = "BasicInternalTimeSignalSupplier{parentInitializer=" + String.valueOf(this.zza) + ", tickerFactory=" + String.valueOf(this.zzc) + ", internalListenersManager=" + String.valueOf(this.zze) + ", timeSignalResultReceiver=" + String.valueOf(this.zzb) + ", disposed=" + this.zzf + VectorFormat.DEFAULT_SUFFIX;
        }
        return str;
    }

    @Override // com.google.android.gms.internal.time.zzax
    public final Task zza() {
        synchronized (this.zzd) {
            try {
                if (this.zzf) {
                    return Tasks.forResult(null);
                }
                zzb();
                return this.zza.zzb();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzb() {
        synchronized (this.zzd) {
            this.zze.zze();
            this.zzb.zza();
            this.zzf = true;
        }
    }

    public final void zzc(zzq zzqVar) {
        Object obj;
        synchronized (this.zzd) {
            try {
                if (this.zzf) {
                    return;
                }
                C0738d c0738d = this.zzc;
                zzo zzoVar = zzqVar.zzc;
                if (zzoVar.zza != 1) {
                    c0738d.getClass();
                    throw new IllegalArgumentException(String.format("Unknown ticker type: %d. Use one of the values defined at ParcelableTicks.TickerType", 0));
                }
                zzaw zzawVar = new zzaw(zzqVar.zza, zzqVar.zzb, Ticks.zzb((zzai) c0738d.f248a, zzoVar.zzb), zzqVar.zzd, zzqVar.zze);
                zzau zzauVar = this.zze;
                synchronized (zzauVar) {
                    obj = zzauVar.zzd;
                }
                zzaw zzawVar2 = (zzaw) obj;
                if (zzawVar2 != null) {
                    Ticks ticks = zzawVar2.zzc;
                    Ticks ticks2 = zzawVar.zzc;
                    if (ticks.zza != ticks2.zza) {
                        throw new IllegalArgumentException("Ticks must be from the same origin");
                    }
                    if (ticks.zzb > ticks2.zzb) {
                        return;
                    }
                }
                this.zze.zzf(zzawVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.zzax
    public final void zzd(zzbc zzbcVar) {
        int size;
        synchronized (this.zzd) {
            try {
                if (this.zzf) {
                    throw new IllegalStateException("dispose() has been called");
                }
                zzau zzauVar = this.zze;
                synchronized (zzauVar) {
                    size = zzauVar.zza.size();
                }
                if (size != 0) {
                    throw new IllegalStateException("Listener already set");
                }
                zzau zzauVar2 = this.zze;
                Objects.requireNonNull(zzbcVar);
                zzauVar2.zzd(zzbcVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
