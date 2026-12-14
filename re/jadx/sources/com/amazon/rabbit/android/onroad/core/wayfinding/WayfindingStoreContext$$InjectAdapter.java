package com.amazon.rabbit.android.onroad.core.wayfinding;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WayfindingStoreContext$$InjectAdapter extends Binding<WayfindingStoreContext> implements Provider<WayfindingStoreContext> {
    private Binding<Context> context;

    public WayfindingStoreContext$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStoreContext", "members/com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStoreContext", true, WayfindingStoreContext.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WayfindingStoreContext.class, WayfindingStoreContext$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WayfindingStoreContext get() {
        return new WayfindingStoreContext(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
