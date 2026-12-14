package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultLauncher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.DocumentsSelectResultLauncher"})
public final class DocumentLaunchersModule_OpenDocumentsResultLauncherFactory implements Factory<ActivityResultLauncher<String[]>> {
    public final DocumentLaunchersModule module;

    public DocumentLaunchersModule_OpenDocumentsResultLauncherFactory(DocumentLaunchersModule documentLaunchersModule) {
        this.module = documentLaunchersModule;
    }

    public static DocumentLaunchersModule_OpenDocumentsResultLauncherFactory create(DocumentLaunchersModule documentLaunchersModule) {
        return new DocumentLaunchersModule_OpenDocumentsResultLauncherFactory(documentLaunchersModule);
    }

    public static ActivityResultLauncher<String[]> openDocumentsResultLauncher(DocumentLaunchersModule documentLaunchersModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(documentLaunchersModule.openDocumentsResultLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return openDocumentsResultLauncher(this.module);
    }
}
