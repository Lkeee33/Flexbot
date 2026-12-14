package com.amazon.rabbit.android.presentation.maps.controllers;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StopAddressToAndroidAddressTranslator$$InjectAdapter extends Binding<StopAddressToAndroidAddressTranslator> implements Provider<StopAddressToAndroidAddressTranslator> {
    public StopAddressToAndroidAddressTranslator$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.maps.controllers.StopAddressToAndroidAddressTranslator", "members/com.amazon.rabbit.android.presentation.maps.controllers.StopAddressToAndroidAddressTranslator", false, StopAddressToAndroidAddressTranslator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopAddressToAndroidAddressTranslator get() {
        return new StopAddressToAndroidAddressTranslator();
    }
}
