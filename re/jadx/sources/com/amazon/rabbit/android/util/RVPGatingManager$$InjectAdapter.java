package com.amazon.rabbit.android.util;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class RVPGatingManager$$InjectAdapter extends Binding<RVPGatingManager> implements Provider<RVPGatingManager> {
    private Binding<WeblabManager> webManager;

    public RVPGatingManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.RVPGatingManager", "members/com.amazon.rabbit.android.util.RVPGatingManager", true, RVPGatingManager.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.webManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", RVPGatingManager.class, RVPGatingManager$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RVPGatingManager get() {
        return new RVPGatingManager(this.webManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.webManager);
    }
}
