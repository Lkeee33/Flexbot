package com.amazon.rabbit.android.map.geopin;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class GeoPinHelper$$InjectAdapter extends Binding<GeoPinHelper> implements Provider<GeoPinHelper> {
    public GeoPinHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.map.geopin.GeoPinHelper", "members/com.amazon.rabbit.android.map.geopin.GeoPinHelper", false, GeoPinHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GeoPinHelper get() {
        return new GeoPinHelper();
    }
}
