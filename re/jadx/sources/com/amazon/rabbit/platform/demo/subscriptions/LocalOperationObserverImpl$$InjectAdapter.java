package com.amazon.rabbit.platform.demo.subscriptions;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class LocalOperationObserverImpl$$InjectAdapter extends Binding<LocalOperationObserverImpl> implements Provider<LocalOperationObserverImpl> {
    public LocalOperationObserverImpl$$InjectAdapter() {
        super("com.amazon.rabbit.platform.demo.subscriptions.LocalOperationObserverImpl", "members/com.amazon.rabbit.platform.demo.subscriptions.LocalOperationObserverImpl", true, LocalOperationObserverImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocalOperationObserverImpl get() {
        return new LocalOperationObserverImpl();
    }
}
