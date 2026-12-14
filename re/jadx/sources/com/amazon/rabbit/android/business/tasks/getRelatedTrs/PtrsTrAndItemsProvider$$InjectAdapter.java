package com.amazon.rabbit.android.business.tasks.getRelatedTrs;

import com.amazon.rabbit.android.data.ptrs.PtrsGateway;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class PtrsTrAndItemsProvider$$InjectAdapter extends Binding<PtrsTrAndItemsProvider> implements Provider<PtrsTrAndItemsProvider> {
    private Binding<PtrsGateway> ptrsGateway;

    public PtrsTrAndItemsProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.getRelatedTrs.PtrsTrAndItemsProvider", "members/com.amazon.rabbit.android.business.tasks.getRelatedTrs.PtrsTrAndItemsProvider", true, PtrsTrAndItemsProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.ptrsGateway = linker.requestBinding("com.amazon.rabbit.android.data.ptrs.PtrsGateway", PtrsTrAndItemsProvider.class, PtrsTrAndItemsProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PtrsTrAndItemsProvider get() {
        return new PtrsTrAndItemsProvider(this.ptrsGateway.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.ptrsGateway);
    }
}
