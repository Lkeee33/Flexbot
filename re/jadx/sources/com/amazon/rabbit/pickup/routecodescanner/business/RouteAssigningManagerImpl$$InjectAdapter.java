package com.amazon.rabbit.pickup.routecodescanner.business;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class RouteAssigningManagerImpl$$InjectAdapter extends Binding<RouteAssigningManagerImpl> implements Provider<RouteAssigningManagerImpl> {
    public RouteAssigningManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.routecodescanner.business.RouteAssigningManagerImpl", "members/com.amazon.rabbit.pickup.routecodescanner.business.RouteAssigningManagerImpl", false, RouteAssigningManagerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteAssigningManagerImpl get() {
        return new RouteAssigningManagerImpl();
    }
}
