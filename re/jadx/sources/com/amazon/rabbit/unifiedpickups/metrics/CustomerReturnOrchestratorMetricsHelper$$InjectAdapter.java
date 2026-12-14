package com.amazon.rabbit.unifiedpickups.metrics;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class CustomerReturnOrchestratorMetricsHelper$$InjectAdapter extends Binding<CustomerReturnOrchestratorMetricsHelper> implements Provider<CustomerReturnOrchestratorMetricsHelper> {
    private Binding<IRabbitEventClient> metricsClient;

    public CustomerReturnOrchestratorMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.unifiedpickups.metrics.CustomerReturnOrchestratorMetricsHelper", "members/com.amazon.rabbit.unifiedpickups.metrics.CustomerReturnOrchestratorMetricsHelper", false, CustomerReturnOrchestratorMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.metricsClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", CustomerReturnOrchestratorMetricsHelper.class, CustomerReturnOrchestratorMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CustomerReturnOrchestratorMetricsHelper get() {
        return new CustomerReturnOrchestratorMetricsHelper(this.metricsClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.metricsClient);
    }
}
