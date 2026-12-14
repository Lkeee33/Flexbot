package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class zzs {
    public final zzu zza;
    public final IntentFilter zzc;
    public final Context zzd;
    public final HashSet zzb = new HashSet();

    @Nullable
    public zzr zze = null;
    public volatile boolean zzf = false;

    public zzs(zzu zzuVar, IntentFilter intentFilter, Context context) {
        this.zza = zzuVar;
        this.zzc = intentFilter;
        this.zzd = zzbr.zza(context);
    }

    public final void zzf() {
        zzr zzrVar;
        if ((this.zzf || !this.zzb.isEmpty()) && this.zze == null) {
            zzr zzrVar2 = new zzr(this);
            this.zze = zzrVar2;
            this.zzd.registerReceiver(zzrVar2, this.zzc, 2);
        }
        if (this.zzf || !this.zzb.isEmpty() || (zzrVar = this.zze) == null) {
            return;
        }
        this.zzd.unregisterReceiver(zzrVar);
        this.zze = null;
    }
}
