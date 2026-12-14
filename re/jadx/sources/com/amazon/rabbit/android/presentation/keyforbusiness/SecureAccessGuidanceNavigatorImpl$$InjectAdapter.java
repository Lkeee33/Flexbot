package com.amazon.rabbit.android.presentation.keyforbusiness;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class SecureAccessGuidanceNavigatorImpl$$InjectAdapter extends Binding<SecureAccessGuidanceNavigatorImpl> implements Provider<SecureAccessGuidanceNavigatorImpl> {
    public SecureAccessGuidanceNavigatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.keyforbusiness.SecureAccessGuidanceNavigatorImpl", "members/com.amazon.rabbit.android.presentation.keyforbusiness.SecureAccessGuidanceNavigatorImpl", false, SecureAccessGuidanceNavigatorImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessGuidanceNavigatorImpl get() {
        return new SecureAccessGuidanceNavigatorImpl();
    }
}
