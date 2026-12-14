package com.withpersona.sdk2.inquiry.logger;

import dagger.internal.DaggerGenerated;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.logger.SubsystemLogger_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C3243SubsystemLogger_Factory {
    private final Provider<Logger> loggerProvider;

    private C3243SubsystemLogger_Factory(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static C3243SubsystemLogger_Factory create(Provider<Logger> provider) {
        return new C3243SubsystemLogger_Factory(provider);
    }

    public static SubsystemLogger newInstance(Logger logger, String str) {
        return new SubsystemLogger(logger, str);
    }

    public SubsystemLogger get(String str) {
        return newInstance(this.loggerProvider.get(), str);
    }
}
