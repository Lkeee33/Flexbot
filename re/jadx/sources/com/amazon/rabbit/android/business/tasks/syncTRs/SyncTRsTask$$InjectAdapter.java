package com.amazon.rabbit.android.business.tasks.syncTRs;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class SyncTRsTask$$InjectAdapter extends Binding<SyncTRsTask> implements Provider<SyncTRsTask> {
    private Binding<SyncTRsRunnableFactory> mSyncTRsRunnableFactory;
    private Binding<Executor> mThreadPool;

    public SyncTRsTask$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.syncTRs.SyncTRsTask", "members/com.amazon.rabbit.android.business.tasks.syncTRs.SyncTRsTask", true, SyncTRsTask.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mThreadPool = linker.requestBinding("java.util.concurrent.Executor", SyncTRsTask.class, SyncTRsTask$$InjectAdapter.class.getClassLoader());
        this.mSyncTRsRunnableFactory = linker.requestBinding("com.amazon.rabbit.android.business.tasks.syncTRs.SyncTRsRunnableFactory", SyncTRsTask.class, SyncTRsTask$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SyncTRsTask get() {
        return new SyncTRsTask(this.mThreadPool.get(), this.mSyncTRsRunnableFactory.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mThreadPool);
        set.add(this.mSyncTRsRunnableFactory);
    }
}
