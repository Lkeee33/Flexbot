package com.amazon.rabbit.platform.metrics.ttcf;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class TTCFResourceProviderFactory$$InjectAdapter extends Binding<TTCFResourceProviderFactory> implements Provider<TTCFResourceProviderFactory>, MembersInjector<TTCFResourceProviderFactory> {
    private Binding<IRabbitEventClient> eventClient;

    public TTCFResourceProviderFactory$$InjectAdapter() {
        super("com.amazon.rabbit.platform.metrics.ttcf.TTCFResourceProviderFactory", "members/com.amazon.rabbit.platform.metrics.ttcf.TTCFResourceProviderFactory", false, TTCFResourceProviderFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", TTCFResourceProviderFactory.class, TTCFResourceProviderFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TTCFResourceProviderFactory get() {
        TTCFResourceProviderFactory tTCFResourceProviderFactory = new TTCFResourceProviderFactory();
        injectMembers(tTCFResourceProviderFactory);
        return tTCFResourceProviderFactory;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.eventClient);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(TTCFResourceProviderFactory tTCFResourceProviderFactory) {
        tTCFResourceProviderFactory.eventClient = this.eventClient.get();
    }
}
