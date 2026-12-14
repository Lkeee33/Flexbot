package com.amazon.rabbit.android.polaroid.gate;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PolaroidGate$$InjectAdapter extends Binding<PolaroidGate> implements Provider<PolaroidGate> {
    private Binding<PolaroidDataSource> dataSource;

    public PolaroidGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.polaroid.gate.PolaroidGate", "members/com.amazon.rabbit.android.polaroid.gate.PolaroidGate", false, PolaroidGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.dataSource = linker.requestBinding("com.amazon.rabbit.android.polaroid.gate.PolaroidDataSource", PolaroidGate.class, PolaroidGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PolaroidGate get() {
        return new PolaroidGate(this.dataSource.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.dataSource);
    }
}
