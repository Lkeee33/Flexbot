package com.amazon.rabbit.android.communication.iris.utils;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class IrisMetrics$$InjectAdapter extends Binding<IrisMetrics> implements Provider<IrisMetrics> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public IrisMetrics$$InjectAdapter() {
        super("com.amazon.rabbit.android.communication.iris.utils.IrisMetrics", "members/com.amazon.rabbit.android.communication.iris.utils.IrisMetrics", false, IrisMetrics.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", IrisMetrics.class, IrisMetrics$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public IrisMetrics get() {
        return new IrisMetrics(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
