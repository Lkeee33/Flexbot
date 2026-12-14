package com.amazon.rabbit.lmp.earnings.data;

import com.amazon.rabbit.lmp.earnings.gateway.SimpsonConfigGateway;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class SimpsonConfigDataProviderFactory$$InjectAdapter extends Binding<SimpsonConfigDataProviderFactory> implements Provider<SimpsonConfigDataProviderFactory> {
    private Binding<SimpsonConfigGateway> configGateway;

    public SimpsonConfigDataProviderFactory$$InjectAdapter() {
        super("com.amazon.rabbit.lmp.earnings.data.SimpsonConfigDataProviderFactory", "members/com.amazon.rabbit.lmp.earnings.data.SimpsonConfigDataProviderFactory", false, SimpsonConfigDataProviderFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.configGateway = linker.requestBinding("com.amazon.rabbit.lmp.earnings.gateway.SimpsonConfigGateway", SimpsonConfigDataProviderFactory.class, SimpsonConfigDataProviderFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SimpsonConfigDataProviderFactory get() {
        return new SimpsonConfigDataProviderFactory(this.configGateway.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.configGateway);
    }
}
