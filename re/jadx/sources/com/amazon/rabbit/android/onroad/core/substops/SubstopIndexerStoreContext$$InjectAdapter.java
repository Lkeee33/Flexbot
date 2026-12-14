package com.amazon.rabbit.android.onroad.core.substops;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SubstopIndexerStoreContext$$InjectAdapter extends Binding<SubstopIndexerStoreContext> implements Provider<SubstopIndexerStoreContext> {
    private Binding<Context> context;

    public SubstopIndexerStoreContext$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStoreContext", "members/com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStoreContext", true, SubstopIndexerStoreContext.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SubstopIndexerStoreContext.class, SubstopIndexerStoreContext$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SubstopIndexerStoreContext get() {
        return new SubstopIndexerStoreContext(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
