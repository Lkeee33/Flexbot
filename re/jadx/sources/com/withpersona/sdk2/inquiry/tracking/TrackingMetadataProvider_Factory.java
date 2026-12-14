package com.withpersona.sdk2.inquiry.tracking;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class TrackingMetadataProvider_Factory implements Factory<TrackingMetadataProvider> {
    private final Provider<Context> contextProvider;

    private TrackingMetadataProvider_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static TrackingMetadataProvider_Factory create(Provider<Context> provider) {
        return new TrackingMetadataProvider_Factory(provider);
    }

    public static TrackingMetadataProvider newInstance(Context context) {
        return new TrackingMetadataProvider(context);
    }

    @Override // javax.inject.Provider
    public TrackingMetadataProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
