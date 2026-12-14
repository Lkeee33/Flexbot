package com.amazon.nebulasdk.core.services.devicesecrets.helpers;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class SecureAccessSyncErrorClassifier$$InjectAdapter extends Binding<SecureAccessSyncErrorClassifier> implements Provider<SecureAccessSyncErrorClassifier> {
    public SecureAccessSyncErrorClassifier$$InjectAdapter() {
        super("com.amazon.nebulasdk.core.services.devicesecrets.helpers.SecureAccessSyncErrorClassifier", "members/com.amazon.nebulasdk.core.services.devicesecrets.helpers.SecureAccessSyncErrorClassifier", false, SecureAccessSyncErrorClassifier.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessSyncErrorClassifier get() {
        return new SecureAccessSyncErrorClassifier();
    }
}
