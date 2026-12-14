package com.amazon.rabbit.android.util;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class JpegBitmapEncoderDecoderFactory$$InjectAdapter extends Binding<JpegBitmapEncoderDecoderFactory> implements Provider<JpegBitmapEncoderDecoderFactory> {
    private Binding<Provider<BitmapUtils>> bitmapUtilsProvider;

    public JpegBitmapEncoderDecoderFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.JpegBitmapEncoderDecoderFactory", "members/com.amazon.rabbit.android.util.JpegBitmapEncoderDecoderFactory", false, JpegBitmapEncoderDecoderFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.bitmapUtilsProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.util.BitmapUtils>", JpegBitmapEncoderDecoderFactory.class, JpegBitmapEncoderDecoderFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public JpegBitmapEncoderDecoderFactory get() {
        return new JpegBitmapEncoderDecoderFactory(this.bitmapUtilsProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.bitmapUtilsProvider);
    }
}
