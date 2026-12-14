package com.amazon.rabbit.android.accessinformation.helper;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class CurrentTimeProvider$$InjectAdapter extends Binding<CurrentTimeProvider> implements Provider<CurrentTimeProvider> {
    public CurrentTimeProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.helper.CurrentTimeProvider", "members/com.amazon.rabbit.android.accessinformation.helper.CurrentTimeProvider", false, CurrentTimeProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CurrentTimeProvider get() {
        return new CurrentTimeProvider();
    }
}
