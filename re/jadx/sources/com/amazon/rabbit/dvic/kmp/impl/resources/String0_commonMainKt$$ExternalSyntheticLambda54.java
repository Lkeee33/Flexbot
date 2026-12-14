package com.amazon.rabbit.dvic.kmp.impl.resources;

import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.rabbit.routeassignment.presentation.routereadywithcart.AutoAssignRouteReadyWithCartInteractor;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class String0_commonMainKt$$ExternalSyntheticLambda54 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ String0_commonMainKt$$ExternalSyntheticLambda54(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return String0_commonMainKt.dvic_overview_navi_body_delegate$lambda$0();
            case 1:
                return AutoAssignWaitForRoutePreparedInteractor.onEvent$lambda$1();
            case 2:
                return HTTPURLConnectionSigner._init_$lambda$11();
            case 3:
                return AutoAssignRouteReadyWithCartInteractor.determineRouteOverviewEligibility$lambda$1$0$0();
            case 4:
                return ContextualNavigationPointsManagerV3.clearFreeDrivingSafetyCues$lambda$2();
            default:
                return AmplifyOutputsDataImpl.Notifications._childSerializers$_anonymous_();
        }
    }
}
