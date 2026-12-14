package com.amazon.rabbit.android.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class EnableCashloadExternalResponseStore$$InjectAdapter extends Binding<EnableCashloadExternalResponseStore> implements Provider<EnableCashloadExternalResponseStore> {
    private Binding<Context> context;

    public EnableCashloadExternalResponseStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.EnableCashloadExternalResponseStore", "members/com.amazon.rabbit.android.util.EnableCashloadExternalResponseStore", false, EnableCashloadExternalResponseStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", EnableCashloadExternalResponseStore.class, EnableCashloadExternalResponseStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EnableCashloadExternalResponseStore get() {
        return new EnableCashloadExternalResponseStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
