package com.amazon.rabbit.android.presentation.highvolumestop;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class HighVolumeStopMetricHelper$$InjectAdapter extends Binding<HighVolumeStopMetricHelper> implements Provider<HighVolumeStopMetricHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public HighVolumeStopMetricHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.highvolumestop.HighVolumeStopMetricHelper", "members/com.amazon.rabbit.android.presentation.highvolumestop.HighVolumeStopMetricHelper", false, HighVolumeStopMetricHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", HighVolumeStopMetricHelper.class, HighVolumeStopMetricHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HighVolumeStopMetricHelper get() {
        return new HighVolumeStopMetricHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
