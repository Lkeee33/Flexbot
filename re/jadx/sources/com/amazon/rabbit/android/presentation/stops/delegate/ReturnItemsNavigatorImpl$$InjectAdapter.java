package com.amazon.rabbit.android.presentation.stops.delegate;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ReturnItemsNavigatorImpl$$InjectAdapter extends Binding<ReturnItemsNavigatorImpl> implements Provider<ReturnItemsNavigatorImpl> {
    public ReturnItemsNavigatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.stops.delegate.ReturnItemsNavigatorImpl", "members/com.amazon.rabbit.android.presentation.stops.delegate.ReturnItemsNavigatorImpl", false, ReturnItemsNavigatorImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReturnItemsNavigatorImpl get() {
        return new ReturnItemsNavigatorImpl();
    }
}
