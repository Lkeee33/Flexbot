package com.amazon.accesspointdxcore.modules.odin.utils;

import com.amazon.accesspointdx.common.interfaces.MetricsProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class MetricsUtil$$InjectAdapter extends Binding<MetricsUtil> implements Provider<MetricsUtil> {
    private Binding<MetricsProvider> metricsProvider;

    public MetricsUtil$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.utils.MetricsUtil", "members/com.amazon.accesspointdxcore.modules.odin.utils.MetricsUtil", true, MetricsUtil.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.metricsProvider = linker.requestBinding("@javax.inject.Named(value=ODIN_METRICS_PROVIDER)/com.amazon.accesspointdx.common.interfaces.MetricsProvider", MetricsUtil.class, MetricsUtil$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MetricsUtil get() {
        return new MetricsUtil(this.metricsProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.metricsProvider);
    }
}
