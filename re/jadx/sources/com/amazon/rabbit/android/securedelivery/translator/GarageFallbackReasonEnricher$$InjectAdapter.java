package com.amazon.rabbit.android.securedelivery.translator;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class GarageFallbackReasonEnricher$$InjectAdapter extends Binding<GarageFallbackReasonEnricher> implements Provider<GarageFallbackReasonEnricher> {
    public GarageFallbackReasonEnricher$$InjectAdapter() {
        super("com.amazon.rabbit.android.securedelivery.translator.GarageFallbackReasonEnricher", "members/com.amazon.rabbit.android.securedelivery.translator.GarageFallbackReasonEnricher", false, GarageFallbackReasonEnricher.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GarageFallbackReasonEnricher get() {
        return new GarageFallbackReasonEnricher();
    }
}
