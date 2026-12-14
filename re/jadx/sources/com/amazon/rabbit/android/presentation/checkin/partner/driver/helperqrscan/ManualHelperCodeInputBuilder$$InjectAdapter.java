package com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ManualHelperCodeInputBuilder$$InjectAdapter extends Binding<ManualHelperCodeInputBuilder> implements Provider<ManualHelperCodeInputBuilder> {
    public ManualHelperCodeInputBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan.ManualHelperCodeInputBuilder", "members/com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan.ManualHelperCodeInputBuilder", false, ManualHelperCodeInputBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ManualHelperCodeInputBuilder get() {
        return new ManualHelperCodeInputBuilder();
    }
}
