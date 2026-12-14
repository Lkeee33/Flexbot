package com.amazon.switchyard.logging;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class SharedPreferencesWrapper$$InjectAdapter extends Binding<SharedPreferencesWrapper> implements Provider<SharedPreferencesWrapper> {
    private Binding<Context> context;

    public SharedPreferencesWrapper$$InjectAdapter() {
        super("com.amazon.switchyard.logging.SharedPreferencesWrapper", "members/com.amazon.switchyard.logging.SharedPreferencesWrapper", false, SharedPreferencesWrapper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SharedPreferencesWrapper.class, SharedPreferencesWrapper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SharedPreferencesWrapper get() {
        return new SharedPreferencesWrapper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
