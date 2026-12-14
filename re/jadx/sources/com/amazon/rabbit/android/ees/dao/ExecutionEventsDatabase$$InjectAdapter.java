package com.amazon.rabbit.android.ees.dao;

import android.content.Context;
import com.amazon.rabbit.android.data.dao.DaoEncryptionManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ExecutionEventsDatabase$$InjectAdapter extends Binding<ExecutionEventsDatabase> implements Provider<ExecutionEventsDatabase> {
    private Binding<Context> context;
    private Binding<DaoEncryptionManager> daoEncryptionManager;

    public ExecutionEventsDatabase$$InjectAdapter() {
        super("com.amazon.rabbit.android.ees.dao.ExecutionEventsDatabase", "members/com.amazon.rabbit.android.ees.dao.ExecutionEventsDatabase", false, ExecutionEventsDatabase.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ExecutionEventsDatabase.class, ExecutionEventsDatabase$$InjectAdapter.class.getClassLoader());
        this.daoEncryptionManager = linker.requestBinding("com.amazon.rabbit.android.data.dao.DaoEncryptionManager", ExecutionEventsDatabase.class, ExecutionEventsDatabase$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ExecutionEventsDatabase get() {
        return new ExecutionEventsDatabase(this.context.get(), this.daoEncryptionManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.daoEncryptionManager);
    }
}
