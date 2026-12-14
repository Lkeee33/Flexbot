package com.amazon.rabbit.android.location;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LocationProviderEventStreamListenerImpl$$InjectAdapter extends Binding<LocationProviderEventStreamListenerImpl> implements Provider<LocationProviderEventStreamListenerImpl> {
    public LocationProviderEventStreamListenerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.location.LocationProviderEventStreamListenerImpl", "members/com.amazon.rabbit.android.location.LocationProviderEventStreamListenerImpl", true, LocationProviderEventStreamListenerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocationProviderEventStreamListenerImpl get() {
        return new LocationProviderEventStreamListenerImpl();
    }
}
