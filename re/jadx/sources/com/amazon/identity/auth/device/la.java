package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.MAPAccountManager;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class la implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f2067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ja f2068b;

    public la(ja jaVar, Bundle bundle) {
        this.f2068b = jaVar;
        this.f2067a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2068b.f1974j) {
            this.f2068b.f1970f.putBundle(MAPAccountManager.PROFILE_PICKER_RESULT_BUNDLE_KEY, this.f2067a);
            ja jaVar = this.f2068b;
            pc.a(new ma(jaVar, jaVar.f1970f));
        } else {
            ja jaVar2 = this.f2068b;
            Bundle bundle = this.f2067a;
            jaVar2.getClass();
            pc.a(new na(jaVar2, bundle));
        }
    }
}
