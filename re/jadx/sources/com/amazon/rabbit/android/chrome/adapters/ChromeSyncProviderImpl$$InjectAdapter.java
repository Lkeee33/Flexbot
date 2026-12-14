package com.amazon.rabbit.android.chrome.adapters;

import android.content.Context;
import com.amazon.rabbit.android.data.sync.SyncProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class ChromeSyncProviderImpl$$InjectAdapter extends Binding<ChromeSyncProviderImpl> implements Provider<ChromeSyncProviderImpl> {
    private Binding<Context> context;
    private Binding<SyncProvider> syncProvider;

    public ChromeSyncProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.chrome.adapters.ChromeSyncProviderImpl", "members/com.amazon.rabbit.android.chrome.adapters.ChromeSyncProviderImpl", false, ChromeSyncProviderImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.syncProvider = linker.requestBinding("com.amazon.rabbit.android.data.sync.SyncProvider", ChromeSyncProviderImpl.class, ChromeSyncProviderImpl$$InjectAdapter.class.getClassLoader());
        this.context = linker.requestBinding("android.content.Context", ChromeSyncProviderImpl.class, ChromeSyncProviderImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ChromeSyncProviderImpl get() {
        return new ChromeSyncProviderImpl(this.syncProvider.get(), this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.syncProvider);
        set.add(this.context);
    }
}
