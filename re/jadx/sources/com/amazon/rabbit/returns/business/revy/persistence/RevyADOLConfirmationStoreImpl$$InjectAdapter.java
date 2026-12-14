package com.amazon.rabbit.returns.business.revy.persistence;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class RevyADOLConfirmationStoreImpl$$InjectAdapter extends Binding<RevyADOLConfirmationStoreImpl> implements Provider<RevyADOLConfirmationStoreImpl> {
    private Binding<Context> context;

    public RevyADOLConfirmationStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.revy.persistence.RevyADOLConfirmationStoreImpl", "members/com.amazon.rabbit.returns.business.revy.persistence.RevyADOLConfirmationStoreImpl", true, RevyADOLConfirmationStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RevyADOLConfirmationStoreImpl.class, RevyADOLConfirmationStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RevyADOLConfirmationStoreImpl get() {
        return new RevyADOLConfirmationStoreImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
