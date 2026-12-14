package com.amazon.rabbit.android.onroad.core.deliverease;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DeliverEaseCacheStore$$InjectAdapter extends Binding<DeliverEaseCacheStore> implements Provider<DeliverEaseCacheStore> {
    public DeliverEaseCacheStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.deliverease.DeliverEaseCacheStore", "members/com.amazon.rabbit.android.onroad.core.deliverease.DeliverEaseCacheStore", true, DeliverEaseCacheStore.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliverEaseCacheStore get() {
        return new DeliverEaseCacheStore();
    }
}
