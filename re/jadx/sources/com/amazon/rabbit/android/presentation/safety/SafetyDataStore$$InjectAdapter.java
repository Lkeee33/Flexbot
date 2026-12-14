package com.amazon.rabbit.android.presentation.safety;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class SafetyDataStore$$InjectAdapter extends Binding<SafetyDataStore> implements Provider<SafetyDataStore> {
    private Binding<Context> context;

    public SafetyDataStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.safety.SafetyDataStore", "members/com.amazon.rabbit.android.presentation.safety.SafetyDataStore", false, SafetyDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SafetyDataStore.class, SafetyDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SafetyDataStore get() {
        return new SafetyDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
