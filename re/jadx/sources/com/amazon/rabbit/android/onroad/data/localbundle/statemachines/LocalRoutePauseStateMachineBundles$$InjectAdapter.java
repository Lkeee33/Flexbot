package com.amazon.rabbit.android.onroad.data.localbundle.statemachines;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalRoutePauseStateMachineBundles$$InjectAdapter extends Binding<LocalRoutePauseStateMachineBundles> implements Provider<LocalRoutePauseStateMachineBundles>, MembersInjector<LocalRoutePauseStateMachineBundles> {
    private Binding<BaseLocalStopExecutionStateMachineBundle> supertype;

    public LocalRoutePauseStateMachineBundles$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.data.localbundle.statemachines.LocalRoutePauseStateMachineBundles", "members/com.amazon.rabbit.android.onroad.data.localbundle.statemachines.LocalRoutePauseStateMachineBundles", false, LocalRoutePauseStateMachineBundles.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.onroad.data.localbundle.statemachines.BaseLocalStopExecutionStateMachineBundle", LocalRoutePauseStateMachineBundles.class, LocalRoutePauseStateMachineBundles$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalRoutePauseStateMachineBundles get() {
        LocalRoutePauseStateMachineBundles localRoutePauseStateMachineBundles = new LocalRoutePauseStateMachineBundles();
        injectMembers(localRoutePauseStateMachineBundles);
        return localRoutePauseStateMachineBundles;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(LocalRoutePauseStateMachineBundles localRoutePauseStateMachineBundles) {
        this.supertype.injectMembers(localRoutePauseStateMachineBundles);
    }
}
