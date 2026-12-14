package com.amazon.rabbit.android.accessinformation.toastalert;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class SecureAccessToastAlertFragmentFactoryImpl$$InjectAdapter extends Binding<SecureAccessToastAlertFragmentFactoryImpl> implements Provider<SecureAccessToastAlertFragmentFactoryImpl> {
    public SecureAccessToastAlertFragmentFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.toastalert.SecureAccessToastAlertFragmentFactoryImpl", "members/com.amazon.rabbit.android.accessinformation.toastalert.SecureAccessToastAlertFragmentFactoryImpl", false, SecureAccessToastAlertFragmentFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessToastAlertFragmentFactoryImpl get() {
        return new SecureAccessToastAlertFragmentFactoryImpl();
    }
}
