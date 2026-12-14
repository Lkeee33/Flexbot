package com.google.androidbrowserhelper.trusted;

import androidx.browser.trusted.TrustedWebActivityIntentBuilder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class TwaLauncher$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ TwaLauncher f$0;
    public final /* synthetic */ TrustedWebActivityIntentBuilder f$1;
    public final /* synthetic */ LauncherActivity$$ExternalSyntheticLambda0 f$2;

    public /* synthetic */ TwaLauncher$$ExternalSyntheticLambda4(TwaLauncher twaLauncher, TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder, LauncherActivity$$ExternalSyntheticLambda0 launcherActivity$$ExternalSyntheticLambda0) {
        this.f$0 = twaLauncher;
        this.f$1 = trustedWebActivityIntentBuilder;
        this.f$2 = launcherActivity$$ExternalSyntheticLambda0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.launchWhenSplashScreenReady(this.f$1, this.f$2);
    }
}
