package com.amazon.rabbit.android.presentation.maps.feedback.contextual;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class MapsEngagementStateMachineDataSynchronizer$$InjectAdapter extends Binding<MapsEngagementStateMachineDataSynchronizer> implements Provider<MapsEngagementStateMachineDataSynchronizer>, MembersInjector<MapsEngagementStateMachineDataSynchronizer> {
    private Binding<Context> context;

    public MapsEngagementStateMachineDataSynchronizer$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.maps.feedback.contextual.MapsEngagementStateMachineDataSynchronizer", "members/com.amazon.rabbit.android.presentation.maps.feedback.contextual.MapsEngagementStateMachineDataSynchronizer", false, MapsEngagementStateMachineDataSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", MapsEngagementStateMachineDataSynchronizer.class, MapsEngagementStateMachineDataSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MapsEngagementStateMachineDataSynchronizer get() {
        MapsEngagementStateMachineDataSynchronizer mapsEngagementStateMachineDataSynchronizer = new MapsEngagementStateMachineDataSynchronizer();
        injectMembers(mapsEngagementStateMachineDataSynchronizer);
        return mapsEngagementStateMachineDataSynchronizer;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(MapsEngagementStateMachineDataSynchronizer mapsEngagementStateMachineDataSynchronizer) {
        mapsEngagementStateMachineDataSynchronizer.context = this.context.get();
    }
}
