package com.withpersona.sdk2.inquiry.shared;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class SharedModule_FileHelperFactory implements Factory<FileHelper> {
    public final Provider<RealFileHelper> fileHelperProvider;
    public final SharedModule module;

    public SharedModule_FileHelperFactory(SharedModule sharedModule, Provider<RealFileHelper> provider) {
        this.module = sharedModule;
        this.fileHelperProvider = provider;
    }

    public static SharedModule_FileHelperFactory create(SharedModule sharedModule, Provider<RealFileHelper> provider) {
        return new SharedModule_FileHelperFactory(sharedModule, provider);
    }

    public static FileHelper fileHelper(SharedModule sharedModule, RealFileHelper realFileHelper) {
        return (FileHelper) Preconditions.checkNotNullFromProvides(sharedModule.fileHelper(realFileHelper));
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return fileHelper(this.module, this.fileHelperProvider.get());
    }
}
