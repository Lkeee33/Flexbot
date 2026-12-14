package com.amazon.rabbit.sds;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class SDSMigrationGatingManagerImpl$$InjectAdapter extends Binding<SDSMigrationGatingManagerImpl> implements Provider<SDSMigrationGatingManagerImpl> {
    private Binding<WeblabManager> weblabManager;

    public SDSMigrationGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.sds.SDSMigrationGatingManagerImpl", "members/com.amazon.rabbit.sds.SDSMigrationGatingManagerImpl", false, SDSMigrationGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", SDSMigrationGatingManagerImpl.class, SDSMigrationGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SDSMigrationGatingManagerImpl get() {
        return new SDSMigrationGatingManagerImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
