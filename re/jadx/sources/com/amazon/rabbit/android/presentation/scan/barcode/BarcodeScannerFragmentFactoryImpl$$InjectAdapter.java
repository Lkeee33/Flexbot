package com.amazon.rabbit.android.presentation.scan.barcode;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class BarcodeScannerFragmentFactoryImpl$$InjectAdapter extends Binding<BarcodeScannerFragmentFactoryImpl> implements Provider<BarcodeScannerFragmentFactoryImpl> {
    public BarcodeScannerFragmentFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.scan.barcode.BarcodeScannerFragmentFactoryImpl", "members/com.amazon.rabbit.android.presentation.scan.barcode.BarcodeScannerFragmentFactoryImpl", true, BarcodeScannerFragmentFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BarcodeScannerFragmentFactoryImpl get() {
        return new BarcodeScannerFragmentFactoryImpl();
    }
}
