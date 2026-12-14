package com.amazon.rabbit.transportervehicledetails;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class TransporterVehicleDetailsGatingManagerImpl$$InjectAdapter extends Binding<TransporterVehicleDetailsGatingManagerImpl> implements Provider<TransporterVehicleDetailsGatingManagerImpl> {
    private Binding<RemoteConfigFacade> remoteConfigFacade;

    public TransporterVehicleDetailsGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.transportervehicledetails.TransporterVehicleDetailsGatingManagerImpl", "members/com.amazon.rabbit.transportervehicledetails.TransporterVehicleDetailsGatingManagerImpl", false, TransporterVehicleDetailsGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.remoteConfigFacade = linker.requestBinding("com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade", TransporterVehicleDetailsGatingManagerImpl.class, TransporterVehicleDetailsGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransporterVehicleDetailsGatingManagerImpl get() {
        return new TransporterVehicleDetailsGatingManagerImpl(this.remoteConfigFacade.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.remoteConfigFacade);
    }
}
