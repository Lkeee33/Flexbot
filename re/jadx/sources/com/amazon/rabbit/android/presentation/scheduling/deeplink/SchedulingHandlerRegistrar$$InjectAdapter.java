package com.amazon.rabbit.android.presentation.scheduling.deeplink;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class SchedulingHandlerRegistrar$$InjectAdapter extends Binding<SchedulingHandlerRegistrar> implements Provider<SchedulingHandlerRegistrar> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public SchedulingHandlerRegistrar$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.scheduling.deeplink.SchedulingHandlerRegistrar", "members/com.amazon.rabbit.android.presentation.scheduling.deeplink.SchedulingHandlerRegistrar", false, SchedulingHandlerRegistrar.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", SchedulingHandlerRegistrar.class, SchedulingHandlerRegistrar$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SchedulingHandlerRegistrar get() {
        return new SchedulingHandlerRegistrar(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
