package com.amazon.ironhide.synchronizer;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes24.dex */
public final class RabbitIronhideHelperSynchronizer$$InjectAdapter extends Binding<RabbitIronhideHelperSynchronizer> implements Provider<RabbitIronhideHelperSynchronizer>, MembersInjector<RabbitIronhideHelperSynchronizer> {
    private Binding<Context> context;

    public RabbitIronhideHelperSynchronizer$$InjectAdapter() {
        super("com.amazon.ironhide.synchronizer.RabbitIronhideHelperSynchronizer", "members/com.amazon.ironhide.synchronizer.RabbitIronhideHelperSynchronizer", false, RabbitIronhideHelperSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RabbitIronhideHelperSynchronizer.class, RabbitIronhideHelperSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitIronhideHelperSynchronizer get() {
        RabbitIronhideHelperSynchronizer rabbitIronhideHelperSynchronizer = new RabbitIronhideHelperSynchronizer();
        injectMembers(rabbitIronhideHelperSynchronizer);
        return rabbitIronhideHelperSynchronizer;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(RabbitIronhideHelperSynchronizer rabbitIronhideHelperSynchronizer) {
        rabbitIronhideHelperSynchronizer.context = this.context.get();
    }
}
