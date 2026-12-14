package com.amazon.rabbit.android.deeplink.impl;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class DeepLinkMetricsRecorderImpl$$InjectAdapter extends Binding<DeepLinkMetricsRecorderImpl> implements Provider<DeepLinkMetricsRecorderImpl> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public DeepLinkMetricsRecorderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.deeplink.impl.DeepLinkMetricsRecorderImpl", "members/com.amazon.rabbit.android.deeplink.impl.DeepLinkMetricsRecorderImpl", false, DeepLinkMetricsRecorderImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", DeepLinkMetricsRecorderImpl.class, DeepLinkMetricsRecorderImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeepLinkMetricsRecorderImpl get() {
        return new DeepLinkMetricsRecorderImpl(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
