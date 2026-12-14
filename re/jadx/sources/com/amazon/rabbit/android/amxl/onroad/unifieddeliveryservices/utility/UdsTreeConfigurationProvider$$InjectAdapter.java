package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class UdsTreeConfigurationProvider$$InjectAdapter extends Binding<UdsTreeConfigurationProvider> implements Provider<UdsTreeConfigurationProvider> {
    public UdsTreeConfigurationProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.UdsTreeConfigurationProvider", "members/com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.UdsTreeConfigurationProvider", false, UdsTreeConfigurationProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UdsTreeConfigurationProvider get() {
        return new UdsTreeConfigurationProvider();
    }
}
