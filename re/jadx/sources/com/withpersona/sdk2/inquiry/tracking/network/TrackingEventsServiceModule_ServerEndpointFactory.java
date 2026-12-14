package com.withpersona.sdk2.inquiry.tracking.network;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TrackingEventsServiceModule_ServerEndpointFactory implements Factory<String> {
    public final TrackingEventsServiceModule module;

    public TrackingEventsServiceModule_ServerEndpointFactory(TrackingEventsServiceModule trackingEventsServiceModule) {
        this.module = trackingEventsServiceModule;
    }

    public static TrackingEventsServiceModule_ServerEndpointFactory create(TrackingEventsServiceModule trackingEventsServiceModule) {
        return new TrackingEventsServiceModule_ServerEndpointFactory(trackingEventsServiceModule);
    }

    public static String serverEndpoint(TrackingEventsServiceModule trackingEventsServiceModule) {
        return (String) Preconditions.checkNotNullFromProvides(trackingEventsServiceModule.serverEndpoint());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return serverEndpoint(this.module);
    }
}
