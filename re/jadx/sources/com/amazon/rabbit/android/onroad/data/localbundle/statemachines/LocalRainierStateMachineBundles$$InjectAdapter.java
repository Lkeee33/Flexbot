package com.amazon.rabbit.android.onroad.data.localbundle.statemachines;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalRainierStateMachineBundles$$InjectAdapter extends Binding<LocalRainierStateMachineBundles> implements Provider<LocalRainierStateMachineBundles>, MembersInjector<LocalRainierStateMachineBundles> {
    private Binding<BaseLocalStopExecutionStateMachineBundle> supertype;

    public LocalRainierStateMachineBundles$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.data.localbundle.statemachines.LocalRainierStateMachineBundles", "members/com.amazon.rabbit.android.onroad.data.localbundle.statemachines.LocalRainierStateMachineBundles", false, LocalRainierStateMachineBundles.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.onroad.data.localbundle.statemachines.BaseLocalStopExecutionStateMachineBundle", LocalRainierStateMachineBundles.class, LocalRainierStateMachineBundles$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalRainierStateMachineBundles get() {
        LocalRainierStateMachineBundles localRainierStateMachineBundles = new LocalRainierStateMachineBundles();
        injectMembers(localRainierStateMachineBundles);
        return localRainierStateMachineBundles;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(LocalRainierStateMachineBundles localRainierStateMachineBundles) {
        this.supertype.injectMembers(localRainierStateMachineBundles);
    }
}
