package com.amazon.rabbit.android.data.gateway.ris;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RequestTransformer$$InjectAdapter extends Binding<RequestTransformer> implements Provider<RequestTransformer> {
    public RequestTransformer$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.ris.RequestTransformer", "members/com.amazon.rabbit.android.data.gateway.ris.RequestTransformer", false, RequestTransformer.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RequestTransformer get() {
        return new RequestTransformer();
    }
}
