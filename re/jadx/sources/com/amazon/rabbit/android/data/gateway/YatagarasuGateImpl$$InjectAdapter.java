package com.amazon.rabbit.android.data.gateway;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class YatagarasuGateImpl$$InjectAdapter extends Binding<YatagarasuGateImpl> implements Provider<YatagarasuGateImpl> {
    public YatagarasuGateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.YatagarasuGateImpl", "members/com.amazon.rabbit.android.data.gateway.YatagarasuGateImpl", true, YatagarasuGateImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public YatagarasuGateImpl get() {
        return new YatagarasuGateImpl();
    }
}
