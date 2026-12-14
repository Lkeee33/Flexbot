package com.amazon.rabbit.android.data.remoteconfig;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LocalRemoteFeatureOverrideStore$$InjectAdapter extends Binding<LocalRemoteFeatureOverrideStore> implements Provider<LocalRemoteFeatureOverrideStore> {
    private Binding<Context> context;

    public LocalRemoteFeatureOverrideStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.remoteconfig.LocalRemoteFeatureOverrideStore", "members/com.amazon.rabbit.android.data.remoteconfig.LocalRemoteFeatureOverrideStore", true, LocalRemoteFeatureOverrideStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LocalRemoteFeatureOverrideStore.class, LocalRemoteFeatureOverrideStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalRemoteFeatureOverrideStore get() {
        return new LocalRemoteFeatureOverrideStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
