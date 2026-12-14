package com.amazon.rabbit.android.scanner;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class ScannerViewFactoryImpl$$InjectAdapter extends Binding<ScannerViewFactoryImpl> implements Provider<ScannerViewFactoryImpl> {
    public ScannerViewFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.scanner.ScannerViewFactoryImpl", "members/com.amazon.rabbit.android.scanner.ScannerViewFactoryImpl", true, ScannerViewFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ScannerViewFactoryImpl get() {
        return new ScannerViewFactoryImpl();
    }
}
