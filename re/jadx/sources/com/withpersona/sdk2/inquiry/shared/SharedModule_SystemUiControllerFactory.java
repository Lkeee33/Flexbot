package com.withpersona.sdk2.inquiry.shared;

import com.withpersona.sdk2.inquiry.shared.systemUiController.SystemUiController;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class SharedModule_SystemUiControllerFactory implements Factory<SystemUiController> {
    public final SharedModule module;

    public SharedModule_SystemUiControllerFactory(SharedModule sharedModule) {
        this.module = sharedModule;
    }

    public static SharedModule_SystemUiControllerFactory create(SharedModule sharedModule) {
        return new SharedModule_SystemUiControllerFactory(sharedModule);
    }

    public static SystemUiController systemUiController(SharedModule sharedModule) {
        return (SystemUiController) Preconditions.checkNotNullFromProvides(sharedModule.systemUiController());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return systemUiController(this.module);
    }
}
