package com.amazon.rabbit.android.business.tasks.syncTRs;

import com.amazon.rabbit.android.data.sync.SyncManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class SyncTRsRunnableFactory$$InjectAdapter extends Binding<SyncTRsRunnableFactory> implements Provider<SyncTRsRunnableFactory> {
    private Binding<Provider<SyncManager>> syncManagerProvider;

    public SyncTRsRunnableFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.syncTRs.SyncTRsRunnableFactory", "members/com.amazon.rabbit.android.business.tasks.syncTRs.SyncTRsRunnableFactory", false, SyncTRsRunnableFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.syncManagerProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.data.sync.SyncManager>", SyncTRsRunnableFactory.class, SyncTRsRunnableFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SyncTRsRunnableFactory get() {
        return new SyncTRsRunnableFactory(this.syncManagerProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.syncManagerProvider);
    }
}
