package com.amazon.rabbit.android.accesspoints.business.elockers;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class LoggingProviderImpl$$InjectAdapter extends Binding<LoggingProviderImpl> implements Provider<LoggingProviderImpl> {
    public LoggingProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accesspoints.business.elockers.LoggingProviderImpl", "members/com.amazon.rabbit.android.accesspoints.business.elockers.LoggingProviderImpl", false, LoggingProviderImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LoggingProviderImpl get() {
        return new LoggingProviderImpl();
    }
}
