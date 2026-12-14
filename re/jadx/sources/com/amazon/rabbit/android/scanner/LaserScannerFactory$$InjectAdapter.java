package com.amazon.rabbit.android.scanner;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class LaserScannerFactory$$InjectAdapter extends Binding<LaserScannerFactory> implements Provider<LaserScannerFactory> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public LaserScannerFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.scanner.LaserScannerFactory", "members/com.amazon.rabbit.android.scanner.LaserScannerFactory", false, LaserScannerFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", LaserScannerFactory.class, LaserScannerFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LaserScannerFactory get() {
        return new LaserScannerFactory(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
