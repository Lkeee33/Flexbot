package com.amazon.rabbit.android.accessinformation.distance;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class DistanceThresholdsProvider$$InjectAdapter extends Binding<DistanceThresholdsProvider> implements Provider<DistanceThresholdsProvider> {
    public DistanceThresholdsProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.distance.DistanceThresholdsProvider", "members/com.amazon.rabbit.android.accessinformation.distance.DistanceThresholdsProvider", false, DistanceThresholdsProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DistanceThresholdsProvider get() {
        return new DistanceThresholdsProvider();
    }
}
