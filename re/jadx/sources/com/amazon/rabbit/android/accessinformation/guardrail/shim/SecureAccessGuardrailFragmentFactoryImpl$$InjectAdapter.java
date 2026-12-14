package com.amazon.rabbit.android.accessinformation.guardrail.shim;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class SecureAccessGuardrailFragmentFactoryImpl$$InjectAdapter extends Binding<SecureAccessGuardrailFragmentFactoryImpl> implements Provider<SecureAccessGuardrailFragmentFactoryImpl> {
    public SecureAccessGuardrailFragmentFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.guardrail.shim.SecureAccessGuardrailFragmentFactoryImpl", "members/com.amazon.rabbit.android.accessinformation.guardrail.shim.SecureAccessGuardrailFragmentFactoryImpl", false, SecureAccessGuardrailFragmentFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessGuardrailFragmentFactoryImpl get() {
        return new SecureAccessGuardrailFragmentFactoryImpl();
    }
}
