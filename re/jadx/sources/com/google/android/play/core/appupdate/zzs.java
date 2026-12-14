package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.appupdate.internal.zzae;
import com.google.android.play.core.appupdate.internal.zzaf;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzs implements zzaf {
    public final zzk zza;
    public final zzaf zzb;

    public zzs(zzk zzkVar, zzaf zzafVar) {
        this.zza = zzkVar;
        this.zzb = zzafVar;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzaf
    public final Object zza() {
        Context context = (Context) ((zzi) this.zza.zza).zza;
        zzae.zza(context);
        return new zzr(context, (zzt) this.zzb.zza());
    }
}
