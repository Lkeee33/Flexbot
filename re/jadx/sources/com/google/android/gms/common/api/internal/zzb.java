package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzb implements Runnable {
    public final /* synthetic */ LifecycleCallback zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzc zzc;

    public zzb(zzc zzcVar, LifecycleCallback lifecycleCallback, String str) {
        this.zza = lifecycleCallback;
        this.zzb = str;
        this.zzc = zzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzc zzcVar = this.zzc;
        int i2 = zzcVar.zzb;
        LifecycleCallback lifecycleCallback = this.zza;
        if (i2 > 0) {
            Bundle bundle = zzcVar.zzc;
            lifecycleCallback.onCreate(bundle != null ? bundle.getBundle(this.zzb) : null);
        }
        if (zzcVar.zzb >= 2) {
            lifecycleCallback.onStart();
        }
        if (zzcVar.zzb >= 3) {
            lifecycleCallback.onResume();
        }
        if (zzcVar.zzb >= 4) {
            lifecycleCallback.onStop();
        }
    }
}
