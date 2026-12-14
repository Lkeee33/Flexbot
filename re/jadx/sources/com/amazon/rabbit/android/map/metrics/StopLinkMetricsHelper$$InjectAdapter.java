package com.amazon.rabbit.android.map.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class StopLinkMetricsHelper$$InjectAdapter extends Binding<StopLinkMetricsHelper> implements Provider<StopLinkMetricsHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public StopLinkMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.map.metrics.StopLinkMetricsHelper", "members/com.amazon.rabbit.android.map.metrics.StopLinkMetricsHelper", false, StopLinkMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", StopLinkMetricsHelper.class, StopLinkMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopLinkMetricsHelper get() {
        return new StopLinkMetricsHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
