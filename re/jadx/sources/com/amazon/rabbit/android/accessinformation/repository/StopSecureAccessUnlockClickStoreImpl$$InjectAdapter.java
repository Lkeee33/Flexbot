package com.amazon.rabbit.android.accessinformation.repository;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class StopSecureAccessUnlockClickStoreImpl$$InjectAdapter extends Binding<StopSecureAccessUnlockClickStoreImpl> implements Provider<StopSecureAccessUnlockClickStoreImpl> {
    public StopSecureAccessUnlockClickStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.repository.StopSecureAccessUnlockClickStoreImpl", "members/com.amazon.rabbit.android.accessinformation.repository.StopSecureAccessUnlockClickStoreImpl", true, StopSecureAccessUnlockClickStoreImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopSecureAccessUnlockClickStoreImpl get() {
        return new StopSecureAccessUnlockClickStoreImpl();
    }
}
