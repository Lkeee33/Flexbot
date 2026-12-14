package com.amazon.rabbit.android.guidance;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class GuidanceFeatureGateImpl$$InjectAdapter extends Binding<GuidanceFeatureGateImpl> implements Provider<GuidanceFeatureGateImpl> {
    public GuidanceFeatureGateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.guidance.GuidanceFeatureGateImpl", "members/com.amazon.rabbit.android.guidance.GuidanceFeatureGateImpl", false, GuidanceFeatureGateImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GuidanceFeatureGateImpl get() {
        return new GuidanceFeatureGateImpl();
    }
}
