package com.google.android.gms.internal.time;

import androidx.core.util.Consumer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class zzt implements Consumer {
    public final /* synthetic */ zzu zza;

    public /* synthetic */ zzt(zzu zzuVar) {
        this.zza = zzuVar;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        this.zza.zzc((zzq) obj);
    }
}
