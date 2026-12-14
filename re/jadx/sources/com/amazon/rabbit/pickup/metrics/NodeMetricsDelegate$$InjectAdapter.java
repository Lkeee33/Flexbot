package com.amazon.rabbit.pickup.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class NodeMetricsDelegate$$InjectAdapter extends Binding<NodeMetricsDelegate> implements Provider<NodeMetricsDelegate> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public NodeMetricsDelegate$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.metrics.NodeMetricsDelegate", "members/com.amazon.rabbit.pickup.metrics.NodeMetricsDelegate", false, NodeMetricsDelegate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", NodeMetricsDelegate.class, NodeMetricsDelegate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NodeMetricsDelegate get() {
        return new NodeMetricsDelegate(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
