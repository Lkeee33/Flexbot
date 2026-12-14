package com.amazon.rabbit.android.data.weblabs;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class WeblabLocalOverrideStore$$InjectAdapter extends Binding<WeblabLocalOverrideStore> implements Provider<WeblabLocalOverrideStore> {
    private Binding<Context> context;

    public WeblabLocalOverrideStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.weblabs.WeblabLocalOverrideStore", "members/com.amazon.rabbit.android.data.weblabs.WeblabLocalOverrideStore", true, WeblabLocalOverrideStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WeblabLocalOverrideStore.class, WeblabLocalOverrideStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WeblabLocalOverrideStore get() {
        return new WeblabLocalOverrideStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
