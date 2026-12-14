package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzr implements Runnable {
    public final /* synthetic */ HashSet zza;
    public final /* synthetic */ SplitCompat zzb;

    public zzr(SplitCompat splitCompat, HashSet hashSet) {
        this.zzb = splitCompat;
        this.zza = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzg(this.zza);
        } catch (Exception e2) {
            Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e2);
        }
    }
}
