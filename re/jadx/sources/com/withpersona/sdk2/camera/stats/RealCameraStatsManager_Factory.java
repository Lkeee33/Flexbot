package com.withpersona.sdk2.camera.stats;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class RealCameraStatsManager_Factory implements Factory<RealCameraStatsManager> {
    private final Provider<Context> contextProvider;

    private RealCameraStatsManager_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static RealCameraStatsManager_Factory create(Provider<Context> provider) {
        return new RealCameraStatsManager_Factory(provider);
    }

    public static RealCameraStatsManager newInstance(Context context) {
        return new RealCameraStatsManager(context);
    }

    @Override // javax.inject.Provider
    public RealCameraStatsManager get() {
        return newInstance(this.contextProvider.get());
    }
}
