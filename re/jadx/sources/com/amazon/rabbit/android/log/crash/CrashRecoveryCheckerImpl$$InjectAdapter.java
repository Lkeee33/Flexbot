package com.amazon.rabbit.android.log.crash;

import android.content.Context;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class CrashRecoveryCheckerImpl$$InjectAdapter extends Binding<CrashRecoveryCheckerImpl> implements Provider<CrashRecoveryCheckerImpl> {
    private Binding<Context> context;
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public CrashRecoveryCheckerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.log.crash.CrashRecoveryCheckerImpl", "members/com.amazon.rabbit.android.log.crash.CrashRecoveryCheckerImpl", false, CrashRecoveryCheckerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", CrashRecoveryCheckerImpl.class, CrashRecoveryCheckerImpl$$InjectAdapter.class.getClassLoader());
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", CrashRecoveryCheckerImpl.class, CrashRecoveryCheckerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CrashRecoveryCheckerImpl get() {
        return new CrashRecoveryCheckerImpl(this.context.get(), this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.mobileAnalyticsHelper);
    }
}
