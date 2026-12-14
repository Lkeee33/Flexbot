package com.amazon.rabbit.pickup.multicyclepickup.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class MultiCyclePickupMetricsDelegate$$InjectAdapter extends Binding<MultiCyclePickupMetricsDelegate> implements Provider<MultiCyclePickupMetricsDelegate> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public MultiCyclePickupMetricsDelegate$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsDelegate", "members/com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsDelegate", false, MultiCyclePickupMetricsDelegate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", MultiCyclePickupMetricsDelegate.class, MultiCyclePickupMetricsDelegate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MultiCyclePickupMetricsDelegate get() {
        return new MultiCyclePickupMetricsDelegate(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
