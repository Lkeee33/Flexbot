package com.google.android.gms.internal.time;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzfs extends zzep {
    public final String zza;

    public zzfs(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.time.zzep
    public void zza(RuntimeException runtimeException, zzdf zzdfVar) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }
}
