package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzab extends zzv {
    public final /* synthetic */ IBinder zza;
    public final /* synthetic */ zzae zzb;

    public zzab(zzae zzaeVar, IBinder iBinder) {
        this.zzb = zzaeVar;
        this.zza = iBinder;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzv
    public final void zzc() {
        zzae zzaeVar = this.zzb;
        zzaeVar.zza.zzn = zzbn.zzb(this.zza);
        zzaf.zzq(zzaeVar.zza);
        zzaeVar.zza.zzh = false;
        Iterator it = zzaeVar.zza.zze.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        zzaeVar.zza.zze.clear();
    }
}
