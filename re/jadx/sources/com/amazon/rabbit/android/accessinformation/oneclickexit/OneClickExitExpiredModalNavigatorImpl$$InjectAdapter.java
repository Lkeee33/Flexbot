package com.amazon.rabbit.android.accessinformation.oneclickexit;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class OneClickExitExpiredModalNavigatorImpl$$InjectAdapter extends Binding<OneClickExitExpiredModalNavigatorImpl> implements Provider<OneClickExitExpiredModalNavigatorImpl> {
    public OneClickExitExpiredModalNavigatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.oneclickexit.OneClickExitExpiredModalNavigatorImpl", "members/com.amazon.rabbit.android.accessinformation.oneclickexit.OneClickExitExpiredModalNavigatorImpl", false, OneClickExitExpiredModalNavigatorImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public OneClickExitExpiredModalNavigatorImpl get() {
        return new OneClickExitExpiredModalNavigatorImpl();
    }
}
