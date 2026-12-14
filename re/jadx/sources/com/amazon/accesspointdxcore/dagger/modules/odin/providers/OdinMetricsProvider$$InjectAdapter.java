package com.amazon.accesspointdxcore.dagger.modules.odin.providers;

import com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class OdinMetricsProvider$$InjectAdapter extends Binding<OdinMetricsProvider> implements Provider<OdinMetricsProvider> {
    private Binding<MetricsProvider> metricsProvider;

    public OdinMetricsProvider$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.dagger.modules.odin.providers.OdinMetricsProvider", "members/com.amazon.accesspointdxcore.dagger.modules.odin.providers.OdinMetricsProvider", true, OdinMetricsProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.metricsProvider = linker.requestBinding("com.amazon.accesspointdxcore.interfaces.providers.MetricsProvider", OdinMetricsProvider.class, OdinMetricsProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public OdinMetricsProvider get() {
        return new OdinMetricsProvider(this.metricsProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.metricsProvider);
    }
}
