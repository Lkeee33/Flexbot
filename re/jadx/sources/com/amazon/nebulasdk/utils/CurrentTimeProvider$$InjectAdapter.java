package com.amazon.nebulasdk.utils;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class CurrentTimeProvider$$InjectAdapter extends Binding<CurrentTimeProvider> implements Provider<CurrentTimeProvider> {
    public CurrentTimeProvider$$InjectAdapter() {
        super("com.amazon.nebulasdk.utils.CurrentTimeProvider", "members/com.amazon.nebulasdk.utils.CurrentTimeProvider", false, CurrentTimeProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CurrentTimeProvider get() {
        return new CurrentTimeProvider();
    }
}
