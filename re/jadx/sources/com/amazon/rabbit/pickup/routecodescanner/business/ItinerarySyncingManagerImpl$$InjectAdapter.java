package com.amazon.rabbit.pickup.routecodescanner.business;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class ItinerarySyncingManagerImpl$$InjectAdapter extends Binding<ItinerarySyncingManagerImpl> implements Provider<ItinerarySyncingManagerImpl> {
    public ItinerarySyncingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.routecodescanner.business.ItinerarySyncingManagerImpl", "members/com.amazon.rabbit.pickup.routecodescanner.business.ItinerarySyncingManagerImpl", false, ItinerarySyncingManagerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ItinerarySyncingManagerImpl get() {
        return new ItinerarySyncingManagerImpl();
    }
}
