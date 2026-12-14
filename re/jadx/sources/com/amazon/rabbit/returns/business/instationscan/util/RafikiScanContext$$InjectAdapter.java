package com.amazon.rabbit.returns.business.instationscan.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class RafikiScanContext$$InjectAdapter extends Binding<RafikiScanContext> implements Provider<RafikiScanContext> {
    private Binding<Context> context;

    public RafikiScanContext$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.instationscan.util.RafikiScanContext", "members/com.amazon.rabbit.returns.business.instationscan.util.RafikiScanContext", true, RafikiScanContext.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RafikiScanContext.class, RafikiScanContext$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RafikiScanContext get() {
        return new RafikiScanContext(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
