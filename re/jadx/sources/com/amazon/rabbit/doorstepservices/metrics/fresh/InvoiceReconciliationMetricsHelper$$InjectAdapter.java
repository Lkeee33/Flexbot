package com.amazon.rabbit.doorstepservices.metrics.fresh;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class InvoiceReconciliationMetricsHelper$$InjectAdapter extends Binding<InvoiceReconciliationMetricsHelper> implements Provider<InvoiceReconciliationMetricsHelper> {
    private Binding<IRabbitEventClient> eventClient;

    public InvoiceReconciliationMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.doorstepservices.metrics.fresh.InvoiceReconciliationMetricsHelper", "members/com.amazon.rabbit.doorstepservices.metrics.fresh.InvoiceReconciliationMetricsHelper", false, InvoiceReconciliationMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", InvoiceReconciliationMetricsHelper.class, InvoiceReconciliationMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InvoiceReconciliationMetricsHelper get() {
        return new InvoiceReconciliationMetricsHelper(this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eventClient);
    }
}
