package com.amazon.rabbit.android.data.gateway.translators;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransportRequestToTransportVectorTranslator$$InjectAdapter extends Binding<TransportRequestToTransportVectorTranslator> implements Provider<TransportRequestToTransportVectorTranslator> {
    public TransportRequestToTransportVectorTranslator$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.translators.TransportRequestToTransportVectorTranslator", "members/com.amazon.rabbit.android.data.gateway.translators.TransportRequestToTransportVectorTranslator", true, TransportRequestToTransportVectorTranslator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransportRequestToTransportVectorTranslator get() {
        return new TransportRequestToTransportVectorTranslator();
    }
}
