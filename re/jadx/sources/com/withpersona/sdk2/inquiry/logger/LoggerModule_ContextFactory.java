package com.withpersona.sdk2.inquiry.logger;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class LoggerModule_ContextFactory implements Factory<Context> {
    public final LoggerModule module;

    public LoggerModule_ContextFactory(LoggerModule loggerModule) {
        this.module = loggerModule;
    }

    public static Context context(LoggerModule loggerModule) {
        return (Context) Preconditions.checkNotNullFromProvides(loggerModule.context());
    }

    public static LoggerModule_ContextFactory create(LoggerModule loggerModule) {
        return new LoggerModule_ContextFactory(loggerModule);
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return context(this.module);
    }
}
