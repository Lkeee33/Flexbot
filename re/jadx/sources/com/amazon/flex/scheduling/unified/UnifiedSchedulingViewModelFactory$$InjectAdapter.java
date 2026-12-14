package com.amazon.flex.scheduling.unified;

import com.amazon.flex.scheduling.data.SchedulingOptionsDao;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes24.dex */
public final class UnifiedSchedulingViewModelFactory$$InjectAdapter extends Binding<UnifiedSchedulingViewModelFactory> implements Provider<UnifiedSchedulingViewModelFactory> {
    private Binding<SchedulingOptionsDao> schedulingOptionsDao;

    public UnifiedSchedulingViewModelFactory$$InjectAdapter() {
        super("com.amazon.flex.scheduling.unified.UnifiedSchedulingViewModelFactory", "members/com.amazon.flex.scheduling.unified.UnifiedSchedulingViewModelFactory", false, UnifiedSchedulingViewModelFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.schedulingOptionsDao = linker.requestBinding("com.amazon.flex.scheduling.data.SchedulingOptionsDao", UnifiedSchedulingViewModelFactory.class, UnifiedSchedulingViewModelFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UnifiedSchedulingViewModelFactory get() {
        return new UnifiedSchedulingViewModelFactory(this.schedulingOptionsDao.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.schedulingOptionsDao);
    }
}
