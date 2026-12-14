package com.amazon.rabbit.android.dvic.util;

import com.amazon.rabbit.android.util.NetworkUtils;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkUtilsStateProvider$$InjectAdapter extends Binding<NetworkUtilsStateProvider> implements Provider<NetworkUtilsStateProvider> {
    private Binding<NetworkUtils> networkUtils;

    public NetworkUtilsStateProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.dvic.util.NetworkUtilsStateProvider", "members/com.amazon.rabbit.android.dvic.util.NetworkUtilsStateProvider", true, NetworkUtilsStateProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.networkUtils = linker.requestBinding("com.amazon.rabbit.android.util.NetworkUtils", NetworkUtilsStateProvider.class, NetworkUtilsStateProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NetworkUtilsStateProvider get() {
        return new NetworkUtilsStateProvider(this.networkUtils.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.networkUtils);
    }
}
