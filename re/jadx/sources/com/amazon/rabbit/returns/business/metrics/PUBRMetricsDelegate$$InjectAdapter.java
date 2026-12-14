package com.amazon.rabbit.returns.business.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class PUBRMetricsDelegate$$InjectAdapter extends Binding<PUBRMetricsDelegate> implements Provider<PUBRMetricsDelegate> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public PUBRMetricsDelegate$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.metrics.PUBRMetricsDelegate", "members/com.amazon.rabbit.returns.business.metrics.PUBRMetricsDelegate", false, PUBRMetricsDelegate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", PUBRMetricsDelegate.class, PUBRMetricsDelegate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PUBRMetricsDelegate get() {
        return new PUBRMetricsDelegate(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
