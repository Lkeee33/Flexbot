package com.amazon.rabbit.arrivalscan;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class LateCheckinGatingManagerImpl$$InjectAdapter extends Binding<LateCheckinGatingManagerImpl> implements Provider<LateCheckinGatingManagerImpl> {
    private Binding<WeblabManager> weblabManager;

    public LateCheckinGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.arrivalscan.LateCheckinGatingManagerImpl", "members/com.amazon.rabbit.arrivalscan.LateCheckinGatingManagerImpl", false, LateCheckinGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", LateCheckinGatingManagerImpl.class, LateCheckinGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LateCheckinGatingManagerImpl get() {
        return new LateCheckinGatingManagerImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
