package com.amazon.rabbit.android.business.disposition;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class UnPickupableOptionValidator$$InjectAdapter extends Binding<UnPickupableOptionValidator> implements Provider<UnPickupableOptionValidator> {
    public UnPickupableOptionValidator$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.disposition.UnPickupableOptionValidator", "members/com.amazon.rabbit.android.business.disposition.UnPickupableOptionValidator", true, UnPickupableOptionValidator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UnPickupableOptionValidator get() {
        return new UnPickupableOptionValidator();
    }
}
