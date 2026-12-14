package com.amazon.rabbit.android.darkmode.business;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RabbitDarkModeStore$$InjectAdapter extends Binding<RabbitDarkModeStore> implements Provider<RabbitDarkModeStore> {
    private Binding<Context> context;

    public RabbitDarkModeStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.darkmode.business.RabbitDarkModeStore", "members/com.amazon.rabbit.android.darkmode.business.RabbitDarkModeStore", true, RabbitDarkModeStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RabbitDarkModeStore.class, RabbitDarkModeStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitDarkModeStore get() {
        return new RabbitDarkModeStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
