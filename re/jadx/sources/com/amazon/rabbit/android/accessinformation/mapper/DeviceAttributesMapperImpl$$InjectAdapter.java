package com.amazon.rabbit.android.accessinformation.mapper;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class DeviceAttributesMapperImpl$$InjectAdapter extends Binding<DeviceAttributesMapperImpl> implements Provider<DeviceAttributesMapperImpl> {
    public DeviceAttributesMapperImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.mapper.DeviceAttributesMapperImpl", "members/com.amazon.rabbit.android.accessinformation.mapper.DeviceAttributesMapperImpl", true, DeviceAttributesMapperImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeviceAttributesMapperImpl get() {
        return new DeviceAttributesMapperImpl();
    }
}
