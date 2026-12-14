package com.amazon.rabbit.android.presentation.account.displayThemeSetting;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class DisplayThemeBuilder$$InjectAdapter extends Binding<DisplayThemeBuilder> implements Provider<DisplayThemeBuilder> {
    public DisplayThemeBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.account.displayThemeSetting.DisplayThemeBuilder", "members/com.amazon.rabbit.android.presentation.account.displayThemeSetting.DisplayThemeBuilder", false, DisplayThemeBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DisplayThemeBuilder get() {
        return new DisplayThemeBuilder();
    }
}
