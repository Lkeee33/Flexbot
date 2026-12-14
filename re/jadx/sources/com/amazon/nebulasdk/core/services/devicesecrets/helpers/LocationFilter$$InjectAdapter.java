package com.amazon.nebulasdk.core.services.devicesecrets.helpers;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class LocationFilter$$InjectAdapter extends Binding<LocationFilter> implements Provider<LocationFilter> {
    public LocationFilter$$InjectAdapter() {
        super("com.amazon.nebulasdk.core.services.devicesecrets.helpers.LocationFilter", "members/com.amazon.nebulasdk.core.services.devicesecrets.helpers.LocationFilter", false, LocationFilter.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocationFilter get() {
        return new LocationFilter();
    }
}
