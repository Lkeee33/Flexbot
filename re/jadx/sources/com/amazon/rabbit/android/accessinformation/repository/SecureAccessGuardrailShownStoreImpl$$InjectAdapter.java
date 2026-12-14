package com.amazon.rabbit.android.accessinformation.repository;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class SecureAccessGuardrailShownStoreImpl$$InjectAdapter extends Binding<SecureAccessGuardrailShownStoreImpl> implements Provider<SecureAccessGuardrailShownStoreImpl> {
    public SecureAccessGuardrailShownStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.repository.SecureAccessGuardrailShownStoreImpl", "members/com.amazon.rabbit.android.accessinformation.repository.SecureAccessGuardrailShownStoreImpl", true, SecureAccessGuardrailShownStoreImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessGuardrailShownStoreImpl get() {
        return new SecureAccessGuardrailShownStoreImpl();
    }
}
