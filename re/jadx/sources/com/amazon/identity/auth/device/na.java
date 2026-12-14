package com.amazon.identity.auth.device;

import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class na implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f2144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ja f2145b;

    public na(ja jaVar, Bundle bundle) {
        this.f2145b = jaVar;
        this.f2144a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2145b.f1971g.onError(this.f2144a);
        this.f2145b.f1973i.run();
        ja.i(this.f2145b);
    }
}
