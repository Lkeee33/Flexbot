package com.amazon.rabbit.android.onroad.data.avd;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DriverLicenseFactory$$InjectAdapter extends Binding<DriverLicenseFactory> implements Provider<DriverLicenseFactory> {
    public DriverLicenseFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.data.avd.DriverLicenseFactory", "members/com.amazon.rabbit.android.onroad.data.avd.DriverLicenseFactory", true, DriverLicenseFactory.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DriverLicenseFactory get() {
        return new DriverLicenseFactory();
    }
}
