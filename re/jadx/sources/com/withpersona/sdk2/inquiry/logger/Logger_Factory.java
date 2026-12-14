package com.withpersona.sdk2.inquiry.logger;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Logger_Factory implements Factory<Logger> {
    private final Provider<Context> contextProvider;

    private Logger_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static Logger_Factory create(Provider<Context> provider) {
        return new Logger_Factory(provider);
    }

    public static Logger newInstance(Context context) {
        return new Logger(context);
    }

    @Override // javax.inject.Provider
    public Logger get() {
        return newInstance(this.contextProvider.get());
    }
}
