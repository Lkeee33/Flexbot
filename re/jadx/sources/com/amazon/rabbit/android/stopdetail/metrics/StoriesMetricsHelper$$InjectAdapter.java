package com.amazon.rabbit.android.stopdetail.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class StoriesMetricsHelper$$InjectAdapter extends Binding<StoriesMetricsHelper> implements Provider<StoriesMetricsHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public StoriesMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.stopdetail.metrics.StoriesMetricsHelper", "members/com.amazon.rabbit.android.stopdetail.metrics.StoriesMetricsHelper", false, StoriesMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", StoriesMetricsHelper.class, StoriesMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StoriesMetricsHelper get() {
        return new StoriesMetricsHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
