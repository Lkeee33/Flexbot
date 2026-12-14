package com.amazon.flex.scheduling.offers.offerdetails.data.datasource;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class DeliveryAreaMapLocalDataSourceImpl$$InjectAdapter extends Binding<DeliveryAreaMapLocalDataSourceImpl> implements Provider<DeliveryAreaMapLocalDataSourceImpl> {
    public DeliveryAreaMapLocalDataSourceImpl$$InjectAdapter() {
        super("com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl", "members/com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl", true, DeliveryAreaMapLocalDataSourceImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliveryAreaMapLocalDataSourceImpl get() {
        return new DeliveryAreaMapLocalDataSourceImpl();
    }
}
