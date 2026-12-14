package com.withpersona.sdk2.inquiry.shared.systemUiController;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class SystemUiController_Factory implements Factory<SystemUiController> {
    private final Provider<Boolean> controlNavigationBarProvider;
    private final Provider<Boolean> controlStatusBarProvider;

    private SystemUiController_Factory(Provider<Boolean> provider, Provider<Boolean> provider2) {
        this.controlNavigationBarProvider = provider;
        this.controlStatusBarProvider = provider2;
    }

    public static SystemUiController_Factory create(Provider<Boolean> provider, Provider<Boolean> provider2) {
        return new SystemUiController_Factory(provider, provider2);
    }

    public static SystemUiController newInstance(boolean z2, boolean z3) {
        return new SystemUiController(z2, z3);
    }

    @Override // javax.inject.Provider
    public SystemUiController get() {
        return newInstance(this.controlNavigationBarProvider.get().booleanValue(), this.controlStatusBarProvider.get().booleanValue());
    }
}
