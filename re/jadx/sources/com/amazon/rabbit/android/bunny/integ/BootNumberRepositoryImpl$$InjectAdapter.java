package com.amazon.rabbit.android.bunny.integ;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class BootNumberRepositoryImpl$$InjectAdapter extends Binding<BootNumberRepositoryImpl> implements Provider<BootNumberRepositoryImpl> {
    private Binding<Context> context;

    public BootNumberRepositoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.bunny.integ.BootNumberRepositoryImpl", "members/com.amazon.rabbit.android.bunny.integ.BootNumberRepositoryImpl", false, BootNumberRepositoryImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", BootNumberRepositoryImpl.class, BootNumberRepositoryImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BootNumberRepositoryImpl get() {
        return new BootNumberRepositoryImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
