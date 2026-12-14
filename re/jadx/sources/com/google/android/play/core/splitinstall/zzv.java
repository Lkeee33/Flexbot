package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzv implements zzf {
    public final /* synthetic */ SplitInstallSessionState zza;
    public final /* synthetic */ Intent zzb;
    public final /* synthetic */ Context zzc;
    public final /* synthetic */ zzx zzd;

    public zzv(zzx zzxVar, SplitInstallSessionState splitInstallSessionState, Intent intent, Context context) {
        this.zzd = zzxVar;
        this.zza = splitInstallSessionState;
        this.zzb = intent;
        this.zzc = context;
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zza() {
        zzx zzxVar = this.zzd;
        zzxVar.zzd.post(new zzw(zzxVar, this.zza, 5, 0));
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzb(int i2) {
        SplitInstallSessionState splitInstallSessionState = this.zza;
        zzx zzxVar = this.zzd;
        zzxVar.zzd.post(new zzw(zzxVar, splitInstallSessionState, 6, i2));
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzc() {
        Intent intent = this.zzb;
        if (intent.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.zzd.zza.zzb("Splits copied and verified more than once.", new Object[0]);
        } else {
            intent.putExtra("triggered_from_app_after_verification", true);
            this.zzc.sendBroadcast(intent);
        }
    }
}
