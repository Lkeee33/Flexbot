package com.facebook.react.uimanager.events;

import com.amazon.driversafety.telematics.event.recognizers.AbsoluteSpeedRecognizer;
import com.amazon.lastmile.mobile.workflow.resources.ActualResourceCollectorsKt;
import com.amazon.maps.visual.BuildingOutlineFactory;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.rabbit.routeassignment.presentation.routereadywithcart.AutoAssignRouteReadyWithCartInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class KeyEvent$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyEvent$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KeyEvent.KEY_NAME_MAP_delegate$lambda$1();
            case 1:
                return AbsoluteSpeedRecognizer._init_$lambda$0();
            case 2:
                return ActualResourceCollectorsKt.allStringArrayResources_delegate$lambda$0();
            case 3:
                return BuildingOutlineFactory.factory_delegate$lambda$0();
            case 4:
                return AutoAssignWaitForRoutePreparedInteractor.routeIsReady$lambda$1();
            case 5:
                return String0_commonMainKt.dvic_overview_navi_title_delegate$lambda$0();
            case 6:
                return Boolean.valueOf(HTTPURLConnectionSigner.IS_REQUIRED_COMPONENT_LIST_ENABLED$lambda$0());
            case 7:
                return AutoAssignRouteReadyWithCartInteractor.onEvent$lambda$2();
            default:
                return Unit.INSTANCE;
        }
    }
}
