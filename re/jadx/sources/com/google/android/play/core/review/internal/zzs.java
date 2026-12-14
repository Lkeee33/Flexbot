package com.google.android.play.core.review.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzs implements ServiceConnection {
    public final /* synthetic */ zzt zza;

    public /* synthetic */ zzs(zzt zztVar) {
        this.zza = zztVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzt zztVar = this.zza;
        zztVar.zzc.zzd("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        zztVar.zzc().post(new zzp(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzt zztVar = this.zza;
        zztVar.zzc.zzd("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        zztVar.zzc().post(new zzq(this));
    }
}
