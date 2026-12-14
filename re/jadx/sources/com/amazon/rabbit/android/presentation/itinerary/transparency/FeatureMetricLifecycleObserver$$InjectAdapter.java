package com.amazon.rabbit.android.presentation.itinerary.transparency;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class FeatureMetricLifecycleObserver$$InjectAdapter extends Binding<FeatureMetricLifecycleObserver> implements Provider<FeatureMetricLifecycleObserver> {
    public FeatureMetricLifecycleObserver$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.itinerary.transparency.FeatureMetricLifecycleObserver", "members/com.amazon.rabbit.android.presentation.itinerary.transparency.FeatureMetricLifecycleObserver", true, FeatureMetricLifecycleObserver.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public FeatureMetricLifecycleObserver get() {
        return new FeatureMetricLifecycleObserver();
    }
}
