package com.amazon.rabbit.android.driversafety.hazardfeedback.statemachine;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DogHazardFeedbackStateMachineDataSynchronizer$$InjectAdapter extends Binding<DogHazardFeedbackStateMachineDataSynchronizer> implements Provider<DogHazardFeedbackStateMachineDataSynchronizer>, MembersInjector<DogHazardFeedbackStateMachineDataSynchronizer> {
    private Binding<Context> context;

    public DogHazardFeedbackStateMachineDataSynchronizer$$InjectAdapter() {
        super("com.amazon.rabbit.android.driversafety.hazardfeedback.statemachine.DogHazardFeedbackStateMachineDataSynchronizer", "members/com.amazon.rabbit.android.driversafety.hazardfeedback.statemachine.DogHazardFeedbackStateMachineDataSynchronizer", false, DogHazardFeedbackStateMachineDataSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DogHazardFeedbackStateMachineDataSynchronizer.class, DogHazardFeedbackStateMachineDataSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DogHazardFeedbackStateMachineDataSynchronizer get() {
        DogHazardFeedbackStateMachineDataSynchronizer dogHazardFeedbackStateMachineDataSynchronizer = new DogHazardFeedbackStateMachineDataSynchronizer();
        injectMembers(dogHazardFeedbackStateMachineDataSynchronizer);
        return dogHazardFeedbackStateMachineDataSynchronizer;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(DogHazardFeedbackStateMachineDataSynchronizer dogHazardFeedbackStateMachineDataSynchronizer) {
        dogHazardFeedbackStateMachineDataSynchronizer.context = this.context.get();
    }
}
