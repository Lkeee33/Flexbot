package com.amazon.rabbit.android.keyforbusiness.lockbox.common.helper;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CurrentTimeProvider$$InjectAdapter extends Binding<CurrentTimeProvider> implements Provider<CurrentTimeProvider> {
    public CurrentTimeProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.keyforbusiness.lockbox.common.helper.CurrentTimeProvider", "members/com.amazon.rabbit.android.keyforbusiness.lockbox.common.helper.CurrentTimeProvider", false, CurrentTimeProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CurrentTimeProvider get() {
        return new CurrentTimeProvider();
    }
}
