package com.amazon.rabbit.android.payments.sdk.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class CashloadStore$$InjectAdapter extends Binding<CashloadStore> implements Provider<CashloadStore> {
    private Binding<Context> context;

    public CashloadStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.sdk.util.CashloadStore", "members/com.amazon.rabbit.android.payments.sdk.util.CashloadStore", true, CashloadStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", CashloadStore.class, CashloadStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CashloadStore get() {
        return new CashloadStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
