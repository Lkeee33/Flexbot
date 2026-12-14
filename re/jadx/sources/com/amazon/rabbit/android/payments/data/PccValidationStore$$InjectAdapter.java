package com.amazon.rabbit.android.payments.data;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PccValidationStore$$InjectAdapter extends Binding<PccValidationStore> implements Provider<PccValidationStore> {
    private Binding<Context> context;

    public PccValidationStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.data.PccValidationStore", "members/com.amazon.rabbit.android.payments.data.PccValidationStore", true, PccValidationStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", PccValidationStore.class, PccValidationStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PccValidationStore get() {
        return new PccValidationStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
