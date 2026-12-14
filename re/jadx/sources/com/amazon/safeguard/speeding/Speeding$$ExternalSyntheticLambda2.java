package com.amazon.safeguard.speeding;

import com.amazon.bivis.middleware.crypto.impl.CryptoServiceImpl;
import com.amazon.geo.routingv2.util.AmazonRoutingModule;
import com.amazon.geostudio.sdk.media.MediaUploadCoordinator;
import com.amazon.lastmile.geospatial.poi.models.PoiEvent;
import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.lastmile.navigation.NavigationState;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart.AutoAssignRouteReadyWithoutCartInteractor;
import com.withpersona.sdk2.inquiry.webrtc.optional.module.loading.WebRtcManagerBridgeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.JsonElementSerializer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class Speeding$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Speeding$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z_init_$lambda$0;
        switch (this.$r8$classId) {
            case 0:
                return Speeding._childSerializers$_anonymous_$1();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return CryptoServiceImpl.OAEP_PARAMETER_SPEC_V1_delegate$lambda$0();
            case 3:
                return AmazonRoutingModule.feedbackAddressStore_delegate$lambda$0();
            case 4:
                return MediaUploadCoordinator.shared_delegate$lambda$0();
            case 5:
                return PoiEvent._childSerializers$_anonymous_();
            case 6:
                return ItineraryUpdate._childSerializers$_anonymous_$1();
            case 7:
                return NavigationState.Break._init_$_anonymous_();
            case 8:
                return String0_commonMainKt.dvic_post_trip_next_button_delegate$lambda$0();
            case 9:
                z_init_$lambda$0 = HTTPURLConnectionSigner._init_$lambda$0();
                break;
            case 10:
                return AutoAssignRouteReadyWithoutCartInteractor.extractStagingLocationFromStops$lambda$0();
            case 11:
                z_init_$lambda$0 = WebRtcManagerBridgeKt.webRtcWrapperExists_delegate$lambda$0();
                break;
            default:
                return JsonElementSerializer.descriptor$lambda$5$lambda$3();
        }
        return Boolean.valueOf(z_init_$lambda$0);
    }
}
