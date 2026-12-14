package com.amazon.rabbit.speedtracker;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class UserActionTimeProvider$$InjectAdapter extends Binding<UserActionTimeProvider> implements Provider<UserActionTimeProvider> {
    public UserActionTimeProvider$$InjectAdapter() {
        super("com.amazon.rabbit.speedtracker.UserActionTimeProvider", "members/com.amazon.rabbit.speedtracker.UserActionTimeProvider", true, UserActionTimeProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UserActionTimeProvider get() {
        return new UserActionTimeProvider();
    }
}
