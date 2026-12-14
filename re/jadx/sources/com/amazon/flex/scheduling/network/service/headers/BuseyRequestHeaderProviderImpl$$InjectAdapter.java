package com.amazon.flex.scheduling.network.service.headers;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class BuseyRequestHeaderProviderImpl$$InjectAdapter extends Binding<BuseyRequestHeaderProviderImpl> implements Provider<BuseyRequestHeaderProviderImpl> {
    private Binding<String> appInstanceId;
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public BuseyRequestHeaderProviderImpl$$InjectAdapter() {
        super("com.amazon.flex.scheduling.network.service.headers.BuseyRequestHeaderProviderImpl", "members/com.amazon.flex.scheduling.network.service.headers.BuseyRequestHeaderProviderImpl", false, BuseyRequestHeaderProviderImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.appInstanceId = linker.requestBinding("java.lang.String", BuseyRequestHeaderProviderImpl.class, BuseyRequestHeaderProviderImpl$$InjectAdapter.class.getClassLoader());
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", BuseyRequestHeaderProviderImpl.class, BuseyRequestHeaderProviderImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BuseyRequestHeaderProviderImpl get() {
        return new BuseyRequestHeaderProviderImpl(this.appInstanceId.get(), this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.appInstanceId);
        set.add(this.mobileAnalyticsHelper);
    }
}
