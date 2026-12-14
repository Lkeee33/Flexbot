package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class ItinerarySyncSchedulerImpl$$InjectAdapter extends Binding<ItinerarySyncSchedulerImpl> implements Provider<ItinerarySyncSchedulerImpl> {
    private Binding<Context> context;
    private Binding<SyncProvider> syncProvider;

    public ItinerarySyncSchedulerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.sync.ItinerarySyncSchedulerImpl", "members/com.amazon.rabbit.android.data.sync.ItinerarySyncSchedulerImpl", true, ItinerarySyncSchedulerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.syncProvider = linker.requestBinding("com.amazon.rabbit.android.data.sync.SyncProvider", ItinerarySyncSchedulerImpl.class, ItinerarySyncSchedulerImpl$$InjectAdapter.class.getClassLoader());
        this.context = linker.requestBinding("android.content.Context", ItinerarySyncSchedulerImpl.class, ItinerarySyncSchedulerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ItinerarySyncSchedulerImpl get() {
        return new ItinerarySyncSchedulerImpl(this.syncProvider.get(), this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.syncProvider);
        set.add(this.context);
    }
}
