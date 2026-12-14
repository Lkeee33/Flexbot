package com.withpersona.sdk2.inquiry.jpmynumber;

import androidx.activity.result.ActivityResultLauncher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.jpmynumber.JpMyNumberNfcReaderLauncher"})
public final class JpMyNumberNfcReaderLauncherModule_JpMyNumberNfcReaderLauncherFactory implements Factory<ActivityResultLauncher<JpMyNumberNfcReaderConfig>> {
    public final JpMyNumberNfcReaderLauncherModule module;

    public JpMyNumberNfcReaderLauncherModule_JpMyNumberNfcReaderLauncherFactory(JpMyNumberNfcReaderLauncherModule jpMyNumberNfcReaderLauncherModule) {
        this.module = jpMyNumberNfcReaderLauncherModule;
    }

    public static JpMyNumberNfcReaderLauncherModule_JpMyNumberNfcReaderLauncherFactory create(JpMyNumberNfcReaderLauncherModule jpMyNumberNfcReaderLauncherModule) {
        return new JpMyNumberNfcReaderLauncherModule_JpMyNumberNfcReaderLauncherFactory(jpMyNumberNfcReaderLauncherModule);
    }

    public static ActivityResultLauncher<JpMyNumberNfcReaderConfig> jpMyNumberNfcReaderLauncher(JpMyNumberNfcReaderLauncherModule jpMyNumberNfcReaderLauncherModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(jpMyNumberNfcReaderLauncherModule.jpMyNumberNfcReaderLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return jpMyNumberNfcReaderLauncher(this.module);
    }
}
