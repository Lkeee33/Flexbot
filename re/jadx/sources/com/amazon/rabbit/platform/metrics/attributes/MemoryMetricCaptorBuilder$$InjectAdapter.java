package com.amazon.rabbit.platform.metrics.attributes;

import com.amazon.rabbit.platform.metrics.device.MemoryStatsManager;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class MemoryMetricCaptorBuilder$$InjectAdapter extends Binding<MemoryMetricCaptorBuilder> implements Provider<MemoryMetricCaptorBuilder>, MembersInjector<MemoryMetricCaptorBuilder> {
    private Binding<MemoryStatsManager> memoryStatsManager;

    public MemoryMetricCaptorBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.platform.metrics.attributes.MemoryMetricCaptorBuilder", "members/com.amazon.rabbit.platform.metrics.attributes.MemoryMetricCaptorBuilder", false, MemoryMetricCaptorBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.memoryStatsManager = linker.requestBinding("com.amazon.rabbit.platform.metrics.device.MemoryStatsManager", MemoryMetricCaptorBuilder.class, MemoryMetricCaptorBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MemoryMetricCaptorBuilder get() {
        MemoryMetricCaptorBuilder memoryMetricCaptorBuilder = new MemoryMetricCaptorBuilder();
        injectMembers(memoryMetricCaptorBuilder);
        return memoryMetricCaptorBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.memoryStatsManager);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(MemoryMetricCaptorBuilder memoryMetricCaptorBuilder) {
        memoryMetricCaptorBuilder.memoryStatsManager = this.memoryStatsManager.get();
    }
}
