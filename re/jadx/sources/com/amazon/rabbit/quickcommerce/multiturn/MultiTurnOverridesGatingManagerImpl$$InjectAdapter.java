package com.amazon.rabbit.quickcommerce.multiturn;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class MultiTurnOverridesGatingManagerImpl$$InjectAdapter extends Binding<MultiTurnOverridesGatingManagerImpl> implements Provider<MultiTurnOverridesGatingManagerImpl> {
    private Binding<RemoteConfigFacade> remoteConfigFacade;

    public MultiTurnOverridesGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.quickcommerce.multiturn.MultiTurnOverridesGatingManagerImpl", "members/com.amazon.rabbit.quickcommerce.multiturn.MultiTurnOverridesGatingManagerImpl", false, MultiTurnOverridesGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.remoteConfigFacade = linker.requestBinding("com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade", MultiTurnOverridesGatingManagerImpl.class, MultiTurnOverridesGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MultiTurnOverridesGatingManagerImpl get() {
        return new MultiTurnOverridesGatingManagerImpl(this.remoteConfigFacade.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.remoteConfigFacade);
    }
}
