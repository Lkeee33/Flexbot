package com.amazon.rabbit.returns;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ReturnsEnhancementsGatingManagerImpl$$InjectAdapter extends Binding<ReturnsEnhancementsGatingManagerImpl> implements Provider<ReturnsEnhancementsGatingManagerImpl> {
    private Binding<WeblabManager> weblabManager;

    public ReturnsEnhancementsGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.returns.ReturnsEnhancementsGatingManagerImpl", "members/com.amazon.rabbit.returns.ReturnsEnhancementsGatingManagerImpl", false, ReturnsEnhancementsGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", ReturnsEnhancementsGatingManagerImpl.class, ReturnsEnhancementsGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReturnsEnhancementsGatingManagerImpl get() {
        return new ReturnsEnhancementsGatingManagerImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
