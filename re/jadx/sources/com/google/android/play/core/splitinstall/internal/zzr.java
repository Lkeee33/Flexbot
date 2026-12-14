package com.google.android.play.core.splitinstall.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.zzh;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzr extends BroadcastReceiver {
    public final /* synthetic */ zzs zza;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        com.google.android.play.core.splitinstall.zzx zzxVar = (com.google.android.play.core.splitinstall.zzx) this.zza;
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        SplitInstallSessionState splitInstallSessionStateZzd = SplitInstallSessionState.zzd(bundleExtra);
        zzxVar.zza.zza("ListenerRegistryBroadcastReceiver.onReceive: %s", splitInstallSessionStateZzd);
        zzh zzhVarZza = zzxVar.zze.zza();
        if (splitInstallSessionStateZzd.status() != 3 || zzhVarZza == null) {
            zzxVar.zzk(splitInstallSessionStateZzd);
        } else {
            zzhVarZza.zzd(splitInstallSessionStateZzd.zzc(), new com.google.android.play.core.splitinstall.zzv(zzxVar, splitInstallSessionStateZzd, intent, context));
        }
    }
}
