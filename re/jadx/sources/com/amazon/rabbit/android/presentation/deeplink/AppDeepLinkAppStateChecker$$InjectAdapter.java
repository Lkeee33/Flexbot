package com.amazon.rabbit.android.presentation.deeplink;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class AppDeepLinkAppStateChecker$$InjectAdapter extends Binding<AppDeepLinkAppStateChecker> implements Provider<AppDeepLinkAppStateChecker> {
    public AppDeepLinkAppStateChecker$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.deeplink.AppDeepLinkAppStateChecker", "members/com.amazon.rabbit.android.presentation.deeplink.AppDeepLinkAppStateChecker", false, AppDeepLinkAppStateChecker.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AppDeepLinkAppStateChecker get() {
        return new AppDeepLinkAppStateChecker();
    }
}
