package com.amazon.accesspointdxcore.modules.odin.utils;

import com.amazon.accesspointdx.common.interfaces.WeblabProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class WeblabUtil$$InjectAdapter extends Binding<WeblabUtil> implements Provider<WeblabUtil> {
    private Binding<WeblabProvider> weblabProvider;

    public WeblabUtil$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.utils.WeblabUtil", "members/com.amazon.accesspointdxcore.modules.odin.utils.WeblabUtil", true, WeblabUtil.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabProvider = linker.requestBinding("com.amazon.accesspointdx.common.interfaces.WeblabProvider", WeblabUtil.class, WeblabUtil$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WeblabUtil get() {
        return new WeblabUtil(this.weblabProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabProvider);
    }
}
