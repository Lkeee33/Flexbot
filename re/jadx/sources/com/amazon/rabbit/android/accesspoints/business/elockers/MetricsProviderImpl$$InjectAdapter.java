package com.amazon.rabbit.android.accesspoints.business.elockers;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class MetricsProviderImpl$$InjectAdapter extends Binding<MetricsProviderImpl> implements Provider<MetricsProviderImpl> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public MetricsProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accesspoints.business.elockers.MetricsProviderImpl", "members/com.amazon.rabbit.android.accesspoints.business.elockers.MetricsProviderImpl", false, MetricsProviderImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", MetricsProviderImpl.class, MetricsProviderImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MetricsProviderImpl get() {
        return new MetricsProviderImpl(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
