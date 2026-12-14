package com.amazon.rabbit.android.accessinformation.accessdialog;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class AccessInformationFragmentFactoryImpl$$InjectAdapter extends Binding<AccessInformationFragmentFactoryImpl> implements Provider<AccessInformationFragmentFactoryImpl> {
    public AccessInformationFragmentFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.AccessInformationFragmentFactoryImpl", "members/com.amazon.rabbit.android.accessinformation.accessdialog.AccessInformationFragmentFactoryImpl", false, AccessInformationFragmentFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AccessInformationFragmentFactoryImpl get() {
        return new AccessInformationFragmentFactoryImpl();
    }
}
