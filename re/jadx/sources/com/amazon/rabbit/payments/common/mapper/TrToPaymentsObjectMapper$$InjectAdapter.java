package com.amazon.rabbit.payments.common.mapper;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class TrToPaymentsObjectMapper$$InjectAdapter extends Binding<TrToPaymentsObjectMapper> implements Provider<TrToPaymentsObjectMapper> {
    public TrToPaymentsObjectMapper$$InjectAdapter() {
        super("com.amazon.rabbit.payments.common.mapper.TrToPaymentsObjectMapper", "members/com.amazon.rabbit.payments.common.mapper.TrToPaymentsObjectMapper", true, TrToPaymentsObjectMapper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TrToPaymentsObjectMapper get() {
        return new TrToPaymentsObjectMapper();
    }
}
