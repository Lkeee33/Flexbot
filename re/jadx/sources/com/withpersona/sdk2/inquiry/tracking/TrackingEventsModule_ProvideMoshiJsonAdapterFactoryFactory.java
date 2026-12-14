package com.withpersona.sdk2.inquiry.tracking;

import com.squareup.moshi.JsonAdapter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory implements Factory<Set<JsonAdapter.Factory>> {
    public final TrackingEventsModule module;

    public TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory(TrackingEventsModule trackingEventsModule) {
        this.module = trackingEventsModule;
    }

    public static TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory create(TrackingEventsModule trackingEventsModule) {
        return new TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory(trackingEventsModule);
    }

    public static Set<JsonAdapter.Factory> provideMoshiJsonAdapterFactory(TrackingEventsModule trackingEventsModule) {
        return (Set) Preconditions.checkNotNullFromProvides(trackingEventsModule.provideMoshiJsonAdapterFactory());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return provideMoshiJsonAdapterFactory(this.module);
    }
}
