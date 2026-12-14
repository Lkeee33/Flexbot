package com.amazon.rabbit.android.eis;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class EnergyMetricsProvider$$InjectAdapter extends Binding<EnergyMetricsProvider> implements Provider<EnergyMetricsProvider> {
    private Binding<Context> context;

    public EnergyMetricsProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.eis.EnergyMetricsProvider", "members/com.amazon.rabbit.android.eis.EnergyMetricsProvider", false, EnergyMetricsProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", EnergyMetricsProvider.class, EnergyMetricsProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EnergyMetricsProvider get() {
        return new EnergyMetricsProvider(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
