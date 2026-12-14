package com.amazon.rabbit.android.util;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class RVPSuppressionManager$$InjectAdapter extends Binding<RVPSuppressionManager> implements Provider<RVPSuppressionManager> {
    private Binding<RVPGatingManager> rvpGatingManager;

    public RVPSuppressionManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.RVPSuppressionManager", "members/com.amazon.rabbit.android.util.RVPSuppressionManager", false, RVPSuppressionManager.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.rvpGatingManager = linker.requestBinding("com.amazon.rabbit.android.util.RVPGatingManager", RVPSuppressionManager.class, RVPSuppressionManager$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RVPSuppressionManager get() {
        return new RVPSuppressionManager(this.rvpGatingManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.rvpGatingManager);
    }
}
