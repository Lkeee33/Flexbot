package com.amazon.rabbit.android.onroad.core.substops.transparency;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class TransparencyMetricHelper$$InjectAdapter extends Binding<TransparencyMetricHelper> implements Provider<TransparencyMetricHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public TransparencyMetricHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.substops.transparency.TransparencyMetricHelper", "members/com.amazon.rabbit.android.onroad.core.substops.transparency.TransparencyMetricHelper", false, TransparencyMetricHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", TransparencyMetricHelper.class, TransparencyMetricHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransparencyMetricHelper get() {
        return new TransparencyMetricHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
