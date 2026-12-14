package com.amazon.rabbit.android.presentation.navigation.shim;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class NavigationFlowMetricHelper$$InjectAdapter extends Binding<NavigationFlowMetricHelper> implements Provider<NavigationFlowMetricHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public NavigationFlowMetricHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.navigation.shim.NavigationFlowMetricHelper", "members/com.amazon.rabbit.android.presentation.navigation.shim.NavigationFlowMetricHelper", false, NavigationFlowMetricHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", NavigationFlowMetricHelper.class, NavigationFlowMetricHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NavigationFlowMetricHelper get() {
        return new NavigationFlowMetricHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
