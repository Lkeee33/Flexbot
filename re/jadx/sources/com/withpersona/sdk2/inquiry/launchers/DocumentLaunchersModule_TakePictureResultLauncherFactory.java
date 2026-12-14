package com.withpersona.sdk2.inquiry.launchers;

import android.net.Uri;
import androidx.activity.result.ActivityResultLauncher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.PictureLaunchResultLauncher"})
public final class DocumentLaunchersModule_TakePictureResultLauncherFactory implements Factory<ActivityResultLauncher<Uri>> {
    public final DocumentLaunchersModule module;

    public DocumentLaunchersModule_TakePictureResultLauncherFactory(DocumentLaunchersModule documentLaunchersModule) {
        this.module = documentLaunchersModule;
    }

    public static DocumentLaunchersModule_TakePictureResultLauncherFactory create(DocumentLaunchersModule documentLaunchersModule) {
        return new DocumentLaunchersModule_TakePictureResultLauncherFactory(documentLaunchersModule);
    }

    public static ActivityResultLauncher<Uri> takePictureResultLauncher(DocumentLaunchersModule documentLaunchersModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(documentLaunchersModule.takePictureResultLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return takePictureResultLauncher(this.module);
    }
}
