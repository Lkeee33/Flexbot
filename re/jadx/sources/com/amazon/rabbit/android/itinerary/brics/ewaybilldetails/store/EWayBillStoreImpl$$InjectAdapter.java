package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EWayBillStoreImpl$$InjectAdapter extends Binding<EWayBillStoreImpl> implements Provider<EWayBillStoreImpl> {
    private Binding<Context> context;

    public EWayBillStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store.EWayBillStoreImpl", "members/com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.store.EWayBillStoreImpl", true, EWayBillStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", EWayBillStoreImpl.class, EWayBillStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EWayBillStoreImpl get() {
        return new EWayBillStoreImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
