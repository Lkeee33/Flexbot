package com.amazon.geo.routingv2;

import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.majixplatform.connectivity.ConnectivityMonitor;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class Geocoding$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Geocoding$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Geocoding.geocoder_delegate$lambda$0();
            case 1:
                return FulfillmentBundle._childSerializers$_anonymous_$2();
            case 2:
                return ConnectivityMonitor.callbackThreadDelegate$lambda$0();
            case 3:
                return Unit.INSTANCE;
            case 4:
                return String0_commonMainKt.d2v_scan_vin_title_delegate$lambda$0();
            default:
                return ContextualNavigationPointsManager.drawSafetyCuesLayerLegacy$lambda$0$0$0$1$0();
        }
    }
}
