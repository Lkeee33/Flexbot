package com.google.android.play.core.review.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzp extends zzj {
    public final /* synthetic */ IBinder zza;
    public final /* synthetic */ zzs zzb;

    public zzp(zzs zzsVar, IBinder iBinder) {
        this.zzb = zzsVar;
        this.zza = iBinder;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void zza() {
        zzs zzsVar = this.zzb;
        zzsVar.zza.zzn = zze.zzb(this.zza);
        zzt.zzn(zzsVar.zza);
        zzsVar.zza.zzh = false;
        Iterator it = zzsVar.zza.zze.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        zzsVar.zza.zze.clear();
    }
}
