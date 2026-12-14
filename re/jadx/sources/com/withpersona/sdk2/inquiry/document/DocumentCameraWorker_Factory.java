package com.withpersona.sdk2.inquiry.document;

import android.content.Context;
import android.net.Uri;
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
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.PictureLaunchResultLauncher"})
public final class DocumentCameraWorker_Factory implements Factory<DocumentCameraWorker> {
    private final Provider<Context> contextProvider;
    private final Provider<ActivityResultLauncher<Uri>> pictureLauncherProvider;
    private final Provider<SdkFilesManager> sdkFilesManagerProvider;

    private DocumentCameraWorker_Factory(Provider<ActivityResultLauncher<Uri>> provider, Provider<Context> provider2, Provider<SdkFilesManager> provider3) {
        this.pictureLauncherProvider = provider;
        this.contextProvider = provider2;
        this.sdkFilesManagerProvider = provider3;
    }

    public static DocumentCameraWorker_Factory create(Provider<ActivityResultLauncher<Uri>> provider, Provider<Context> provider2, Provider<SdkFilesManager> provider3) {
        return new DocumentCameraWorker_Factory(provider, provider2, provider3);
    }

    public static DocumentCameraWorker newInstance(ActivityResultLauncher<Uri> activityResultLauncher, Context context, SdkFilesManager sdkFilesManager) {
        return new DocumentCameraWorker(activityResultLauncher, context, sdkFilesManager);
    }

    @Override // javax.inject.Provider
    public DocumentCameraWorker get() {
        return newInstance(this.pictureLauncherProvider.get(), this.contextProvider.get(), this.sdkFilesManagerProvider.get());
    }
}
