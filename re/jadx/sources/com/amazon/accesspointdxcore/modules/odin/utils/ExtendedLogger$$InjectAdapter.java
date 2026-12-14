package com.amazon.accesspointdxcore.modules.odin.utils;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class ExtendedLogger$$InjectAdapter extends Binding<ExtendedLogger> implements Provider<ExtendedLogger> {
    private Binding<MetricsUtil> metricsUtil;

    public ExtendedLogger$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.utils.ExtendedLogger", "members/com.amazon.accesspointdxcore.modules.odin.utils.ExtendedLogger", true, ExtendedLogger.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.metricsUtil = linker.requestBinding("com.amazon.accesspointdxcore.modules.odin.utils.MetricsUtil", ExtendedLogger.class, ExtendedLogger$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ExtendedLogger get() {
        return new ExtendedLogger(this.metricsUtil.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.metricsUtil);
    }
}
