package com.amazon.rabbit.androidPokedexLibrary.store;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class LearningPortalStore$$InjectAdapter extends Binding<LearningPortalStore> implements Provider<LearningPortalStore> {
    private Binding<Context> context;

    public LearningPortalStore$$InjectAdapter() {
        super("com.amazon.rabbit.androidPokedexLibrary.store.LearningPortalStore", "members/com.amazon.rabbit.androidPokedexLibrary.store.LearningPortalStore", false, LearningPortalStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LearningPortalStore.class, LearningPortalStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LearningPortalStore get() {
        return new LearningPortalStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
