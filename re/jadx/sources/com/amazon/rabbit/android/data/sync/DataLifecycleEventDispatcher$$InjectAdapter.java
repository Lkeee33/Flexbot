package com.amazon.rabbit.android.data.sync;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class DataLifecycleEventDispatcher$$InjectAdapter extends Binding<DataLifecycleEventDispatcher> implements Provider<DataLifecycleEventDispatcher> {
    private Binding<Set<DataLifecycleEventObserver>> dataLifecycleEventObservers;

    public DataLifecycleEventDispatcher$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.sync.DataLifecycleEventDispatcher", "members/com.amazon.rabbit.android.data.sync.DataLifecycleEventDispatcher", false, DataLifecycleEventDispatcher.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.dataLifecycleEventObservers = linker.requestBinding("java.util.Set<com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver>", DataLifecycleEventDispatcher.class, DataLifecycleEventDispatcher$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DataLifecycleEventDispatcher get() {
        return new DataLifecycleEventDispatcher(this.dataLifecycleEventObservers.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.dataLifecycleEventObservers);
    }
}
