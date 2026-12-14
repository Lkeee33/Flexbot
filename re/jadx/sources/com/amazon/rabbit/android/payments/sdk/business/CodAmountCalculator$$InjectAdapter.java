package com.amazon.rabbit.android.payments.sdk.business;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class CodAmountCalculator$$InjectAdapter extends Binding<CodAmountCalculator> implements Provider<CodAmountCalculator> {
    public CodAmountCalculator$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.sdk.business.CodAmountCalculator", "members/com.amazon.rabbit.android.payments.sdk.business.CodAmountCalculator", true, CodAmountCalculator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CodAmountCalculator get() {
        return new CodAmountCalculator();
    }
}
