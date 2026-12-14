package com.amazon.rabbit.android.presentation.login;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class LoginSharedPreferencesHelper$$InjectAdapter extends Binding<LoginSharedPreferencesHelper> implements Provider<LoginSharedPreferencesHelper> {
    private Binding<Context> context;

    public LoginSharedPreferencesHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.login.LoginSharedPreferencesHelper", "members/com.amazon.rabbit.android.presentation.login.LoginSharedPreferencesHelper", false, LoginSharedPreferencesHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", LoginSharedPreferencesHelper.class, LoginSharedPreferencesHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LoginSharedPreferencesHelper get() {
        return new LoginSharedPreferencesHelper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
