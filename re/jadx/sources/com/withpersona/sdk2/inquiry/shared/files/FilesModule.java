package com.withpersona.sdk2.inquiry.shared.files;

import dagger.Module;
import dagger.Provides;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilesModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class FilesModule {
    public final SdkFilesManager sdkFilesManager;

    public FilesModule(SdkFilesManager sdkFilesManager) {
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.sdkFilesManager = sdkFilesManager;
    }

    @Provides
    public final SdkFilesManager provideSdkFilesManager() {
        return this.sdkFilesManager;
    }
}
