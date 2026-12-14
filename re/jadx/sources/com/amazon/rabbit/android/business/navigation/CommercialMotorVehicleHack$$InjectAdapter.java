package com.amazon.rabbit.android.business.navigation;

import com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class CommercialMotorVehicleHack$$InjectAdapter extends Binding<CommercialMotorVehicleHack> implements Provider<CommercialMotorVehicleHack> {
    private Binding<OnRoadConfigurationProvider> onRoadConfigurationProvider;

    public CommercialMotorVehicleHack$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.navigation.CommercialMotorVehicleHack", "members/com.amazon.rabbit.android.business.navigation.CommercialMotorVehicleHack", true, CommercialMotorVehicleHack.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.onRoadConfigurationProvider = linker.requestBinding("com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider", CommercialMotorVehicleHack.class, CommercialMotorVehicleHack$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CommercialMotorVehicleHack get() {
        return new CommercialMotorVehicleHack(this.onRoadConfigurationProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.onRoadConfigurationProvider);
    }
}
