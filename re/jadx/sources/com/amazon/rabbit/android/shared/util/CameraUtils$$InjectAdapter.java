package com.amazon.rabbit.android.shared.util;

import android.content.Context;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class CameraUtils$$InjectAdapter extends Binding<CameraUtils> implements Provider<CameraUtils> {
    private Binding<Context> context;
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public CameraUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.shared.util.CameraUtils", "members/com.amazon.rabbit.android.shared.util.CameraUtils", true, CameraUtils.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", CameraUtils.class, CameraUtils$$InjectAdapter.class.getClassLoader());
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", CameraUtils.class, CameraUtils$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CameraUtils get() {
        return new CameraUtils(this.context.get(), this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.mobileAnalyticsHelper);
    }
}
