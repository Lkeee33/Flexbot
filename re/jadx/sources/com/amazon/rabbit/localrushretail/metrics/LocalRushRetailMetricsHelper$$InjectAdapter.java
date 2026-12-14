package com.amazon.rabbit.localrushretail.metrics;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class LocalRushRetailMetricsHelper$$InjectAdapter extends Binding<LocalRushRetailMetricsHelper> implements Provider<LocalRushRetailMetricsHelper> {
    private Binding<IRabbitEventClient> eventClient;

    public LocalRushRetailMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.localrushretail.metrics.LocalRushRetailMetricsHelper", "members/com.amazon.rabbit.localrushretail.metrics.LocalRushRetailMetricsHelper", false, LocalRushRetailMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", LocalRushRetailMetricsHelper.class, LocalRushRetailMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalRushRetailMetricsHelper get() {
        return new LocalRushRetailMetricsHelper(this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eventClient);
    }
}
