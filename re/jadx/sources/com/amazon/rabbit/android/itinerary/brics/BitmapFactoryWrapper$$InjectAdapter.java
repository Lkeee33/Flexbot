package com.amazon.rabbit.android.itinerary.brics;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BitmapFactoryWrapper$$InjectAdapter extends Binding<BitmapFactoryWrapper> implements Provider<BitmapFactoryWrapper> {
    public BitmapFactoryWrapper$$InjectAdapter() {
        super("com.amazon.rabbit.android.itinerary.brics.BitmapFactoryWrapper", "members/com.amazon.rabbit.android.itinerary.brics.BitmapFactoryWrapper", false, BitmapFactoryWrapper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BitmapFactoryWrapper get() {
        return new BitmapFactoryWrapper();
    }
}
