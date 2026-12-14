package com.amazon.rabbit.android.util;

import javax.inject.Inject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class JpegBitmapEncoderDecoderFactory {
    private final Provider<BitmapUtils> bitmapUtilsProvider;

    @Inject
    public JpegBitmapEncoderDecoderFactory(Provider<BitmapUtils> provider) {
        this.bitmapUtilsProvider = provider;
    }

    public JpegBitmapEncoderDecoder create(int i2) {
        return new JpegBitmapEncoderDecoder(this.bitmapUtilsProvider.get(), i2);
    }
}
