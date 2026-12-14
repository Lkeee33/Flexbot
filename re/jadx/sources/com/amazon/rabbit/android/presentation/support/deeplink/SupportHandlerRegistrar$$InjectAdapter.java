package com.amazon.rabbit.android.presentation.support.deeplink;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class SupportHandlerRegistrar$$InjectAdapter extends Binding<SupportHandlerRegistrar> implements Provider<SupportHandlerRegistrar> {
    public SupportHandlerRegistrar$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.support.deeplink.SupportHandlerRegistrar", "members/com.amazon.rabbit.android.presentation.support.deeplink.SupportHandlerRegistrar", false, SupportHandlerRegistrar.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SupportHandlerRegistrar get() {
        return new SupportHandlerRegistrar();
    }
}
