package com.amazon.rabbit.android.scanner.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class CodabarBarcodeNormalizer$$InjectAdapter extends Binding<CodabarBarcodeNormalizer> implements Provider<CodabarBarcodeNormalizer> {
    public CodabarBarcodeNormalizer$$InjectAdapter() {
        super("com.amazon.rabbit.android.scanner.util.CodabarBarcodeNormalizer", "members/com.amazon.rabbit.android.scanner.util.CodabarBarcodeNormalizer", false, CodabarBarcodeNormalizer.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CodabarBarcodeNormalizer get() {
        return new CodabarBarcodeNormalizer();
    }
}
