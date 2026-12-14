package com.amazon.rabbit.android.business.disposition;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class CancelExchangeOptionValidator$$InjectAdapter extends Binding<CancelExchangeOptionValidator> implements Provider<CancelExchangeOptionValidator> {
    public CancelExchangeOptionValidator$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.disposition.CancelExchangeOptionValidator", "members/com.amazon.rabbit.android.business.disposition.CancelExchangeOptionValidator", true, CancelExchangeOptionValidator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CancelExchangeOptionValidator get() {
        return new CancelExchangeOptionValidator();
    }
}
