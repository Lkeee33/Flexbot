package com.amazon.nebulasdk.core.services.devicesecrets.helpers;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class SecureDeliverySyncErrorClassifier$$InjectAdapter extends Binding<SecureDeliverySyncErrorClassifier> implements Provider<SecureDeliverySyncErrorClassifier> {
    public SecureDeliverySyncErrorClassifier$$InjectAdapter() {
        super("com.amazon.nebulasdk.core.services.devicesecrets.helpers.SecureDeliverySyncErrorClassifier", "members/com.amazon.nebulasdk.core.services.devicesecrets.helpers.SecureDeliverySyncErrorClassifier", false, SecureDeliverySyncErrorClassifier.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureDeliverySyncErrorClassifier get() {
        return new SecureDeliverySyncErrorClassifier();
    }
}
