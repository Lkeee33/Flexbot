package com.amazon.rabbit.android.data.localrushretial;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LocalRushRetailRoutingStore$$InjectAdapter extends Binding<LocalRushRetailRoutingStore> implements Provider<LocalRushRetailRoutingStore> {
    private Binding<Context> context;

    public LocalRushRetailRoutingStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.localrushretial.LocalRushRetailRoutingStore", "members/com.amazon.rabbit.android.data.localrushretial.LocalRushRetailRoutingStore", false, LocalRushRetailRoutingStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LocalRushRetailRoutingStore.class, LocalRushRetailRoutingStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalRushRetailRoutingStore get() {
        return new LocalRushRetailRoutingStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
