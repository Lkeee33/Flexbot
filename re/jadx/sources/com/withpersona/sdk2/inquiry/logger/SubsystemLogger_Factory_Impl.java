package com.withpersona.sdk2.inquiry.logger;

import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes19.dex */
@DaggerGenerated
public final class SubsystemLogger_Factory_Impl implements SubsystemLogger.Factory {
    public final C3243SubsystemLogger_Factory delegateFactory;

    public SubsystemLogger_Factory_Impl(C3243SubsystemLogger_Factory c3243SubsystemLogger_Factory) {
        this.delegateFactory = c3243SubsystemLogger_Factory;
    }

    public static Provider<SubsystemLogger.Factory> create(C3243SubsystemLogger_Factory c3243SubsystemLogger_Factory) {
        return InstanceFactory.create(new SubsystemLogger_Factory_Impl(c3243SubsystemLogger_Factory));
    }

    public static dagger.internal.Provider<SubsystemLogger.Factory> createFactoryProvider(C3243SubsystemLogger_Factory c3243SubsystemLogger_Factory) {
        return InstanceFactory.create(new SubsystemLogger_Factory_Impl(c3243SubsystemLogger_Factory));
    }

    @Override // com.withpersona.sdk2.inquiry.logger.SubsystemLogger.Factory
    public final SubsystemLogger create(String str) {
        return this.delegateFactory.get(str);
    }
}
