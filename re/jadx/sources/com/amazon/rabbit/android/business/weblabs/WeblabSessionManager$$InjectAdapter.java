package com.amazon.rabbit.android.business.weblabs;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class WeblabSessionManager$$InjectAdapter extends Binding<WeblabSessionManager> implements Provider<WeblabSessionManager> {
    private Binding<Context> context;

    public WeblabSessionManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.weblabs.WeblabSessionManager", "members/com.amazon.rabbit.android.business.weblabs.WeblabSessionManager", true, WeblabSessionManager.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WeblabSessionManager.class, WeblabSessionManager$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WeblabSessionManager get() {
        return new WeblabSessionManager(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
