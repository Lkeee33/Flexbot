package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzt extends zzn {
    public final /* synthetic */ IBinder zza;
    public final /* synthetic */ zzw zzb;

    public zzt(zzw zzwVar, IBinder iBinder) {
        this.zzb = zzwVar;
        this.zza = iBinder;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzn
    public final void zza() {
        zzw zzwVar = this.zzb;
        zzwVar.zza.zzn = zze.zzb(this.zza);
        zzx.zzq(zzwVar.zza);
        zzwVar.zza.zzh = false;
        Iterator it = zzwVar.zza.zze.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        zzwVar.zza.zze.clear();
    }
}
