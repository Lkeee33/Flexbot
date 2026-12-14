package com.amazon.rabbit.dvic.kmp.impl.resources;

import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.android.business.gating.CounterExtraPickupGate;
import com.amazon.rabbit.android.onroad.core.reasoncodeguardrails.ReasonCodeGuardrailsConfigModel;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.rabbit.routeassignment.presentation.routereadywithcart.AutoAssignRouteReadyWithCartInteractor;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class String0_commonMainKt$$ExternalSyntheticLambda52 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ String0_commonMainKt$$ExternalSyntheticLambda52(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return String0_commonMainKt.dot_submit_confirm_delegate$lambda$0();
            case 1:
                return MediaAnnotationController.setupShapeButtons$lambda$5();
            case 2:
                return CounterExtraPickupGate.isFromDisabledLocations$lambda$1();
            case 3:
                return ReasonCodeGuardrailsConfigModel.Criteria._childSerializers$_anonymous_$0();
            case 4:
                return AutoAssignWaitForRoutePreparedInteractor.validateItineraryUpdate$lambda$0$0();
            case 5:
                return HTTPURLConnectionSigner._init_$lambda$9();
            case 6:
                return AutoAssignRouteReadyWithCartInteractor.determineRouteOverviewEligibility$lambda$0();
            case 7:
                return ContextualNavigationPointsManagerV3.clearOnPathSafetyCues$lambda$2();
            default:
                return AmplifyOutputsDataImpl.Geo.Maps._childSerializers$_anonymous_();
        }
    }
}
