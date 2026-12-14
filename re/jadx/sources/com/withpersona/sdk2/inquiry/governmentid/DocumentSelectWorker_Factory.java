package com.withpersona.sdk2.inquiry.governmentid;

import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import com.withpersona.sdk2.inquiry.shared.files.SdkFilesManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.DocumentSelectResultLauncher"})
public final class DocumentSelectWorker_Factory implements Factory<DocumentSelectWorker> {
    private final Provider<Context> contextProvider;
    private final Provider<ActivityResultLauncher<String[]>> openDocumentLauncherProvider;
    private final Provider<SdkFilesManager> sdkFilesManagerProvider;

    private DocumentSelectWorker_Factory(Provider<ActivityResultLauncher<String[]>> provider, Provider<Context> provider2, Provider<SdkFilesManager> provider3) {
        this.openDocumentLauncherProvider = provider;
        this.contextProvider = provider2;
        this.sdkFilesManagerProvider = provider3;
    }

    public static DocumentSelectWorker_Factory create(Provider<ActivityResultLauncher<String[]>> provider, Provider<Context> provider2, Provider<SdkFilesManager> provider3) {
        return new DocumentSelectWorker_Factory(provider, provider2, provider3);
    }

    public static DocumentSelectWorker newInstance(ActivityResultLauncher<String[]> activityResultLauncher, Context context, SdkFilesManager sdkFilesManager) {
        return new DocumentSelectWorker(activityResultLauncher, context, sdkFilesManager);
    }

    @Override // javax.inject.Provider
    public DocumentSelectWorker get() {
        return newInstance(this.openDocumentLauncherProvider.get(), this.contextProvider.get(), this.sdkFilesManagerProvider.get());
    }
}
