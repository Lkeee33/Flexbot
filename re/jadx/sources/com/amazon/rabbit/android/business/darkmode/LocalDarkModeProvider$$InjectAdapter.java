package com.amazon.rabbit.android.business.darkmode;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LocalDarkModeProvider$$InjectAdapter extends Binding<LocalDarkModeProvider> implements Provider<LocalDarkModeProvider> {
    public LocalDarkModeProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.darkmode.LocalDarkModeProvider", "members/com.amazon.rabbit.android.business.darkmode.LocalDarkModeProvider", true, LocalDarkModeProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalDarkModeProvider get() {
        return new LocalDarkModeProvider();
    }
}
