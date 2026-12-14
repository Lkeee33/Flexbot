package com.amazon.rabbit.android.payments.crypto;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class BCryptHashValidator$$InjectAdapter extends Binding<BCryptHashValidator> implements Provider<BCryptHashValidator> {
    public BCryptHashValidator$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.crypto.BCryptHashValidator", "members/com.amazon.rabbit.android.payments.crypto.BCryptHashValidator", true, BCryptHashValidator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BCryptHashValidator get() {
        return new BCryptHashValidator();
    }
}
