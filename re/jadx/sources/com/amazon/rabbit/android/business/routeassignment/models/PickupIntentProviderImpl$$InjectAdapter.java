package com.amazon.rabbit.android.business.routeassignment.models;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class PickupIntentProviderImpl$$InjectAdapter extends Binding<PickupIntentProviderImpl> implements Provider<PickupIntentProviderImpl> {
    public PickupIntentProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.routeassignment.models.PickupIntentProviderImpl", "members/com.amazon.rabbit.android.business.routeassignment.models.PickupIntentProviderImpl", false, PickupIntentProviderImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PickupIntentProviderImpl get() {
        return new PickupIntentProviderImpl();
    }
}
