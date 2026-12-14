package com.amazon.rabbit.returns.business.revy.persistence;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class RevyADOLNotificationStoreImpl$$InjectAdapter extends Binding<RevyADOLNotificationStoreImpl> implements Provider<RevyADOLNotificationStoreImpl> {
    private Binding<Context> context;

    public RevyADOLNotificationStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.revy.persistence.RevyADOLNotificationStoreImpl", "members/com.amazon.rabbit.returns.business.revy.persistence.RevyADOLNotificationStoreImpl", true, RevyADOLNotificationStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RevyADOLNotificationStoreImpl.class, RevyADOLNotificationStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RevyADOLNotificationStoreImpl get() {
        return new RevyADOLNotificationStoreImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
