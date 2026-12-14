package com.amazon.rabbit.android.payments.data.cod;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PaymentStore$$InjectAdapter extends Binding<PaymentStore> implements Provider<PaymentStore> {
    private Binding<Context> context;

    public PaymentStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.data.cod.PaymentStore", "members/com.amazon.rabbit.android.payments.data.cod.PaymentStore", true, PaymentStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", PaymentStore.class, PaymentStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PaymentStore get() {
        return new PaymentStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
