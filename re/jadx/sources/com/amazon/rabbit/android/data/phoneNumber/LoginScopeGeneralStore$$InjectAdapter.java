package com.amazon.rabbit.android.data.phoneNumber;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LoginScopeGeneralStore$$InjectAdapter extends Binding<LoginScopeGeneralStore> implements Provider<LoginScopeGeneralStore> {
    private Binding<Context> context;

    public LoginScopeGeneralStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.phoneNumber.LoginScopeGeneralStore", "members/com.amazon.rabbit.android.data.phoneNumber.LoginScopeGeneralStore", true, LoginScopeGeneralStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LoginScopeGeneralStore.class, LoginScopeGeneralStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LoginScopeGeneralStore get() {
        return new LoginScopeGeneralStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
