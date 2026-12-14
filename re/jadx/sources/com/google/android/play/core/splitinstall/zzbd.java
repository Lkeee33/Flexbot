package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.zzca;
import com.google.android.play.core.splitinstall.internal.zzcb;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzbd implements zzcb {
    public final zzad zza;

    public zzbd(zzad zzadVar) {
        this.zza = zzadVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    public final Object zza() {
        Context context = this.zza.zza.zza;
        zzca.zza(context);
        return new zzbc(context, context.getPackageName());
    }
}
