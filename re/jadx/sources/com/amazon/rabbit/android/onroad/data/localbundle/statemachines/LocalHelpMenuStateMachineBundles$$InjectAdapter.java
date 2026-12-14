package com.amazon.rabbit.android.onroad.data.localbundle.statemachines;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalHelpMenuStateMachineBundles$$InjectAdapter extends Binding<LocalHelpMenuStateMachineBundles> implements Provider<LocalHelpMenuStateMachineBundles>, MembersInjector<LocalHelpMenuStateMachineBundles> {
    private Binding<BaseLocalStopExecutionStateMachineBundle> supertype;

    public LocalHelpMenuStateMachineBundles$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.data.localbundle.statemachines.LocalHelpMenuStateMachineBundles", "members/com.amazon.rabbit.android.onroad.data.localbundle.statemachines.LocalHelpMenuStateMachineBundles", false, LocalHelpMenuStateMachineBundles.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.onroad.data.localbundle.statemachines.BaseLocalStopExecutionStateMachineBundle", LocalHelpMenuStateMachineBundles.class, LocalHelpMenuStateMachineBundles$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalHelpMenuStateMachineBundles get() {
        LocalHelpMenuStateMachineBundles localHelpMenuStateMachineBundles = new LocalHelpMenuStateMachineBundles();
        injectMembers(localHelpMenuStateMachineBundles);
        return localHelpMenuStateMachineBundles;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(LocalHelpMenuStateMachineBundles localHelpMenuStateMachineBundles) {
        this.supertype.injectMembers(localHelpMenuStateMachineBundles);
    }
}
