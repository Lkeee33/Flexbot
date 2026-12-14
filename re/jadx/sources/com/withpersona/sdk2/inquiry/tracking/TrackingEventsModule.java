package com.withpersona.sdk2.inquiry.tracking;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.adapters.PolymorphicJsonAdapterFactory;
import com.withpersona.sdk2.inquiry.tracking.model.TrackingEvent;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.collections.SetsKt__SetsJVMKt;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class TrackingEventsModule {
    public final String trackingEventServerEndpoint;

    public TrackingEventsModule(String str) {
        this.trackingEventServerEndpoint = str;
    }

    @Provides
    @ElementsIntoSet
    public final Set<JsonAdapter.Factory> provideMoshiJsonAdapterFactory() {
        TrackingEvent.Companion.getClass();
        PolymorphicJsonAdapterFactory polymorphicJsonAdapterFactoryOf = PolymorphicJsonAdapterFactory.of(TrackingEvent.class, "type");
        TrackingEvent.Unknown unknown = TrackingEvent.Unknown.INSTANCE;
        polymorphicJsonAdapterFactoryOf.getClass();
        return SetsKt__SetsJVMKt.setOf(polymorphicJsonAdapterFactoryOf.withFallbackJsonAdapter(new PolymorphicJsonAdapterFactory.AnonymousClass1(unknown)).withSubtype(TrackingEvent.PageViewTrackingEvent.class, "inquiry.page.view").withSubtype(TrackingEvent.InquiryForegroundEvent.class, "inquiry.ui.foreground").withSubtype(TrackingEvent.InquiryBackgroundEvent.class, "inquiry.ui.background").withSubtype(TrackingEvent.InquiryVideoStartEvent.class, "inquiry.video.start").withSubtype(TrackingEvent.InquiryVideoStopRequestEvent.class, "inquiry.video.stop_request").withSubtype(TrackingEvent.InquiryVideoStopEvent.class, "inquiry.video.stop").withSubtype(TrackingEvent.InquiryVideoIceCompleteEvent.class, "inquiry.video.ice_complete").withSubtype(TrackingEvent.InquiryVideoErrorEvent.class, "inquiry.video.error").withSubtype(TrackingEvent.InquiryPermissionEvent.class, "inquiry.permissions").withSubtype(TrackingEvent.InquirySelfieClickEvent.class, "inquiry.selfie_capture.button").withSubtype(TrackingEvent.InquirySelfieCaptureStateEvent.class, "inquiry.selfie_capture.state").withSubtype(TrackingEvent.InquirySelfiePoseEvent.class, "inquiry.selfie.pose.capture").withSubtype(TrackingEvent.InquirySelfiePoseDetectEvent.class, "inquiry.selfie.pose.detect").withSubtype(TrackingEvent.InquiryGovernmentIdButtonEvent.class, "inquiry.gov_id_capture.button").withSubtype(TrackingEvent.InquiryGovernmentIdStateEvent.class, "inquiry.gov_id_capture.state").withSubtype(TrackingEvent.InquiryStartEvent.class, "inquiry.start").withSubtype(TrackingEvent.InquiryEndEvent.class, "inquiry.end").withSubtype(TrackingEvent.InquiryIntegrationEvent.class, "inquiry.integration").withSubtype(TrackingEvent.InquiryPhishingSignalEvent.class, "inquiry.phishing_signal").withSubtype(TrackingEvent.InquiryUiStepButtonEvent.class, "inquiry.ui_step.button").withSubtype(TrackingEvent.InquiryCameraInfoEvent.class, "inquiry.camera.info").withSubtype(TrackingEvent.InquiryDebugLogEvent.class, "inquiry.debug_log").withSubtype(TrackingEvent.InquiryNfcScanEvent.class, "inquiry.nfc.scan").withSubtype(TrackingEvent.InquiryNfcErrorEvent.class, "inquiry.nfc.error").withSubtype(TrackingEvent.InquiryNetworkRequestEvent.class, "inquiry.network.request").withSubtype(TrackingEvent.InquiryNetworkResponseEvent.class, "inquiry.network.response"));
    }

    @Provides
    @Singleton
    public final TrackingEventsLogger trackingEventsLogger(RealTrackingEventsLogger.Factory factory) {
        factory.getClass();
        return factory.create(this.trackingEventServerEndpoint);
    }
}
