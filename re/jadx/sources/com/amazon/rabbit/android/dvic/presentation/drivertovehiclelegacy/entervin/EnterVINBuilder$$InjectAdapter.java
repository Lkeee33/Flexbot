package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.entervin;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class EnterVINBuilder$$InjectAdapter extends Binding<EnterVINBuilder> implements Provider<EnterVINBuilder> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public EnterVINBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.entervin.EnterVINBuilder", "members/com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.entervin.EnterVINBuilder", false, EnterVINBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", EnterVINBuilder.class, EnterVINBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EnterVINBuilder get() {
        return new EnterVINBuilder(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
