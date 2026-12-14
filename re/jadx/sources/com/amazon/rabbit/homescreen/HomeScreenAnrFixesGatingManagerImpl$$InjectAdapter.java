package com.amazon.rabbit.homescreen;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class HomeScreenAnrFixesGatingManagerImpl$$InjectAdapter extends Binding<HomeScreenAnrFixesGatingManagerImpl> implements Provider<HomeScreenAnrFixesGatingManagerImpl> {
    private Binding<WeblabManager> weblabManager;

    public HomeScreenAnrFixesGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.homescreen.HomeScreenAnrFixesGatingManagerImpl", "members/com.amazon.rabbit.homescreen.HomeScreenAnrFixesGatingManagerImpl", false, HomeScreenAnrFixesGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", HomeScreenAnrFixesGatingManagerImpl.class, HomeScreenAnrFixesGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HomeScreenAnrFixesGatingManagerImpl get() {
        return new HomeScreenAnrFixesGatingManagerImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
