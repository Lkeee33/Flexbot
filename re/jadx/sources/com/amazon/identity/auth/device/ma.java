package com.amazon.identity.auth.device;

import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class ma implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f2097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ja f2098b;

    public ma(ja jaVar, Bundle bundle) {
        this.f2098b = jaVar;
        this.f2097a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2098b.f1971g.onSuccess(this.f2097a);
        this.f2098b.f1973i.run();
        ja.i(this.f2098b);
    }
}
