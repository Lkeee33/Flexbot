package com.amazon.rabbit.android.presentation.itinerary.paynow;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PayNowPaymentChecker$$InjectAdapter extends Binding<PayNowPaymentChecker> implements Provider<PayNowPaymentChecker> {
    public PayNowPaymentChecker$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.itinerary.paynow.PayNowPaymentChecker", "members/com.amazon.rabbit.android.presentation.itinerary.paynow.PayNowPaymentChecker", true, PayNowPaymentChecker.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PayNowPaymentChecker get() {
        return new PayNowPaymentChecker();
    }
}
