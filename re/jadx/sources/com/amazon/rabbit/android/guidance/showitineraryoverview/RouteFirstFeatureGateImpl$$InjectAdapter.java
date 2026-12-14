package com.amazon.rabbit.android.guidance.showitineraryoverview;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class RouteFirstFeatureGateImpl$$InjectAdapter extends Binding<RouteFirstFeatureGateImpl> implements Provider<RouteFirstFeatureGateImpl> {
    public RouteFirstFeatureGateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.guidance.showitineraryoverview.RouteFirstFeatureGateImpl", "members/com.amazon.rabbit.android.guidance.showitineraryoverview.RouteFirstFeatureGateImpl", false, RouteFirstFeatureGateImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteFirstFeatureGateImpl get() {
        return new RouteFirstFeatureGateImpl();
    }
}
