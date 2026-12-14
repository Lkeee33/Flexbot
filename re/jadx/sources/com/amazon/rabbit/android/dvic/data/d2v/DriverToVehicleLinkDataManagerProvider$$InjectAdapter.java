package com.amazon.rabbit.android.dvic.data.d2v;

import com.amazon.rabbit.android.data.manager.DataManagerProvider;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DriverToVehicleLinkDataManagerProvider$$InjectAdapter extends Binding<DriverToVehicleLinkDataManagerProvider> implements Provider<DriverToVehicleLinkDataManagerProvider>, MembersInjector<DriverToVehicleLinkDataManagerProvider> {
    private Binding<DataManagerProvider> supertype;

    public DriverToVehicleLinkDataManagerProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.dvic.data.d2v.DriverToVehicleLinkDataManagerProvider", "members/com.amazon.rabbit.android.dvic.data.d2v.DriverToVehicleLinkDataManagerProvider", false, DriverToVehicleLinkDataManagerProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.data.manager.DataManagerProvider", DriverToVehicleLinkDataManagerProvider.class, DriverToVehicleLinkDataManagerProvider$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DriverToVehicleLinkDataManagerProvider get() {
        DriverToVehicleLinkDataManagerProvider driverToVehicleLinkDataManagerProvider = new DriverToVehicleLinkDataManagerProvider();
        injectMembers(driverToVehicleLinkDataManagerProvider);
        return driverToVehicleLinkDataManagerProvider;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(DriverToVehicleLinkDataManagerProvider driverToVehicleLinkDataManagerProvider) {
        this.supertype.injectMembers(driverToVehicleLinkDataManagerProvider);
    }
}
