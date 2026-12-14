package com.amazon.rabbit.android.payments.utils;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ActiveKeyDataProvider$$InjectAdapter extends Binding<ActiveKeyDataProvider> implements Provider<ActiveKeyDataProvider> {
    private Binding<Context> context;

    public ActiveKeyDataProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.utils.ActiveKeyDataProvider", "members/com.amazon.rabbit.android.payments.utils.ActiveKeyDataProvider", true, ActiveKeyDataProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ActiveKeyDataProvider.class, ActiveKeyDataProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ActiveKeyDataProvider get() {
        return new ActiveKeyDataProvider(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
