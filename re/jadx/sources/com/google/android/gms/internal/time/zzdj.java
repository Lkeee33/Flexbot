package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzdj implements Runnable {
    public final /* synthetic */ zzdi zza;
    public final /* synthetic */ zzdk zzb;

    public zzdj(zzdk zzdkVar, zzdi zzdiVar) {
        this.zza = zzdiVar;
        this.zzb = zzdkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.remove(this.zza);
    }
}
