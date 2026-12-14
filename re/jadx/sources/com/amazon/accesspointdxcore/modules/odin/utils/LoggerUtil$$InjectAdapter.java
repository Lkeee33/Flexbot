package com.amazon.accesspointdxcore.modules.odin.utils;

import com.amazon.accesspointdx.common.interfaces.LoggingProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class LoggerUtil$$InjectAdapter extends Binding<LoggerUtil> implements Provider<LoggerUtil> {
    private Binding<ExtendedLogger> extendedLogger;
    private Binding<LoggingProvider> loggingProvider;

    public LoggerUtil$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil", "members/com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil", true, LoggerUtil.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.loggingProvider = linker.requestBinding("com.amazon.accesspointdx.common.interfaces.LoggingProvider", LoggerUtil.class, LoggerUtil$$InjectAdapter.class.getClassLoader());
        this.extendedLogger = linker.requestBinding("com.amazon.accesspointdxcore.modules.odin.utils.ExtendedLogger", LoggerUtil.class, LoggerUtil$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LoggerUtil get() {
        return new LoggerUtil(this.loggingProvider.get(), this.extendedLogger.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.loggingProvider);
        set.add(this.extendedLogger);
    }
}
