package com.amazon.rabbit.android.onroad.core.substops;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DropPointGate$$InjectAdapter extends Binding<DropPointGate> implements Provider<DropPointGate> {
    private Binding<WeblabManager> weblabManager;

    public DropPointGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.substops.DropPointGate", "members/com.amazon.rabbit.android.onroad.core.substops.DropPointGate", false, DropPointGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", DropPointGate.class, DropPointGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DropPointGate get() {
        return new DropPointGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
