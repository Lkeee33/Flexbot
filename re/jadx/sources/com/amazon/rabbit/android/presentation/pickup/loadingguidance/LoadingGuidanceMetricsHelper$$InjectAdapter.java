package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class LoadingGuidanceMetricsHelper$$InjectAdapter extends Binding<LoadingGuidanceMetricsHelper> implements Provider<LoadingGuidanceMetricsHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public LoadingGuidanceMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceMetricsHelper", "members/com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceMetricsHelper", true, LoadingGuidanceMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", LoadingGuidanceMetricsHelper.class, LoadingGuidanceMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LoadingGuidanceMetricsHelper get() {
        return new LoadingGuidanceMetricsHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
