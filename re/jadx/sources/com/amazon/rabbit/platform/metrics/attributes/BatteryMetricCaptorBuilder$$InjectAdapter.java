package com.amazon.rabbit.platform.metrics.attributes;

import com.amazon.rabbit.platform.metrics.device.BatteryStatsManager;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class BatteryMetricCaptorBuilder$$InjectAdapter extends Binding<BatteryMetricCaptorBuilder> implements Provider<BatteryMetricCaptorBuilder>, MembersInjector<BatteryMetricCaptorBuilder> {
    private Binding<BatteryStatsManager> batteryStatsManager;

    public BatteryMetricCaptorBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.platform.metrics.attributes.BatteryMetricCaptorBuilder", "members/com.amazon.rabbit.platform.metrics.attributes.BatteryMetricCaptorBuilder", false, BatteryMetricCaptorBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.batteryStatsManager = linker.requestBinding("com.amazon.rabbit.platform.metrics.device.BatteryStatsManager", BatteryMetricCaptorBuilder.class, BatteryMetricCaptorBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BatteryMetricCaptorBuilder get() {
        BatteryMetricCaptorBuilder batteryMetricCaptorBuilder = new BatteryMetricCaptorBuilder();
        injectMembers(batteryMetricCaptorBuilder);
        return batteryMetricCaptorBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.batteryStatsManager);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(BatteryMetricCaptorBuilder batteryMetricCaptorBuilder) {
        batteryMetricCaptorBuilder.batteryStatsManager = this.batteryStatsManager.get();
    }
}
