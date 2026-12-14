package com.amazon.rabbit.android.accesspoints.data.helper;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class ForecastedVolumeMetricsHelper$$InjectAdapter extends Binding<ForecastedVolumeMetricsHelper> implements Provider<ForecastedVolumeMetricsHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public ForecastedVolumeMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.accesspoints.data.helper.ForecastedVolumeMetricsHelper", "members/com.amazon.rabbit.android.accesspoints.data.helper.ForecastedVolumeMetricsHelper", true, ForecastedVolumeMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", ForecastedVolumeMetricsHelper.class, ForecastedVolumeMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ForecastedVolumeMetricsHelper get() {
        return new ForecastedVolumeMetricsHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
