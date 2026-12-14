package com.amazon.rabbit.android.guidance.data;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DriverGuidanceStateMachineDataSynchronizer$$InjectAdapter extends Binding<DriverGuidanceStateMachineDataSynchronizer> implements Provider<DriverGuidanceStateMachineDataSynchronizer>, MembersInjector<DriverGuidanceStateMachineDataSynchronizer> {
    private Binding<Context> context;

    public DriverGuidanceStateMachineDataSynchronizer$$InjectAdapter() {
        super("com.amazon.rabbit.android.guidance.data.DriverGuidanceStateMachineDataSynchronizer", "members/com.amazon.rabbit.android.guidance.data.DriverGuidanceStateMachineDataSynchronizer", false, DriverGuidanceStateMachineDataSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DriverGuidanceStateMachineDataSynchronizer.class, DriverGuidanceStateMachineDataSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DriverGuidanceStateMachineDataSynchronizer get() {
        DriverGuidanceStateMachineDataSynchronizer driverGuidanceStateMachineDataSynchronizer = new DriverGuidanceStateMachineDataSynchronizer();
        injectMembers(driverGuidanceStateMachineDataSynchronizer);
        return driverGuidanceStateMachineDataSynchronizer;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(DriverGuidanceStateMachineDataSynchronizer driverGuidanceStateMachineDataSynchronizer) {
        driverGuidanceStateMachineDataSynchronizer.context = this.context.get();
    }
}
