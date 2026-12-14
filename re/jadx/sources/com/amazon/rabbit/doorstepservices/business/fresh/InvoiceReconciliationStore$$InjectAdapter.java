package com.amazon.rabbit.doorstepservices.business.fresh;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class InvoiceReconciliationStore$$InjectAdapter extends Binding<InvoiceReconciliationStore> implements Provider<InvoiceReconciliationStore> {
    private Binding<Context> context;

    public InvoiceReconciliationStore$$InjectAdapter() {
        super("com.amazon.rabbit.doorstepservices.business.fresh.InvoiceReconciliationStore", "members/com.amazon.rabbit.doorstepservices.business.fresh.InvoiceReconciliationStore", true, InvoiceReconciliationStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", InvoiceReconciliationStore.class, InvoiceReconciliationStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InvoiceReconciliationStore get() {
        return new InvoiceReconciliationStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
