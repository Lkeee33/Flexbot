package com.google.android.gms.internal.appset;

import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-appset@@16.0.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzj implements Runnable {
    public final /* synthetic */ zzl zza;

    public /* synthetic */ zzj(zzl zzlVar) {
        this.zza = zzlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzl zzlVar = this.zza;
        long jZza = zzlVar.zza();
        if (jZza != -1) {
            ((DefaultClock) DefaultClock.getInstance()).getClass();
            if (System.currentTimeMillis() > jZza) {
                zzl.zze(zzlVar.zzb);
            }
        }
    }
}
