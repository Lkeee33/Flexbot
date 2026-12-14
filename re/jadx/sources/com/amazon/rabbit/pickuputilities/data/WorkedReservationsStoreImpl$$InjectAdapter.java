package com.amazon.rabbit.pickuputilities.data;

import android.content.Context;
import com.amazon.rabbit.quickcommerce.QuickCommerceGatingManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class WorkedReservationsStoreImpl$$InjectAdapter extends Binding<WorkedReservationsStoreImpl> implements Provider<WorkedReservationsStoreImpl> {
    private Binding<Context> context;
    private Binding<QuickCommerceGatingManager> quickCommerceGatingManager;

    public WorkedReservationsStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.pickuputilities.data.WorkedReservationsStoreImpl", "members/com.amazon.rabbit.pickuputilities.data.WorkedReservationsStoreImpl", true, WorkedReservationsStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WorkedReservationsStoreImpl.class, WorkedReservationsStoreImpl$$InjectAdapter.class.getClassLoader());
        this.quickCommerceGatingManager = linker.requestBinding("com.amazon.rabbit.quickcommerce.QuickCommerceGatingManager", WorkedReservationsStoreImpl.class, WorkedReservationsStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WorkedReservationsStoreImpl get() {
        return new WorkedReservationsStoreImpl(this.context.get(), this.quickCommerceGatingManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.quickCommerceGatingManager);
    }
}
