package com.amazon.rabbit.android.payments.delegator;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class MetricsDelegatorImpl$$InjectAdapter extends Binding<MetricsDelegatorImpl> implements Provider<MetricsDelegatorImpl> {
    private Binding<MobileAnalyticsHelper> delegate;

    public MetricsDelegatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.delegator.MetricsDelegatorImpl", "members/com.amazon.rabbit.android.payments.delegator.MetricsDelegatorImpl", true, MetricsDelegatorImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.delegate = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", MetricsDelegatorImpl.class, MetricsDelegatorImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MetricsDelegatorImpl get() {
        return new MetricsDelegatorImpl(this.delegate.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.delegate);
    }
}
