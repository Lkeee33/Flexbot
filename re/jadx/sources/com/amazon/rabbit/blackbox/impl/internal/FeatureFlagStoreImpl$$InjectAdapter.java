package com.amazon.rabbit.blackbox.impl.internal;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class FeatureFlagStoreImpl$$InjectAdapter extends Binding<FeatureFlagStoreImpl> implements Provider<FeatureFlagStoreImpl> {
    private Binding<Context> context;

    public FeatureFlagStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.blackbox.impl.internal.FeatureFlagStoreImpl", "members/com.amazon.rabbit.blackbox.impl.internal.FeatureFlagStoreImpl", false, FeatureFlagStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", FeatureFlagStoreImpl.class, FeatureFlagStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public FeatureFlagStoreImpl get() {
        return new FeatureFlagStoreImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
