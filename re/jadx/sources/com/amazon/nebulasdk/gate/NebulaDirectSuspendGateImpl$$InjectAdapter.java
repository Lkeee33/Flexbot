package com.amazon.nebulasdk.gate;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class NebulaDirectSuspendGateImpl$$InjectAdapter extends Binding<NebulaDirectSuspendGateImpl> implements Provider<NebulaDirectSuspendGateImpl> {
    private Binding<WeblabManager> weblabManager;

    public NebulaDirectSuspendGateImpl$$InjectAdapter() {
        super("com.amazon.nebulasdk.gate.NebulaDirectSuspendGateImpl", "members/com.amazon.nebulasdk.gate.NebulaDirectSuspendGateImpl", false, NebulaDirectSuspendGateImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", NebulaDirectSuspendGateImpl.class, NebulaDirectSuspendGateImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NebulaDirectSuspendGateImpl get() {
        return new NebulaDirectSuspendGateImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
