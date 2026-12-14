package com.amazon.rabbit.android.communication.iris.raus;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class IrisRausMigrationGateImpl$$InjectAdapter extends Binding<IrisRausMigrationGateImpl> implements Provider<IrisRausMigrationGateImpl> {
    private Binding<WeblabManager> weblabManager;

    public IrisRausMigrationGateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.communication.iris.raus.IrisRausMigrationGateImpl", "members/com.amazon.rabbit.android.communication.iris.raus.IrisRausMigrationGateImpl", false, IrisRausMigrationGateImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", IrisRausMigrationGateImpl.class, IrisRausMigrationGateImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public IrisRausMigrationGateImpl get() {
        return new IrisRausMigrationGateImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
