package com.amazon.rabbit.android.app.platform;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes27.dex */
public final class DevicePhoneNumberProviderModule$$ModuleAdapter extends ModuleAdapter<DevicePhoneNumberProviderModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.data.device.DevicePhoneNumberProvider"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public DevicePhoneNumberProviderModule$$ModuleAdapter() {
        super(DevicePhoneNumberProviderModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public DevicePhoneNumberProviderModule newModule() {
        return new DevicePhoneNumberProviderModule();
    }
}
