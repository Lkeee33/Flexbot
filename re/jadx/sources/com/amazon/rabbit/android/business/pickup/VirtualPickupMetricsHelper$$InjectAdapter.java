package com.amazon.rabbit.android.business.pickup;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class VirtualPickupMetricsHelper$$InjectAdapter extends Binding<VirtualPickupMetricsHelper> implements Provider<VirtualPickupMetricsHelper> {
    private Binding<IRabbitEventClient> eventClient;

    public VirtualPickupMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.pickup.VirtualPickupMetricsHelper", "members/com.amazon.rabbit.android.business.pickup.VirtualPickupMetricsHelper", true, VirtualPickupMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", VirtualPickupMetricsHelper.class, VirtualPickupMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public VirtualPickupMetricsHelper get() {
        return new VirtualPickupMetricsHelper(this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eventClient);
    }
}
