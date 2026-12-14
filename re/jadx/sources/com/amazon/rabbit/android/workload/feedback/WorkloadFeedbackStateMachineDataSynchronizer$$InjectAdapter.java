package com.amazon.rabbit.android.workload.feedback;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class WorkloadFeedbackStateMachineDataSynchronizer$$InjectAdapter extends Binding<WorkloadFeedbackStateMachineDataSynchronizer> implements Provider<WorkloadFeedbackStateMachineDataSynchronizer>, MembersInjector<WorkloadFeedbackStateMachineDataSynchronizer> {
    private Binding<Context> context;

    public WorkloadFeedbackStateMachineDataSynchronizer$$InjectAdapter() {
        super("com.amazon.rabbit.android.workload.feedback.WorkloadFeedbackStateMachineDataSynchronizer", "members/com.amazon.rabbit.android.workload.feedback.WorkloadFeedbackStateMachineDataSynchronizer", false, WorkloadFeedbackStateMachineDataSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WorkloadFeedbackStateMachineDataSynchronizer.class, WorkloadFeedbackStateMachineDataSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WorkloadFeedbackStateMachineDataSynchronizer get() {
        WorkloadFeedbackStateMachineDataSynchronizer workloadFeedbackStateMachineDataSynchronizer = new WorkloadFeedbackStateMachineDataSynchronizer();
        injectMembers(workloadFeedbackStateMachineDataSynchronizer);
        return workloadFeedbackStateMachineDataSynchronizer;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(WorkloadFeedbackStateMachineDataSynchronizer workloadFeedbackStateMachineDataSynchronizer) {
        workloadFeedbackStateMachineDataSynchronizer.context = this.context.get();
    }
}
