package com.amazon.nebulasdk.gateways.online;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class GatewayServiceSyncConfigImpl$$InjectAdapter extends Binding<GatewayServiceSyncConfigImpl> implements Provider<GatewayServiceSyncConfigImpl> {
    public GatewayServiceSyncConfigImpl$$InjectAdapter() {
        super("com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfigImpl", "members/com.amazon.nebulasdk.gateways.online.GatewayServiceSyncConfigImpl", false, GatewayServiceSyncConfigImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GatewayServiceSyncConfigImpl get() {
        return new GatewayServiceSyncConfigImpl();
    }
}
