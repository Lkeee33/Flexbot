package com.amazon.rabbit.android.presentation.smartpackage;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class SmartPackageIntentWrapperImpl$$InjectAdapter extends Binding<SmartPackageIntentWrapperImpl> implements Provider<SmartPackageIntentWrapperImpl> {
    public SmartPackageIntentWrapperImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.smartpackage.SmartPackageIntentWrapperImpl", "members/com.amazon.rabbit.android.presentation.smartpackage.SmartPackageIntentWrapperImpl", false, SmartPackageIntentWrapperImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SmartPackageIntentWrapperImpl get() {
        return new SmartPackageIntentWrapperImpl();
    }
}
