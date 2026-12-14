package com.amazon.rabbit.android.presentation.permissions;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PermissionsMetricsHelper$$InjectAdapter extends Binding<PermissionsMetricsHelper> implements Provider<PermissionsMetricsHelper> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public PermissionsMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.permissions.PermissionsMetricsHelper", "members/com.amazon.rabbit.android.presentation.permissions.PermissionsMetricsHelper", false, PermissionsMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", PermissionsMetricsHelper.class, PermissionsMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PermissionsMetricsHelper get() {
        return new PermissionsMetricsHelper(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
