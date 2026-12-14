package com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc;

import android.app.Application;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class NfcAvailabilityCheckerImpl$$InjectAdapter extends Binding<NfcAvailabilityCheckerImpl> implements Provider<NfcAvailabilityCheckerImpl> {
    private Binding<Application> application;

    public NfcAvailabilityCheckerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAvailabilityCheckerImpl", "members/com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAvailabilityCheckerImpl", false, NfcAvailabilityCheckerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.application = linker.requestBinding("android.app.Application", NfcAvailabilityCheckerImpl.class, NfcAvailabilityCheckerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NfcAvailabilityCheckerImpl get() {
        return new NfcAvailabilityCheckerImpl(this.application.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.application);
    }
}
