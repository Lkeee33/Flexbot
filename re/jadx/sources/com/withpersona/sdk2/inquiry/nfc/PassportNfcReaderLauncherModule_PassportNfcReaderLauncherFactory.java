package com.withpersona.sdk2.inquiry.nfc;

import androidx.activity.result.ActivityResultLauncher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.nfc.PassportNfcReaderLauncher"})
public final class PassportNfcReaderLauncherModule_PassportNfcReaderLauncherFactory implements Factory<ActivityResultLauncher<PassportNfcReaderConfig>> {
    public final PassportNfcReaderLauncherModule module;

    public PassportNfcReaderLauncherModule_PassportNfcReaderLauncherFactory(PassportNfcReaderLauncherModule passportNfcReaderLauncherModule) {
        this.module = passportNfcReaderLauncherModule;
    }

    public static PassportNfcReaderLauncherModule_PassportNfcReaderLauncherFactory create(PassportNfcReaderLauncherModule passportNfcReaderLauncherModule) {
        return new PassportNfcReaderLauncherModule_PassportNfcReaderLauncherFactory(passportNfcReaderLauncherModule);
    }

    public static ActivityResultLauncher<PassportNfcReaderConfig> passportNfcReaderLauncher(PassportNfcReaderLauncherModule passportNfcReaderLauncherModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(passportNfcReaderLauncherModule.passportNfcReaderLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return passportNfcReaderLauncher(this.module);
    }
}
