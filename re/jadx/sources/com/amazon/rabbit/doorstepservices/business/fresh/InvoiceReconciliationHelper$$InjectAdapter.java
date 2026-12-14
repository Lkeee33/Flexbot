package com.amazon.rabbit.doorstepservices.business.fresh;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class InvoiceReconciliationHelper$$InjectAdapter extends Binding<InvoiceReconciliationHelper> implements Provider<InvoiceReconciliationHelper> {
    private Binding<RemoteConfigFacade> remoteConfigFacade;

    public InvoiceReconciliationHelper$$InjectAdapter() {
        super("com.amazon.rabbit.doorstepservices.business.fresh.InvoiceReconciliationHelper", "members/com.amazon.rabbit.doorstepservices.business.fresh.InvoiceReconciliationHelper", false, InvoiceReconciliationHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.remoteConfigFacade = linker.requestBinding("com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade", InvoiceReconciliationHelper.class, InvoiceReconciliationHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InvoiceReconciliationHelper get() {
        return new InvoiceReconciliationHelper(this.remoteConfigFacade.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.remoteConfigFacade);
    }
}
