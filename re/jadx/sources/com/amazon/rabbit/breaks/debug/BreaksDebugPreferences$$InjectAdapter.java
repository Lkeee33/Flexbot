package com.amazon.rabbit.breaks.debug;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class BreaksDebugPreferences$$InjectAdapter extends Binding<BreaksDebugPreferences> implements Provider<BreaksDebugPreferences> {
    private Binding<Context> context;

    public BreaksDebugPreferences$$InjectAdapter() {
        super("com.amazon.rabbit.breaks.debug.BreaksDebugPreferences", "members/com.amazon.rabbit.breaks.debug.BreaksDebugPreferences", true, BreaksDebugPreferences.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", BreaksDebugPreferences.class, BreaksDebugPreferences$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BreaksDebugPreferences get() {
        return new BreaksDebugPreferences(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
