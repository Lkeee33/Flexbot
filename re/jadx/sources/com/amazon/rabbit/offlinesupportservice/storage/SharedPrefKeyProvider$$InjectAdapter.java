package com.amazon.rabbit.offlinesupportservice.storage;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class SharedPrefKeyProvider$$InjectAdapter extends Binding<SharedPrefKeyProvider> implements Provider<SharedPrefKeyProvider> {
    private Binding<Context> context;

    public SharedPrefKeyProvider$$InjectAdapter() {
        super("com.amazon.rabbit.offlinesupportservice.storage.SharedPrefKeyProvider", "members/com.amazon.rabbit.offlinesupportservice.storage.SharedPrefKeyProvider", false, SharedPrefKeyProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SharedPrefKeyProvider.class, SharedPrefKeyProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SharedPrefKeyProvider get() {
        return new SharedPrefKeyProvider(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
