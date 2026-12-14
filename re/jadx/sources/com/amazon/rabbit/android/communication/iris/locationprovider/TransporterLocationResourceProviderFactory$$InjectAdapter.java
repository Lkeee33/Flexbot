package com.amazon.rabbit.android.communication.iris.locationprovider;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransporterLocationResourceProviderFactory$$InjectAdapter extends Binding<TransporterLocationResourceProviderFactory> implements Provider<TransporterLocationResourceProviderFactory>, MembersInjector<TransporterLocationResourceProviderFactory> {
    private Binding<LocationInfo> locationInfo;

    public TransporterLocationResourceProviderFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.communication.iris.locationprovider.TransporterLocationResourceProviderFactory", "members/com.amazon.rabbit.android.communication.iris.locationprovider.TransporterLocationResourceProviderFactory", false, TransporterLocationResourceProviderFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.locationInfo = linker.requestBinding("com.amazon.rabbit.android.communication.iris.locationprovider.LocationInfo", TransporterLocationResourceProviderFactory.class, TransporterLocationResourceProviderFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransporterLocationResourceProviderFactory get() {
        TransporterLocationResourceProviderFactory transporterLocationResourceProviderFactory = new TransporterLocationResourceProviderFactory();
        injectMembers(transporterLocationResourceProviderFactory);
        return transporterLocationResourceProviderFactory;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.locationInfo);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(TransporterLocationResourceProviderFactory transporterLocationResourceProviderFactory) {
        transporterLocationResourceProviderFactory.locationInfo = this.locationInfo.get();
    }
}
