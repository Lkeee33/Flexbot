package com.google.android.play.integrity.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class ab implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ac f3280a;

    public /* synthetic */ ab(ac acVar) {
        this.f3280a = acVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ac acVar = this.f3280a;
        acVar.f3283c.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        acVar.c().post(new y(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ac acVar = this.f3280a;
        acVar.f3283c.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        acVar.c().post(new z(this));
    }
}
