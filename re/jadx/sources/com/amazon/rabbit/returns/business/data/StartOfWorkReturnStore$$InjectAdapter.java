package com.amazon.rabbit.returns.business.data;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class StartOfWorkReturnStore$$InjectAdapter extends Binding<StartOfWorkReturnStore> implements Provider<StartOfWorkReturnStore> {
    private Binding<Context> context;

    public StartOfWorkReturnStore$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.data.StartOfWorkReturnStore", "members/com.amazon.rabbit.returns.business.data.StartOfWorkReturnStore", true, StartOfWorkReturnStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", StartOfWorkReturnStore.class, StartOfWorkReturnStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StartOfWorkReturnStore get() {
        return new StartOfWorkReturnStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
