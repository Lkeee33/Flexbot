package com.amazon.rabbit.android.chrome.viewmodels;

import com.amazon.rabbit.chrome.contracts.ChromeSyncFragmentFactory;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class SyncControllerImpl$$InjectAdapter extends Binding<SyncControllerImpl> implements Provider<SyncControllerImpl> {
    private Binding<ChromeSyncFragmentFactory> syncFragmentFactory;

    public SyncControllerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.chrome.viewmodels.SyncControllerImpl", "members/com.amazon.rabbit.android.chrome.viewmodels.SyncControllerImpl", false, SyncControllerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.syncFragmentFactory = linker.requestBinding("com.amazon.rabbit.chrome.contracts.ChromeSyncFragmentFactory", SyncControllerImpl.class, SyncControllerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SyncControllerImpl get() {
        return new SyncControllerImpl(this.syncFragmentFactory.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.syncFragmentFactory);
    }
}
