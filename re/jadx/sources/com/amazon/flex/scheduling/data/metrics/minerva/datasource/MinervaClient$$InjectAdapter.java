package com.amazon.flex.scheduling.data.metrics.minerva.datasource;

import com.amazon.minerva.client.thirdparty.api.AmazonMinervaV2;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class MinervaClient$$InjectAdapter extends Binding<MinervaClient> implements Provider<MinervaClient> {
    private Binding<AmazonMinervaV2> client;

    public MinervaClient$$InjectAdapter() {
        super("com.amazon.flex.scheduling.data.metrics.minerva.datasource.MinervaClient", "members/com.amazon.flex.scheduling.data.metrics.minerva.datasource.MinervaClient", false, MinervaClient.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.client = linker.requestBinding("com.amazon.minerva.client.thirdparty.api.AmazonMinervaV2", MinervaClient.class, MinervaClient$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MinervaClient get() {
        return new MinervaClient(this.client.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.client);
    }
}
