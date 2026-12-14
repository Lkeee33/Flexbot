package com.amazon.rabbit.android.data.weblabs;

import android.content.Context;
import com.amazon.rabbit.android.business.authentication.Authenticator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class WeblabLoginSyncStateStore$$InjectAdapter extends Binding<WeblabLoginSyncStateStore> implements Provider<WeblabLoginSyncStateStore> {
    private Binding<Authenticator> authenticator;
    private Binding<Context> context;

    public WeblabLoginSyncStateStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.weblabs.WeblabLoginSyncStateStore", "members/com.amazon.rabbit.android.data.weblabs.WeblabLoginSyncStateStore", true, WeblabLoginSyncStateStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WeblabLoginSyncStateStore.class, WeblabLoginSyncStateStore$$InjectAdapter.class.getClassLoader());
        this.authenticator = linker.requestBinding("com.amazon.rabbit.android.business.authentication.Authenticator", WeblabLoginSyncStateStore.class, WeblabLoginSyncStateStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WeblabLoginSyncStateStore get() {
        return new WeblabLoginSyncStateStore(this.context.get(), this.authenticator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.authenticator);
    }
}
