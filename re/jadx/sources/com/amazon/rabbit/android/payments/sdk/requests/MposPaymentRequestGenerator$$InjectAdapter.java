package com.amazon.rabbit.android.payments.sdk.requests;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class MposPaymentRequestGenerator$$InjectAdapter extends Binding<MposPaymentRequestGenerator> implements Provider<MposPaymentRequestGenerator> {
    public MposPaymentRequestGenerator$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.sdk.requests.MposPaymentRequestGenerator", "members/com.amazon.rabbit.android.payments.sdk.requests.MposPaymentRequestGenerator", true, MposPaymentRequestGenerator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MposPaymentRequestGenerator get() {
        return new MposPaymentRequestGenerator();
    }
}
