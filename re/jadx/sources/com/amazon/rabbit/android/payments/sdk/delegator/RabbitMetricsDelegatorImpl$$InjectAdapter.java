package com.amazon.rabbit.android.payments.sdk.delegator;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class RabbitMetricsDelegatorImpl$$InjectAdapter extends Binding<RabbitMetricsDelegatorImpl> implements Provider<RabbitMetricsDelegatorImpl> {
    private Binding<MobileAnalyticsHelper> delegate;

    public RabbitMetricsDelegatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.sdk.delegator.RabbitMetricsDelegatorImpl", "members/com.amazon.rabbit.android.payments.sdk.delegator.RabbitMetricsDelegatorImpl", true, RabbitMetricsDelegatorImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.delegate = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", RabbitMetricsDelegatorImpl.class, RabbitMetricsDelegatorImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitMetricsDelegatorImpl get() {
        return new RabbitMetricsDelegatorImpl(this.delegate.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.delegate);
    }
}
