package com.amazon.rabbit.pickup.commingle.pref;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class CommingledRoutesDataStore$$InjectAdapter extends Binding<CommingledRoutesDataStore> implements Provider<CommingledRoutesDataStore> {
    private Binding<Context> context;

    public CommingledRoutesDataStore$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.commingle.pref.CommingledRoutesDataStore", "members/com.amazon.rabbit.pickup.commingle.pref.CommingledRoutesDataStore", false, CommingledRoutesDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", CommingledRoutesDataStore.class, CommingledRoutesDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CommingledRoutesDataStore get() {
        return new CommingledRoutesDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
