package com.amazon.rabbit.android.payments.delegator;

import com.amazon.rabbit.android.util.NetworkUtils;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class NetworkConnectivityDelegatorImpl$$InjectAdapter extends Binding<NetworkConnectivityDelegatorImpl> implements Provider<NetworkConnectivityDelegatorImpl> {
    private Binding<NetworkUtils> delegate;

    public NetworkConnectivityDelegatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.delegator.NetworkConnectivityDelegatorImpl", "members/com.amazon.rabbit.android.payments.delegator.NetworkConnectivityDelegatorImpl", true, NetworkConnectivityDelegatorImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.delegate = linker.requestBinding("com.amazon.rabbit.android.util.NetworkUtils", NetworkConnectivityDelegatorImpl.class, NetworkConnectivityDelegatorImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NetworkConnectivityDelegatorImpl get() {
        return new NetworkConnectivityDelegatorImpl(this.delegate.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.delegate);
    }
}
