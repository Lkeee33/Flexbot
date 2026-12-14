package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class DevicesAvailabilityStatusCache$$InjectAdapter extends Binding<DevicesAvailabilityStatusCache> implements Provider<DevicesAvailabilityStatusCache> {
    public DevicesAvailabilityStatusCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.awareness.DevicesAvailabilityStatusCache", "members/com.amazon.rabbit.android.accessinformation.accessdialog.awareness.DevicesAvailabilityStatusCache", true, DevicesAvailabilityStatusCache.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DevicesAvailabilityStatusCache get() {
        return new DevicesAvailabilityStatusCache();
    }
}
