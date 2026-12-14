package com.amazon.rabbit.android.presentation.stops.delegate;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StopDetailFragmentProviderImpl$$InjectAdapter extends Binding<StopDetailFragmentProviderImpl> implements Provider<StopDetailFragmentProviderImpl> {
    public StopDetailFragmentProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.stops.delegate.StopDetailFragmentProviderImpl", "members/com.amazon.rabbit.android.presentation.stops.delegate.StopDetailFragmentProviderImpl", false, StopDetailFragmentProviderImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopDetailFragmentProviderImpl get() {
        return new StopDetailFragmentProviderImpl();
    }
}
