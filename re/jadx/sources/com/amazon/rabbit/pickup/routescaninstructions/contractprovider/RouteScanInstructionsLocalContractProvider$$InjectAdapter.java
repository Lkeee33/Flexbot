package com.amazon.rabbit.pickup.routescaninstructions.contractprovider;

import com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class RouteScanInstructionsLocalContractProvider$$InjectAdapter extends Binding<RouteScanInstructionsLocalContractProvider> implements Provider<RouteScanInstructionsLocalContractProvider> {
    private Binding<PUBRMetricsHelper> metricsHelper;

    public RouteScanInstructionsLocalContractProvider$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.routescaninstructions.contractprovider.RouteScanInstructionsLocalContractProvider", "members/com.amazon.rabbit.pickup.routescaninstructions.contractprovider.RouteScanInstructionsLocalContractProvider", true, RouteScanInstructionsLocalContractProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.metricsHelper = linker.requestBinding("com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper", RouteScanInstructionsLocalContractProvider.class, RouteScanInstructionsLocalContractProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteScanInstructionsLocalContractProvider get() {
        return new RouteScanInstructionsLocalContractProvider(this.metricsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.metricsHelper);
    }
}
