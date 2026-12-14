package com.amazon.rabbit.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class BlockExtensionEventRecorder$$InjectAdapter extends Binding<BlockExtensionEventRecorder> implements Provider<BlockExtensionEventRecorder> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public BlockExtensionEventRecorder$$InjectAdapter() {
        super("com.amazon.rabbit.metrics.BlockExtensionEventRecorder", "members/com.amazon.rabbit.metrics.BlockExtensionEventRecorder", false, BlockExtensionEventRecorder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", BlockExtensionEventRecorder.class, BlockExtensionEventRecorder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BlockExtensionEventRecorder get() {
        return new BlockExtensionEventRecorder(this.mobileAnalyticsHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mobileAnalyticsHelper);
    }
}
