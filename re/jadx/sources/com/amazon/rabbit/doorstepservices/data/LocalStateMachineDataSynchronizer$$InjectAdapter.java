package com.amazon.rabbit.doorstepservices.data;

import android.content.res.AssetManager;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;

/* JADX INFO: loaded from: classes15.dex */
public final class LocalStateMachineDataSynchronizer$$InjectAdapter extends Binding<LocalStateMachineDataSynchronizer> implements MembersInjector<LocalStateMachineDataSynchronizer> {
    private Binding<AssetManager> assetManager;

    public LocalStateMachineDataSynchronizer$$InjectAdapter() {
        super(null, "members/com.amazon.rabbit.doorstepservices.data.LocalStateMachineDataSynchronizer", false, LocalStateMachineDataSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.assetManager = linker.requestBinding("android.content.res.AssetManager", LocalStateMachineDataSynchronizer.class, LocalStateMachineDataSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.assetManager);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(LocalStateMachineDataSynchronizer localStateMachineDataSynchronizer) {
        localStateMachineDataSynchronizer.assetManager = this.assetManager.get();
    }
}
