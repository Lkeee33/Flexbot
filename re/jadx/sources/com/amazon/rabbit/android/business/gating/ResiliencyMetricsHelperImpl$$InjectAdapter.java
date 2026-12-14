package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class ResiliencyMetricsHelperImpl$$InjectAdapter extends Binding<ResiliencyMetricsHelperImpl> implements Provider<ResiliencyMetricsHelperImpl> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public ResiliencyMetricsHelperImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.gating.ResiliencyMetricsHelperImpl", "members/com.amazon.rabbit.android.business.gating.ResiliencyMetricsHelperImpl", true, ResiliencyMetricsHelperImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", ResiliencyMetricsHelperImpl.class, ResiliencyMetricsHelperImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ResiliencyMetricsHelperImpl get() {
        return new ResiliencyMetricsHelperImpl(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
