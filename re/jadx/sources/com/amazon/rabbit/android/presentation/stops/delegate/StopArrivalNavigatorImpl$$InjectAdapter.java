package com.amazon.rabbit.android.presentation.stops.delegate;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StopArrivalNavigatorImpl$$InjectAdapter extends Binding<StopArrivalNavigatorImpl> implements Provider<StopArrivalNavigatorImpl> {
    public StopArrivalNavigatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.stops.delegate.StopArrivalNavigatorImpl", "members/com.amazon.rabbit.android.presentation.stops.delegate.StopArrivalNavigatorImpl", false, StopArrivalNavigatorImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopArrivalNavigatorImpl get() {
        return new StopArrivalNavigatorImpl();
    }
}
