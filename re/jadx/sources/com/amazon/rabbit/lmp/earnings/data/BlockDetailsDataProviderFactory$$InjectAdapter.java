package com.amazon.rabbit.lmp.earnings.data;

import com.amazon.rabbit.lmp.earnings.gateway.BelizeGateway;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class BlockDetailsDataProviderFactory$$InjectAdapter extends Binding<BlockDetailsDataProviderFactory> implements Provider<BlockDetailsDataProviderFactory> {
    private Binding<BelizeGateway> belizeGateway;

    public BlockDetailsDataProviderFactory$$InjectAdapter() {
        super("com.amazon.rabbit.lmp.earnings.data.BlockDetailsDataProviderFactory", "members/com.amazon.rabbit.lmp.earnings.data.BlockDetailsDataProviderFactory", true, BlockDetailsDataProviderFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.belizeGateway = linker.requestBinding("com.amazon.rabbit.lmp.earnings.gateway.BelizeGateway", BlockDetailsDataProviderFactory.class, BlockDetailsDataProviderFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BlockDetailsDataProviderFactory get() {
        return new BlockDetailsDataProviderFactory(this.belizeGateway.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.belizeGateway);
    }
}
