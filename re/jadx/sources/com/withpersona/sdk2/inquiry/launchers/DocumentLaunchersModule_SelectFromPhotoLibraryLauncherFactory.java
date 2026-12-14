package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.DocumentsSelectFromPhotoLibraryLauncher"})
public final class DocumentLaunchersModule_SelectFromPhotoLibraryLauncherFactory implements Factory<ActivityResultLauncher<PickVisualMediaRequest>> {
    public final DocumentLaunchersModule module;

    public DocumentLaunchersModule_SelectFromPhotoLibraryLauncherFactory(DocumentLaunchersModule documentLaunchersModule) {
        this.module = documentLaunchersModule;
    }

    public static DocumentLaunchersModule_SelectFromPhotoLibraryLauncherFactory create(DocumentLaunchersModule documentLaunchersModule) {
        return new DocumentLaunchersModule_SelectFromPhotoLibraryLauncherFactory(documentLaunchersModule);
    }

    public static ActivityResultLauncher<PickVisualMediaRequest> selectFromPhotoLibraryLauncher(DocumentLaunchersModule documentLaunchersModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(documentLaunchersModule.selectFromPhotoLibraryLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return selectFromPhotoLibraryLauncher(this.module);
    }
}
