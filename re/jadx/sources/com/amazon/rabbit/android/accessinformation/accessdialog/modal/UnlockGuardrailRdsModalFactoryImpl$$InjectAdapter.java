package com.amazon.rabbit.android.accessinformation.accessdialog.modal;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class UnlockGuardrailRdsModalFactoryImpl$$InjectAdapter extends Binding<UnlockGuardrailRdsModalFactoryImpl> implements Provider<UnlockGuardrailRdsModalFactoryImpl> {
    public UnlockGuardrailRdsModalFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.modal.UnlockGuardrailRdsModalFactoryImpl", "members/com.amazon.rabbit.android.accessinformation.accessdialog.modal.UnlockGuardrailRdsModalFactoryImpl", false, UnlockGuardrailRdsModalFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UnlockGuardrailRdsModalFactoryImpl get() {
        return new UnlockGuardrailRdsModalFactoryImpl();
    }
}
