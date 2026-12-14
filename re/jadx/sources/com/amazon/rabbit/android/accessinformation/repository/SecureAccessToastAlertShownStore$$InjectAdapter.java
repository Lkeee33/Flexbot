package com.amazon.rabbit.android.accessinformation.repository;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class SecureAccessToastAlertShownStore$$InjectAdapter extends Binding<SecureAccessToastAlertShownStore> implements Provider<SecureAccessToastAlertShownStore> {
    public SecureAccessToastAlertShownStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.repository.SecureAccessToastAlertShownStore", "members/com.amazon.rabbit.android.accessinformation.repository.SecureAccessToastAlertShownStore", true, SecureAccessToastAlertShownStore.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessToastAlertShownStore get() {
        return new SecureAccessToastAlertShownStore();
    }
}
