package com.amazon.rabbit.android.business.workassignment;

import com.amazon.rabbit.android.data.ptras.HandleOfferedTRsTask;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class AcceptOfferedTRsRunnableFactory$$InjectAdapter extends Binding<AcceptOfferedTRsRunnableFactory> implements Provider<AcceptOfferedTRsRunnableFactory> {
    private Binding<Provider<HandleOfferedTRsTask>> handleOfferedTRsTaskProvider;

    public AcceptOfferedTRsRunnableFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.workassignment.AcceptOfferedTRsRunnableFactory", "members/com.amazon.rabbit.android.business.workassignment.AcceptOfferedTRsRunnableFactory", false, AcceptOfferedTRsRunnableFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.handleOfferedTRsTaskProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.data.ptras.HandleOfferedTRsTask>", AcceptOfferedTRsRunnableFactory.class, AcceptOfferedTRsRunnableFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AcceptOfferedTRsRunnableFactory get() {
        return new AcceptOfferedTRsRunnableFactory(this.handleOfferedTRsTaskProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.handleOfferedTRsTaskProvider);
    }
}
