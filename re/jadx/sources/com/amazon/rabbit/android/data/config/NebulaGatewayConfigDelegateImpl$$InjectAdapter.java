package com.amazon.rabbit.android.data.config;

import com.amazon.rabbit.android.flavor.AppFlavor;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class NebulaGatewayConfigDelegateImpl$$InjectAdapter extends Binding<NebulaGatewayConfigDelegateImpl> implements Provider<NebulaGatewayConfigDelegateImpl> {
    private Binding<AppFlavor> appFlavor;
    private Binding<GatewayConfigManager> gatewayConfigManager;

    public NebulaGatewayConfigDelegateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.config.NebulaGatewayConfigDelegateImpl", "members/com.amazon.rabbit.android.data.config.NebulaGatewayConfigDelegateImpl", false, NebulaGatewayConfigDelegateImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.gatewayConfigManager = linker.requestBinding("com.amazon.rabbit.android.data.config.GatewayConfigManager", NebulaGatewayConfigDelegateImpl.class, NebulaGatewayConfigDelegateImpl$$InjectAdapter.class.getClassLoader());
        this.appFlavor = linker.requestBinding("com.amazon.rabbit.android.flavor.AppFlavor", NebulaGatewayConfigDelegateImpl.class, NebulaGatewayConfigDelegateImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NebulaGatewayConfigDelegateImpl get() {
        return new NebulaGatewayConfigDelegateImpl(this.gatewayConfigManager.get(), this.appFlavor.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.gatewayConfigManager);
        set.add(this.appFlavor);
    }
}
