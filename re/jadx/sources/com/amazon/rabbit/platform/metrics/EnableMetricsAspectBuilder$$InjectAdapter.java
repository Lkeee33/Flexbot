package com.amazon.rabbit.platform.metrics;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class EnableMetricsAspectBuilder$$InjectAdapter extends Binding<EnableMetricsAspectBuilder> implements Provider<EnableMetricsAspectBuilder>, MembersInjector<EnableMetricsAspectBuilder> {
    private Binding<PlatformEventManager> eventManager;

    public EnableMetricsAspectBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.platform.metrics.EnableMetricsAspectBuilder", "members/com.amazon.rabbit.platform.metrics.EnableMetricsAspectBuilder", false, EnableMetricsAspectBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventManager = linker.requestBinding("com.amazon.rabbit.platform.metrics.PlatformEventManager", EnableMetricsAspectBuilder.class, EnableMetricsAspectBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EnableMetricsAspectBuilder get() {
        EnableMetricsAspectBuilder enableMetricsAspectBuilder = new EnableMetricsAspectBuilder();
        injectMembers(enableMetricsAspectBuilder);
        return enableMetricsAspectBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.eventManager);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(EnableMetricsAspectBuilder enableMetricsAspectBuilder) {
        enableMetricsAspectBuilder.eventManager = this.eventManager.get();
    }
}
