package com.amazon.rabbit.android.dvic.data.d2v;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DriverToVehicleLinkStore$$InjectAdapter extends Binding<DriverToVehicleLinkStore> implements Provider<DriverToVehicleLinkStore> {
    private Binding<Context> context;

    public DriverToVehicleLinkStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.dvic.data.d2v.DriverToVehicleLinkStore", "members/com.amazon.rabbit.android.dvic.data.d2v.DriverToVehicleLinkStore", true, DriverToVehicleLinkStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DriverToVehicleLinkStore.class, DriverToVehicleLinkStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DriverToVehicleLinkStore get() {
        return new DriverToVehicleLinkStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
