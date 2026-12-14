package com.amazon.rabbit.android.payments.utils;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class DeviceDataProvider$$InjectAdapter extends Binding<DeviceDataProvider> implements Provider<DeviceDataProvider> {
    private Binding<Context> context;

    public DeviceDataProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.utils.DeviceDataProvider", "members/com.amazon.rabbit.android.payments.utils.DeviceDataProvider", true, DeviceDataProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DeviceDataProvider.class, DeviceDataProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeviceDataProvider get() {
        return new DeviceDataProvider(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
