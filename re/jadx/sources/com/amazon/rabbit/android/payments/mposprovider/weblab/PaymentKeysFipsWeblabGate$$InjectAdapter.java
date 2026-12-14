package com.amazon.rabbit.android.payments.mposprovider.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PaymentKeysFipsWeblabGate$$InjectAdapter extends Binding<PaymentKeysFipsWeblabGate> implements Provider<PaymentKeysFipsWeblabGate> {
    private Binding<WeblabManager> weblabManager;

    public PaymentKeysFipsWeblabGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.mposprovider.weblab.PaymentKeysFipsWeblabGate", "members/com.amazon.rabbit.android.payments.mposprovider.weblab.PaymentKeysFipsWeblabGate", true, PaymentKeysFipsWeblabGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", PaymentKeysFipsWeblabGate.class, PaymentKeysFipsWeblabGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PaymentKeysFipsWeblabGate get() {
        return new PaymentKeysFipsWeblabGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
