package com.amazon.rabbit.android.accessinformation.ftux;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class SecureAccessFtuxModalFactory$$InjectAdapter extends Binding<SecureAccessFtuxModalFactory> implements Provider<SecureAccessFtuxModalFactory> {
    public SecureAccessFtuxModalFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalFactory", "members/com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalFactory", false, SecureAccessFtuxModalFactory.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessFtuxModalFactory get() {
        return new SecureAccessFtuxModalFactory();
    }
}
