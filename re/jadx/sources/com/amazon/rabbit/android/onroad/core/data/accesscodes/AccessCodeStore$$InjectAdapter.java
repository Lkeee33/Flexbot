package com.amazon.rabbit.android.onroad.core.data.accesscodes;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AccessCodeStore$$InjectAdapter extends Binding<AccessCodeStore> implements Provider<AccessCodeStore> {
    private Binding<Context> context;

    public AccessCodeStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.data.accesscodes.AccessCodeStore", "members/com.amazon.rabbit.android.onroad.core.data.accesscodes.AccessCodeStore", true, AccessCodeStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", AccessCodeStore.class, AccessCodeStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AccessCodeStore get() {
        return new AccessCodeStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
