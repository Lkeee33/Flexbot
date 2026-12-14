package com.amazon.rabbit.android.workload.feedback.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class WorkloadFeedbackStore$$InjectAdapter extends Binding<WorkloadFeedbackStore> implements Provider<WorkloadFeedbackStore> {
    private Binding<Context> context;

    public WorkloadFeedbackStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.workload.feedback.util.WorkloadFeedbackStore", "members/com.amazon.rabbit.android.workload.feedback.util.WorkloadFeedbackStore", false, WorkloadFeedbackStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WorkloadFeedbackStore.class, WorkloadFeedbackStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WorkloadFeedbackStore get() {
        return new WorkloadFeedbackStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
