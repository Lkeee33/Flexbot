package com.amazon.geo.routingv2.util;

import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.dvic.kmp.contract.CertifyResult;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart.AutoAssignRouteReadyWithoutCartInteractor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AmazonRoutingModule$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AmazonRoutingModule$$ExternalSyntheticLambda7(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AmazonRoutingModule.navAccessoryUXManagerInternal_delegate$lambda$0();
            case 1:
                return ItineraryUpdate._childSerializers$_anonymous_$8();
            case 2:
                return AutoAssignWaitForRoutePreparedInteractor.getWaitTimerStartTime$lambda$1();
            case 3:
                return CertifyResult._childSerializers$_anonymous_$0();
            case 4:
                return String0_commonMainKt.dvic_vin_length_not_match_warning_delegate$lambda$0();
            default:
                return AutoAssignRouteReadyWithoutCartInteractor.handleShowSeeRouteOverviewButton$lambda$0();
        }
    }
}
