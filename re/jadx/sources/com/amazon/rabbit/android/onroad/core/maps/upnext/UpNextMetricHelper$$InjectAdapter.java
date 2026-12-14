package com.amazon.rabbit.android.onroad.core.maps.upnext;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class UpNextMetricHelper$$InjectAdapter extends Binding<UpNextMetricHelper> implements Provider<UpNextMetricHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public UpNextMetricHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.maps.upnext.UpNextMetricHelper", "members/com.amazon.rabbit.android.onroad.core.maps.upnext.UpNextMetricHelper", false, UpNextMetricHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", UpNextMetricHelper.class, UpNextMetricHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UpNextMetricHelper get() {
        return new UpNextMetricHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
