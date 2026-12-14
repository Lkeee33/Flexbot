package com.amazon.rabbit.android.presentation.wayfinding.autoreasonselection;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class AutoReasonSelectionGuidanceStore$$InjectAdapter extends Binding<AutoReasonSelectionGuidanceStore> implements Provider<AutoReasonSelectionGuidanceStore> {
    private Binding<Context> context;

    public AutoReasonSelectionGuidanceStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.wayfinding.autoreasonselection.AutoReasonSelectionGuidanceStore", "members/com.amazon.rabbit.android.presentation.wayfinding.autoreasonselection.AutoReasonSelectionGuidanceStore", true, AutoReasonSelectionGuidanceStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", AutoReasonSelectionGuidanceStore.class, AutoReasonSelectionGuidanceStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AutoReasonSelectionGuidanceStore get() {
        return new AutoReasonSelectionGuidanceStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
