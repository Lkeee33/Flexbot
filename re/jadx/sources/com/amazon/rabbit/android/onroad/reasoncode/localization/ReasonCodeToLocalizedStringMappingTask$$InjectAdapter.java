package com.amazon.rabbit.android.onroad.reasoncode.localization;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ReasonCodeToLocalizedStringMappingTask$$InjectAdapter extends Binding<ReasonCodeToLocalizedStringMappingTask> implements Provider<ReasonCodeToLocalizedStringMappingTask>, MembersInjector<ReasonCodeToLocalizedStringMappingTask> {
    private Binding<Context> context;

    public ReasonCodeToLocalizedStringMappingTask$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.reasoncode.localization.ReasonCodeToLocalizedStringMappingTask", "members/com.amazon.rabbit.android.onroad.reasoncode.localization.ReasonCodeToLocalizedStringMappingTask", false, ReasonCodeToLocalizedStringMappingTask.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ReasonCodeToLocalizedStringMappingTask.class, ReasonCodeToLocalizedStringMappingTask$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReasonCodeToLocalizedStringMappingTask get() {
        ReasonCodeToLocalizedStringMappingTask reasonCodeToLocalizedStringMappingTask = new ReasonCodeToLocalizedStringMappingTask();
        injectMembers(reasonCodeToLocalizedStringMappingTask);
        return reasonCodeToLocalizedStringMappingTask;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(ReasonCodeToLocalizedStringMappingTask reasonCodeToLocalizedStringMappingTask) {
        reasonCodeToLocalizedStringMappingTask.context = this.context.get();
    }
}
