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
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.DocumentSelectResultLauncher"})
public final class DocumentSelectLauncherModule_OpenDocumentResultLauncherFactory implements Factory<ActivityResultLauncher<String[]>> {
    public final DocumentSelectLauncherModule module;

    public DocumentSelectLauncherModule_OpenDocumentResultLauncherFactory(DocumentSelectLauncherModule documentSelectLauncherModule) {
        this.module = documentSelectLauncherModule;
    }

    public static DocumentSelectLauncherModule_OpenDocumentResultLauncherFactory create(DocumentSelectLauncherModule documentSelectLauncherModule) {
        return new DocumentSelectLauncherModule_OpenDocumentResultLauncherFactory(documentSelectLauncherModule);
    }

    public static ActivityResultLauncher<String[]> openDocumentResultLauncher(DocumentSelectLauncherModule documentSelectLauncherModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(documentSelectLauncherModule.openDocumentResultLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return openDocumentResultLauncher(this.module);
    }
}
