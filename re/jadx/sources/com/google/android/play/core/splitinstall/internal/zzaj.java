package com.google.android.play.core.splitinstall.internal;

import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzaj implements Runnable {
    public final /* synthetic */ List zza;
    public final /* synthetic */ com.google.android.play.core.splitinstall.zzf zzb;
    public final /* synthetic */ zzak zzc;

    public zzaj(zzak zzakVar, List list, com.google.android.play.core.splitinstall.zzf zzfVar) {
        this.zzc = zzakVar;
        this.zza = list;
        this.zzb = zzfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        List list = this.zza;
        com.google.android.play.core.splitinstall.zzf zzfVar = this.zzb;
        zzak zzakVar = this.zzc;
        try {
            zzam zzamVar = zzakVar.zzc;
            zzamVar.getClass();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = true;
                    break;
                }
                if (!zzamVar.zza.zzg(((Intent) it.next()).getStringExtra("split_id")).exists()) {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                zzak.zzc(zzakVar, zzfVar);
            } else {
                zzak.zzb(zzakVar, list, zzfVar);
            }
        } catch (Exception e2) {
            Log.e("SplitCompat", "Error checking verified files.", e2);
            zzfVar.zzb(-11);
        }
    }
}
