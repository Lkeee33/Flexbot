package com.amazon.rabbit.smartpackage.qr;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class DeliveryHintsKeyProvider$$InjectAdapter extends Binding<DeliveryHintsKeyProvider> implements Provider<DeliveryHintsKeyProvider> {
    public DeliveryHintsKeyProvider$$InjectAdapter() {
        super("com.amazon.rabbit.smartpackage.qr.DeliveryHintsKeyProvider", "members/com.amazon.rabbit.smartpackage.qr.DeliveryHintsKeyProvider", false, DeliveryHintsKeyProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliveryHintsKeyProvider get() {
        return new DeliveryHintsKeyProvider();
    }
}
