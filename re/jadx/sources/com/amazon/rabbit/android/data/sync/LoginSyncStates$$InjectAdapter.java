package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LoginSyncStates$$InjectAdapter extends Binding<LoginSyncStates> implements Provider<LoginSyncStates> {
    private Binding<Context> context;

    public LoginSyncStates$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.sync.LoginSyncStates", "members/com.amazon.rabbit.android.data.sync.LoginSyncStates", true, LoginSyncStates.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LoginSyncStates.class, LoginSyncStates$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LoginSyncStates get() {
        return new LoginSyncStates(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
