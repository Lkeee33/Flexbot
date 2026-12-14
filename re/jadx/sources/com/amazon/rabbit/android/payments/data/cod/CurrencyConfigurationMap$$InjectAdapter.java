package com.amazon.rabbit.android.payments.data.cod;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class CurrencyConfigurationMap$$InjectAdapter extends Binding<CurrencyConfigurationMap> implements Provider<CurrencyConfigurationMap> {
    public CurrencyConfigurationMap$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.data.cod.CurrencyConfigurationMap", "members/com.amazon.rabbit.android.payments.data.cod.CurrencyConfigurationMap", true, CurrencyConfigurationMap.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CurrencyConfigurationMap get() {
        return new CurrencyConfigurationMap();
    }
}
