package com.amazon.rabbit.pickup.routecodescanner;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class RouteCodeScannerBuilder$$InjectAdapter extends Binding<RouteCodeScannerBuilder> implements Provider<RouteCodeScannerBuilder> {
    public RouteCodeScannerBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.routecodescanner.RouteCodeScannerBuilder", "members/com.amazon.rabbit.pickup.routecodescanner.RouteCodeScannerBuilder", false, RouteCodeScannerBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteCodeScannerBuilder get() {
        return new RouteCodeScannerBuilder();
    }
}
