package com.amazon.rabbit.smartpackage.bric;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class SmartPackageFragmentFactoryImpl$$InjectAdapter extends Binding<SmartPackageFragmentFactoryImpl> implements Provider<SmartPackageFragmentFactoryImpl> {
    public SmartPackageFragmentFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.smartpackage.bric.SmartPackageFragmentFactoryImpl", "members/com.amazon.rabbit.smartpackage.bric.SmartPackageFragmentFactoryImpl", false, SmartPackageFragmentFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SmartPackageFragmentFactoryImpl get() {
        return new SmartPackageFragmentFactoryImpl();
    }
}
