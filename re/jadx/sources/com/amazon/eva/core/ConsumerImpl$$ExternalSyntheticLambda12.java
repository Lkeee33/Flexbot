package com.amazon.eva.core;

import coil3.network.CacheStrategy;
import com.amazon.geo.routingv2.util.AmazonRoutingModule;
import com.amazon.lastmile.geospatial.poi.models.PoiInfo;
import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.lastmile.navigation.NavigationStateRequest;
import com.amazon.maps.visualnav.WayfindingFragment;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.android.scanner.gating.ARScannerRemoteConfig;
import com.amazon.rabbit.brics.dependency.DependencyContext;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart.AutoAssignRouteReadyWithoutCartInteractor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class ConsumerImpl$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ConsumerImpl$$ExternalSyntheticLambda12(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ConsumerImpl.subscribeToNavigationState$lambda$0();
            case 1:
                return CacheStrategy.DEFAULT;
            case 2:
                return AmazonRoutingModule.metricsConfig_delegate$lambda$0();
            case 3:
                return PoiInfo._childSerializers$_anonymous_();
            case 4:
                return ItineraryUpdate._childSerializers$_anonymous_$4();
            case 5:
                return NavigationStateRequest._init_$_anonymous_();
            case 6:
                return WayfindingFragment.mapsClientConfiguration_delegate$lambda$0();
            case 7:
                return AutoAssignWaitForRoutePreparedInteractor.refreshItinerary$lambda$0();
            case 8:
                return ARScannerRemoteConfig._childSerializers$_anonymous_$1();
            case 9:
                return Boolean.valueOf(DependencyContext.intoSet$lambda$0());
            case 10:
                return String0_commonMainKt.dvic_scan_view_overview_title_delegate$lambda$0();
            case 11:
                return HTTPURLConnectionSigner._init_$lambda$3();
            default:
                return AutoAssignRouteReadyWithoutCartInteractor.determineRouteOverviewEligibility$lambda$0();
        }
    }
}
