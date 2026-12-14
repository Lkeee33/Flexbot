package com.amazon.rabbit.unifiedpickups.metrics;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ProductImageMetricsHelper$$InjectAdapter extends Binding<ProductImageMetricsHelper> implements Provider<ProductImageMetricsHelper> {
    private Binding<IRabbitEventClient> metricsClient;

    public ProductImageMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.unifiedpickups.metrics.ProductImageMetricsHelper", "members/com.amazon.rabbit.unifiedpickups.metrics.ProductImageMetricsHelper", false, ProductImageMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.metricsClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", ProductImageMetricsHelper.class, ProductImageMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ProductImageMetricsHelper get() {
        return new ProductImageMetricsHelper(this.metricsClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.metricsClient);
    }
}
