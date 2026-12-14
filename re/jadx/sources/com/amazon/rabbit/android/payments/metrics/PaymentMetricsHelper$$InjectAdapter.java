package com.amazon.rabbit.android.payments.metrics;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PaymentMetricsHelper$$InjectAdapter extends Binding<PaymentMetricsHelper> implements Provider<PaymentMetricsHelper> {
    public PaymentMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.metrics.PaymentMetricsHelper", "members/com.amazon.rabbit.android.payments.metrics.PaymentMetricsHelper", true, PaymentMetricsHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PaymentMetricsHelper get() {
        return new PaymentMetricsHelper();
    }
}
