package com.google.android.gms.internal.playcore_age_signals;

import android.os.IBinder;
import com.google.android.play.agesignals.protocol.IAgeSignalsService;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzk extends zze {
    public final /* synthetic */ IBinder zza;
    public final /* synthetic */ zzm zzb;

    public zzk(zzm zzmVar, IBinder iBinder) {
        this.zza = iBinder;
        this.zzb = zzmVar;
    }

    @Override // com.google.android.gms.internal.playcore_age_signals.zze
    public final void zzb() {
        IAgeSignalsService iAgeSignalsServiceAsInterface = IAgeSignalsService.Stub.asInterface(this.zza);
        zzo zzoVar = this.zzb.zza;
        zzoVar.zzn = iAgeSignalsServiceAsInterface;
        zzo.zzr(zzoVar);
        zzoVar.zzh = false;
        Iterator it = zzoVar.zze.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        zzoVar.zze.clear();
    }
}
