package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzo implements ServiceConnection, zzr {
    public final /* synthetic */ zzq zza;
    public final HashMap zzb;
    public int zzc;
    public boolean zzd;

    @Nullable
    public IBinder zze;
    public final zzn zzf;
    public ComponentName zzg;

    public zzo(zzq zzqVar, zzn zznVar) {
        java.util.Objects.requireNonNull(zzqVar);
        this.zza = zzqVar;
        this.zzf = zznVar;
        this.zzb = new HashMap();
        this.zzc = 2;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzq zzqVar = this.zza;
        synchronized (zzqVar.zzb) {
            try {
                zzqVar.zzd.removeMessages(1, this.zzf);
                this.zze = iBinder;
                this.zzg = componentName;
                Iterator it = this.zzb.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.zzc = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzq zzqVar = this.zza;
        synchronized (zzqVar.zzb) {
            try {
                zzqVar.zzd.removeMessages(1, this.zzf);
                this.zze = null;
                this.zzg = componentName;
                Iterator it = this.zzb.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.zzc = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ConnectionResult zzj(String str, Executor executor) {
        try {
            Intent intentZza = zzah.zza(this.zza.zzc, this.zzf);
            this.zzc = 3;
            StrictMode.VmPolicy vmPolicyZza = com.google.android.gms.common.util.zzd.zza();
            try {
                zzq zzqVar = this.zza;
                ConnectionTracker connectionTracker = zzqVar.zzf;
                Context context = zzqVar.zzc;
                zzn zznVar = this.zzf;
                boolean zZzb = connectionTracker.zzb(context, str, intentZza, this, 4225, executor);
                this.zzd = zZzb;
                if (zZzb) {
                    zzqVar.zzd.sendMessageDelayed(zzqVar.zzd.obtainMessage(1, zznVar), zzqVar.zzh);
                    return ConnectionResult.RESULT_SUCCESS;
                }
                this.zzc = 2;
                try {
                    zzqVar.zzf.unbindService(zzqVar.zzc, this);
                } catch (IllegalArgumentException unused) {
                }
                return new ConnectionResult(null, null, 16);
            } finally {
                StrictMode.setVmPolicy(vmPolicyZza);
            }
        } catch (zzaf e2) {
            return e2.zza;
        }
    }
}
