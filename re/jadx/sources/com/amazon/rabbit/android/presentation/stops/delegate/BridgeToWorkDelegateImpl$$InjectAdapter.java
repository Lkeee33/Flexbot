package com.amazon.rabbit.android.presentation.stops.delegate;

import com.amazon.rabbit.android.presentation.itinerary.BridgeToWorkManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class BridgeToWorkDelegateImpl$$InjectAdapter extends Binding<BridgeToWorkDelegateImpl> implements Provider<BridgeToWorkDelegateImpl> {
    private Binding<BridgeToWorkManager> manager;

    public BridgeToWorkDelegateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.stops.delegate.BridgeToWorkDelegateImpl", "members/com.amazon.rabbit.android.presentation.stops.delegate.BridgeToWorkDelegateImpl", false, BridgeToWorkDelegateImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.manager = linker.requestBinding("com.amazon.rabbit.android.presentation.itinerary.BridgeToWorkManager", BridgeToWorkDelegateImpl.class, BridgeToWorkDelegateImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BridgeToWorkDelegateImpl get() {
        return new BridgeToWorkDelegateImpl(this.manager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.manager);
    }
}
