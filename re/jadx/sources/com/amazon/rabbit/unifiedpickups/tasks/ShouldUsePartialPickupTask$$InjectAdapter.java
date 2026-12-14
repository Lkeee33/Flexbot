package com.amazon.rabbit.unifiedpickups.tasks;

import com.amazon.rabbit.unifiedpickups.gating.DoorstepPickupProductDetailsGate;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ShouldUsePartialPickupTask$$InjectAdapter extends Binding<ShouldUsePartialPickupTask> implements Provider<ShouldUsePartialPickupTask>, MembersInjector<ShouldUsePartialPickupTask> {
    private Binding<DoorstepPickupProductDetailsGate> gate;

    public ShouldUsePartialPickupTask$$InjectAdapter() {
        super("com.amazon.rabbit.unifiedpickups.tasks.ShouldUsePartialPickupTask", "members/com.amazon.rabbit.unifiedpickups.tasks.ShouldUsePartialPickupTask", false, ShouldUsePartialPickupTask.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.gate = linker.requestBinding("com.amazon.rabbit.unifiedpickups.gating.DoorstepPickupProductDetailsGate", ShouldUsePartialPickupTask.class, ShouldUsePartialPickupTask$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ShouldUsePartialPickupTask get() {
        ShouldUsePartialPickupTask shouldUsePartialPickupTask = new ShouldUsePartialPickupTask();
        injectMembers(shouldUsePartialPickupTask);
        return shouldUsePartialPickupTask;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.gate);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(ShouldUsePartialPickupTask shouldUsePartialPickupTask) {
        shouldUsePartialPickupTask.gate = this.gate.get();
    }
}
