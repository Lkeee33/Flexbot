package com.withpersona.sdk2.inquiry.jpmynumber;

import androidx.activity.result.ActivityResultLauncher;
import com.withpersona.sdk2.inquiry.launchers.ReusableActivityResultLauncher;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcReaderLauncherModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class JpMyNumberNfcReaderLauncherModule {
    public final ActivityResultLauncher<JpMyNumberNfcReaderConfig> jpMyNumberNfcReaderLauncher;

    public JpMyNumberNfcReaderLauncherModule(ReusableActivityResultLauncher jpMyNumberNfcReaderLauncher) {
        Intrinsics.checkNotNullParameter(jpMyNumberNfcReaderLauncher, "jpMyNumberNfcReaderLauncher");
        this.jpMyNumberNfcReaderLauncher = jpMyNumberNfcReaderLauncher;
    }

    @Provides
    @Singleton
    public final ActivityResultLauncher<JpMyNumberNfcReaderConfig> jpMyNumberNfcReaderLauncher() {
        return this.jpMyNumberNfcReaderLauncher;
    }
}
