package com.amazon.rabbit.android.business.spoo;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class SpooIdVerifiedDeliveryMetricUtils$$InjectAdapter extends Binding<SpooIdVerifiedDeliveryMetricUtils> implements Provider<SpooIdVerifiedDeliveryMetricUtils> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public SpooIdVerifiedDeliveryMetricUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.spoo.SpooIdVerifiedDeliveryMetricUtils", "members/com.amazon.rabbit.android.business.spoo.SpooIdVerifiedDeliveryMetricUtils", true, SpooIdVerifiedDeliveryMetricUtils.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", SpooIdVerifiedDeliveryMetricUtils.class, SpooIdVerifiedDeliveryMetricUtils$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SpooIdVerifiedDeliveryMetricUtils get() {
        return new SpooIdVerifiedDeliveryMetricUtils(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
