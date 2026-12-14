package com.amazon.rabbit.android.presentation.itinerary.paynow;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PayNowMetricHelper$$InjectAdapter extends Binding<PayNowMetricHelper> implements Provider<PayNowMetricHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public PayNowMetricHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.itinerary.paynow.PayNowMetricHelper", "members/com.amazon.rabbit.android.presentation.itinerary.paynow.PayNowMetricHelper", true, PayNowMetricHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", PayNowMetricHelper.class, PayNowMetricHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PayNowMetricHelper get() {
        return new PayNowMetricHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
