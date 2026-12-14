package com.amazon.rabbit.doorstepservices.business.restrictcodpickups;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class RestrictCODPickupGate$$InjectAdapter extends Binding<RestrictCODPickupGate> implements Provider<RestrictCODPickupGate> {
    private Binding<RemoteConfigFacade> remoteConfigFacade;

    public RestrictCODPickupGate$$InjectAdapter() {
        super("com.amazon.rabbit.doorstepservices.business.restrictcodpickups.RestrictCODPickupGate", "members/com.amazon.rabbit.doorstepservices.business.restrictcodpickups.RestrictCODPickupGate", false, RestrictCODPickupGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.remoteConfigFacade = linker.requestBinding("com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade", RestrictCODPickupGate.class, RestrictCODPickupGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RestrictCODPickupGate get() {
        return new RestrictCODPickupGate(this.remoteConfigFacade.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.remoteConfigFacade);
    }
}
