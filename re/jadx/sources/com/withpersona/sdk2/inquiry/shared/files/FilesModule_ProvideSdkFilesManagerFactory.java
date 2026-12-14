package com.withpersona.sdk2.inquiry.shared.files;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FilesModule_ProvideSdkFilesManagerFactory implements Factory<SdkFilesManager> {
    public final FilesModule module;

    public FilesModule_ProvideSdkFilesManagerFactory(FilesModule filesModule) {
        this.module = filesModule;
    }

    public static FilesModule_ProvideSdkFilesManagerFactory create(FilesModule filesModule) {
        return new FilesModule_ProvideSdkFilesManagerFactory(filesModule);
    }

    public static SdkFilesManager provideSdkFilesManager(FilesModule filesModule) {
        return (SdkFilesManager) Preconditions.checkNotNullFromProvides(filesModule.provideSdkFilesManager());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return provideSdkFilesManager(this.module);
    }
}
