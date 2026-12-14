package com.amazon.rabbit.pickup;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class LocalAssetStateMachineProvider$$InjectAdapter extends Binding<LocalAssetStateMachineProvider> implements Provider<LocalAssetStateMachineProvider> {
    private Binding<Context> context;

    public LocalAssetStateMachineProvider$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.LocalAssetStateMachineProvider", "members/com.amazon.rabbit.pickup.LocalAssetStateMachineProvider", false, LocalAssetStateMachineProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LocalAssetStateMachineProvider.class, LocalAssetStateMachineProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalAssetStateMachineProvider get() {
        return new LocalAssetStateMachineProvider(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
