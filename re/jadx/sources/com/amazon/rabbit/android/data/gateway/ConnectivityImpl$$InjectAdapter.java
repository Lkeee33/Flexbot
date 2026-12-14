package com.amazon.rabbit.android.data.gateway;

import com.amazon.rabbit.android.util.NetworkUtils;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ConnectivityImpl$$InjectAdapter extends Binding<ConnectivityImpl> implements Provider<ConnectivityImpl> {
    private Binding<NetworkUtils> networkUtils;

    public ConnectivityImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.ConnectivityImpl", "members/com.amazon.rabbit.android.data.gateway.ConnectivityImpl", false, ConnectivityImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.networkUtils = linker.requestBinding("com.amazon.rabbit.android.util.NetworkUtils", ConnectivityImpl.class, ConnectivityImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ConnectivityImpl get() {
        return new ConnectivityImpl(this.networkUtils.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.networkUtils);
    }
}
