package com.amazon.rabbit.android.presentation.stops.delegate;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class BottleDepositLauncherImpl$$InjectAdapter extends Binding<BottleDepositLauncherImpl> implements Provider<BottleDepositLauncherImpl> {
    public BottleDepositLauncherImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.stops.delegate.BottleDepositLauncherImpl", "members/com.amazon.rabbit.android.presentation.stops.delegate.BottleDepositLauncherImpl", false, BottleDepositLauncherImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BottleDepositLauncherImpl get() {
        return new BottleDepositLauncherImpl();
    }
}
