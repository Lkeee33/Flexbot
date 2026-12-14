package com.amazon.rabbit.android.presentation.checkout;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class CheckOutBuilder$$InjectAdapter extends Binding<CheckOutBuilder> implements Provider<CheckOutBuilder> {
    public CheckOutBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.checkout.CheckOutBuilder", "members/com.amazon.rabbit.android.presentation.checkout.CheckOutBuilder", false, CheckOutBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CheckOutBuilder get() {
        return new CheckOutBuilder();
    }
}
