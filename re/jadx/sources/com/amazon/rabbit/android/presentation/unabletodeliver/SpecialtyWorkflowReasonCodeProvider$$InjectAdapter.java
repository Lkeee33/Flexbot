package com.amazon.rabbit.android.presentation.unabletodeliver;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class SpecialtyWorkflowReasonCodeProvider$$InjectAdapter extends Binding<SpecialtyWorkflowReasonCodeProvider> implements Provider<SpecialtyWorkflowReasonCodeProvider> {
    private Binding<Context> context;

    public SpecialtyWorkflowReasonCodeProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.unabletodeliver.SpecialtyWorkflowReasonCodeProvider", "members/com.amazon.rabbit.android.presentation.unabletodeliver.SpecialtyWorkflowReasonCodeProvider", false, SpecialtyWorkflowReasonCodeProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SpecialtyWorkflowReasonCodeProvider.class, SpecialtyWorkflowReasonCodeProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SpecialtyWorkflowReasonCodeProvider get() {
        return new SpecialtyWorkflowReasonCodeProvider(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
