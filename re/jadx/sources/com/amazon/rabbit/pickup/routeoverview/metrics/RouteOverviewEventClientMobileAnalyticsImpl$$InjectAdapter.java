package com.amazon.rabbit.pickup.routeoverview.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class RouteOverviewEventClientMobileAnalyticsImpl$$InjectAdapter extends Binding<RouteOverviewEventClientMobileAnalyticsImpl> implements Provider<RouteOverviewEventClientMobileAnalyticsImpl> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public RouteOverviewEventClientMobileAnalyticsImpl$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.routeoverview.metrics.RouteOverviewEventClientMobileAnalyticsImpl", "members/com.amazon.rabbit.pickup.routeoverview.metrics.RouteOverviewEventClientMobileAnalyticsImpl", false, RouteOverviewEventClientMobileAnalyticsImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", RouteOverviewEventClientMobileAnalyticsImpl.class, RouteOverviewEventClientMobileAnalyticsImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteOverviewEventClientMobileAnalyticsImpl get() {
        return new RouteOverviewEventClientMobileAnalyticsImpl(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
