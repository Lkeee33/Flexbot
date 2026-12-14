package com.amazon.rabbit.android.presentation.login;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class EntrypointHelper$$InjectAdapter extends Binding<EntrypointHelper> implements Provider<EntrypointHelper> {
    private Binding<Context> context;

    public EntrypointHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.login.EntrypointHelper", "members/com.amazon.rabbit.android.presentation.login.EntrypointHelper", false, EntrypointHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", EntrypointHelper.class, EntrypointHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EntrypointHelper get() {
        return new EntrypointHelper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
